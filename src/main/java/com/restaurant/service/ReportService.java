package com.restaurant.service;

import com.restaurant.entity.dto.ReportGenerateDTO;
import com.restaurant.entity.po.Report;
import com.restaurant.entity.vo.DailyProfitVO;
import com.restaurant.entity.vo.DishFrequencyVO;

import java.util.List;

public interface ReportService{
	String generate(ReportGenerateDTO dto);

	List<Report> list();

	List<DishFrequencyVO> getDishFrequency(String reportId);

	List<DailyProfitVO> getDailyProfit(String reportId);
}