package com.restaurant.mappers;

import com.restaurant.entity.dto.DailyProfitDTO;
import com.restaurant.entity.dto.DishFrequencyDTO;
import com.restaurant.entity.po.OrderDetail;
import com.restaurant.entity.vo.DetailVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;


@Mapper
public interface OrderDetailMapper {


	List<DetailVO> getDetailListByOrderId(@Param("orderId")String orderId);

	List<DishFrequencyDTO> selectDishCountBetween(Date startTime, Date endTime);

	void insertBatch(List<OrderDetail> detailEntities);

	List<DailyProfitDTO> selectDailyProfit(Date startTime, Date endTime);
}