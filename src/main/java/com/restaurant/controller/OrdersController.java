package com.restaurant.controller;


import java.util.Date;
import java.util.List;

import com.restaurant.entity.dto.DetailAddDTO;
import com.restaurant.entity.dto.OrderAddDTO;
import com.restaurant.entity.dto.OrderHistoryDTO;
import com.restaurant.entity.vo.DetailVO;
import com.restaurant.entity.vo.OrderAddVO;
import com.restaurant.entity.vo.PaginationResultVO;
import com.restaurant.service.OrdersService;
import com.restaurant.entity.vo.ResponseVO;
import com.restaurant.entity.po.Orders;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/orders")
public class OrdersController extends ABaseController{

	@Resource
	private OrdersService ordersService;

	@PostMapping("/{orderId}/status")
	public ResponseVO updateStatus(@PathVariable String orderId,@RequestParam Integer status){
		ordersService.updateStatus(orderId,status);
		return getSuccessResponseVO(null);
	}


	@RequestMapping("/add")
	public ResponseVO add(@RequestBody OrderAddDTO orderAddDTO) {
		OrderAddVO orderAddVO = this.ordersService.add(orderAddDTO);
		return getSuccessResponseVO(orderAddVO);
	}

	@PostMapping("/{orderId}/details")
	public ResponseVO addDetails(@PathVariable String orderId, @RequestBody List<DetailAddDTO> detailList) {
		ordersService.addDetails(orderId,detailList);
		return getSuccessResponseVO(null);
	}

	@GetMapping("/daily")
	public ResponseVO daily(@RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd")Date dataStr) {
		List<Orders> ordersList = ordersService.findListByTime(dataStr);
		return getSuccessResponseVO(ordersList);
	}

	@GetMapping("/{orderId}/details")
	public ResponseVO getDetails(@PathVariable String orderId) {
		List<DetailVO> detailVOList = ordersService.getDetailList(orderId);
		return getSuccessResponseVO(detailVOList);
	}

	@PostMapping("/history")
	public ResponseVO history(@RequestBody OrderHistoryDTO orderHistoryDTO) {
		PaginationResultVO<Orders> result = ordersService.findListByTimePage(orderHistoryDTO);
		return getSuccessResponseVO(result);
	}

}