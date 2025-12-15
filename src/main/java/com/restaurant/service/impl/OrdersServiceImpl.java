package com.restaurant.service.impl;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import com.restaurant.entity.dto.DetailAddDTO;
import com.restaurant.entity.dto.OrderAddDTO;
import com.restaurant.entity.dto.OrderHistoryDTO;
import com.restaurant.entity.po.DishInfo;
import com.restaurant.entity.po.DishSeasonCost;
import com.restaurant.entity.po.OrderDetail;
import com.restaurant.entity.vo.DetailVO;
import com.restaurant.entity.vo.OrderAddVO;
import com.restaurant.entity.vo.PaginationResultVO;
import com.restaurant.enums.OrderStatusEnum;
import com.restaurant.exception.BusinessException;
import com.restaurant.mappers.DishInfoMapper;
import com.restaurant.mappers.DishSeasonCostMapper;
import com.restaurant.mappers.OrderDetailMapper;
import com.restaurant.mappers.OrdersMapper;
import com.restaurant.service.OrdersService;
import com.restaurant.entity.po.Orders;
import com.restaurant.utils.IdUtil;
import org.apache.commons.lang3.time.DateUtils;
import org.aspectj.weaver.ast.Or;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
@Service
public class OrdersServiceImpl implements OrdersService{

	@Resource
	private OrdersMapper ordersMapper;
	@Resource
	private OrderDetailMapper orderDetailMapper;
	@Resource
	private DishInfoMapper dishInfoMapper;
	@Resource
	private DishSeasonCostMapper dishSeasonCostMapper;

	@Transactional
	@Override
	public OrderAddVO add(OrderAddDTO orderAddDTO) {
		String orderId = IdUtil.randomId20Digit();
		Orders order = new Orders();
		order.setOrderId(orderId);
		order.setOrderTime(orderAddDTO.getOrderTime());
		order.setStatus(OrderStatusEnum.ONGOING.getCode());
		order.setTableNumber(orderAddDTO.getTableNumber());
		order.setSerialNumber(generateTodaySerialNumber());
		order.setTotalAmount(orderAddDTO.getTotalAmount());
		OrderAddVO vo = new OrderAddVO();
		vo.setOrderId(orderId);
		vo.setSerialNumber(order.getSerialNumber());
		this.ordersMapper.insert(order);
		return vo;
	}

	public Integer generateTodaySerialNumber() {
		LocalDate today = LocalDate.now();
		LocalDateTime start = today.atStartOfDay();
		LocalDateTime end = today.plusDays(1).atStartOfDay();

		Integer max = ordersMapper.getTodayMaxSerialNumber(start, end);
		if (max == null) {
			return 1;
		}
		return max + 1;
	}


	@Override
	public void addDetails(String orderId, List<DetailAddDTO> detailList) {
		if (detailList == null || detailList.isEmpty()) {
			return;
		}

		//查询订单
		Orders order = ordersMapper.selectByOrderId(orderId);
		if (order == null || order.getOrderTime() == null) {
			throw new BusinessException("无效的订单ID，无法添加详情");
		}

		Date orderTime = order.getOrderTime();

		// 将 Date → Calendar 用于判断季节
		Calendar cal = Calendar.getInstance();
		cal.setTime(orderTime);
		int month = cal.get(Calendar.MONTH) + 1; // 0–11 → 1–12
		int season = getSeasonByMonth(month);

		List<OrderDetail> detailEntities = new ArrayList<>();

		for (DetailAddDTO dto : detailList) {

			//查菜品名称
			DishInfo dish = dishInfoMapper.selectByDishId(dto.getDishId());
			if (dish == null) {
				throw new BusinessException("未找到菜品：" + dto.getDishId());
			}
			String dishName = dish.getDishName();

			//查当季成本
			DishSeasonCost dishSeasonCost = dishSeasonCostMapper.selectByDishIdAndSeason(dto.getDishId(), season);
			if (dishSeasonCost == null) {
				throw new BusinessException("菜品【" + dishName + "】在第 " + season + " 季季节未配置成本");
			}
			BigDecimal cost = dishSeasonCost.getSeasonCost();

			//复制属性
			OrderDetail detail = new OrderDetail();
			detail.setOrderId(orderId);
			detail.setDishId(dto.getDishId());
			detail.setDishName(dishName);
			detail.setQuantity(dto.getQuantity());
			detail.setPrice(dto.getPrice());
			detail.setCost(cost);

			detailEntities.add(detail);
		}

		// 批量写入
		orderDetailMapper.insertBatch(detailEntities);
	}

	private int getSeasonByMonth(int month) {
		if (month >= 3 && month <= 5) return 1; // 春
		if (month >= 6 && month <= 8) return 2; // 夏
		if (month >= 9 && month <= 11) return 3; // 秋
		return 4; // 冬（12, 1, 2）
	}

	@Override
	public List<Orders> findListByTime(Date time) {
		if (time == null) {
			throw new BusinessException("日期不能为空");
		}

		LocalDate date = time.toInstant()
				.atZone(ZoneId.systemDefault())
				.toLocalDate();

		Date end = DateUtils.addDays(time, 1);

		return ordersMapper.findByTimeRange(time, end);
	}

	@Override
	public List<DetailVO> getDetailList(String orderId) {
		Orders order = this.ordersMapper.selectByOrderId(orderId);
		if (order == null) {
			throw new BusinessException("订单不存在");
		}
		List<DetailVO> detailVOList = orderDetailMapper.getDetailListByOrderId(orderId);
		return detailVOList;
	}

	@Override
	public void updateStatus(String orderId, Integer status) {
		Orders order =  this.ordersMapper.selectByOrderId(orderId);
		if (order == null) {
			throw new BusinessException("订单不存在");
		}
		ordersMapper.updateStatus(orderId,status);
	}

	@Override
	public PaginationResultVO<Orders> findListByTimePage(OrderHistoryDTO orderHistoryDTO) {
		Date start = orderHistoryDTO.getDataStr();
		Date end = DateUtils.addDays(start, 1);
		Integer offset = orderHistoryDTO.getPageSize()*(orderHistoryDTO.getPageNo()-1);
		List<Orders> list = ordersMapper.findByTimeRangePage(start, end,offset,orderHistoryDTO.getPageSize());
		Integer totalCount = ordersMapper.findCountByTimeRange(start,end);
		PaginationResultVO<Orders> result = new PaginationResultVO<>();
		result.setTotalCount(totalCount);
		result.setPageNo(orderHistoryDTO.getPageNo());
		result.setPageSize(orderHistoryDTO.getPageSize());
		result.setList(list);
		return result;
	}

}