package com.restaurant.service;


import java.util.Date;
import java.util.List;

import com.restaurant.entity.dto.DetailAddDTO;
import com.restaurant.entity.dto.OrderAddDTO;
import com.restaurant.entity.dto.OrderHistoryDTO;
import com.restaurant.entity.vo.DetailVO;
import com.restaurant.entity.vo.OrderAddVO;
import com.restaurant.entity.po.Orders;
import com.restaurant.entity.vo.PaginationResultVO;

public interface OrdersService{

	OrderAddVO add(OrderAddDTO orderAddDTO);

	void addDetails(String orderId, List<DetailAddDTO> detailList);

	List<Orders> findListByTime(Date time);

	List<DetailVO> getDetailList(String orderId);

	void updateStatus(String orderId, Integer status);

	PaginationResultVO findListByTimePage(OrderHistoryDTO orderHistoryDTO);
}