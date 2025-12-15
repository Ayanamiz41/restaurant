package com.restaurant.service.impl;

import com.restaurant.entity.po.DishInfo;
import com.restaurant.exception.BusinessException;
import com.restaurant.mappers.DishInfoMapper;
import com.restaurant.mappers.DishSeasonCostMapper;
import com.restaurant.service.DishSeasonCostService;
import com.restaurant.entity.po.DishSeasonCost;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
public class DishSeasonCostServiceImpl implements DishSeasonCostService{

	@Resource
	private DishSeasonCostMapper dishSeasonCostMapper;
	@Resource
	private DishInfoMapper dishInfoMapper;

	@Override
	public void add(DishSeasonCost bean) {
		DishSeasonCost dishSeasonCost = dishSeasonCostMapper.selectByDishIdAndSeason(bean.getDishId(), bean.getSeason());
		if (dishSeasonCost != null) {
			throw new BusinessException("此菜品季节成本已存在");
		}
		this.dishSeasonCostMapper.insert(bean);
	}

	@Override
	public void updateDishSeasonCostByDishIdAndSeason(BigDecimal cost, String dishId, Integer season) {
		DishSeasonCost dishSeasonCost = dishSeasonCostMapper.selectByDishIdAndSeason(dishId, season);
		if(dishSeasonCost==null){
			throw new BusinessException("无效的季节成本");
		}
		this.dishSeasonCostMapper.updateByDishIdAndSeason(cost, dishId, season);
	}

	@Override
	public void deleteDishSeasonCostByDishIdAndSeason(String dishId, Integer season) {
		// 将 Date → Calendar 用于判断季节
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		int month = cal.get(Calendar.MONTH) + 1; // 0–11 → 1–12
		int nowSeason = getSeasonByMonth(month);
		DishInfo dish = dishInfoMapper.selectByDishId(dishId);
		if(dish == null){
			throw new BusinessException("菜品不存在");
		}
		if(dish.getStatus()==1&&nowSeason==season){
			throw new BusinessException("当前季节启用中的菜品不能删除季节成本");
		}
		this.dishSeasonCostMapper.deleteByDishIdAndSeason(dishId, season);
	}

	@Override
	public List<DishSeasonCost> list(String dishId) {
		return dishSeasonCostMapper.list(dishId);
	}

	private int getSeasonByMonth(int month) {
		if (month >= 3 && month <= 5) return 1; // 春
		if (month >= 6 && month <= 8) return 2; // 夏
		if (month >= 9 && month <= 11) return 3; // 秋
		return 4; // 冬（12, 1, 2）
	}
}