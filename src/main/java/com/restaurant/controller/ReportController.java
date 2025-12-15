package com.restaurant.controller;


import com.restaurant.entity.dto.ReportGenerateDTO;
import com.restaurant.entity.po.Report;
import com.restaurant.entity.vo.DailyProfitVO;
import com.restaurant.entity.vo.DishFrequencyVO;
import com.restaurant.service.ReportService;
import com.restaurant.entity.vo.ResponseVO;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/report")
public class ReportController extends ABaseController{

	@Resource
	private ReportService reportService;

	@PostMapping("/generate")
	public ResponseVO generate(@RequestBody ReportGenerateDTO dto){
		String reportId = reportService.generate(dto);
		return getSuccessResponseVO(reportId);
	}

	@GetMapping("/list")
	public ResponseVO list(){
		List<Report> list = reportService.list();
		return getSuccessResponseVO(list);
	}

	@GetMapping("/dish-frequency/{reportId}")
	public ResponseVO getDishFrequency(@PathVariable String reportId){
		List<DishFrequencyVO> list = reportService.getDishFrequency(reportId);
		return getSuccessResponseVO(list);
	}

	@GetMapping("/daily-profit/{reportId}")
	public ResponseVO getDailyProfit(@PathVariable String reportId){
		List<DailyProfitVO> list = reportService.getDailyProfit(reportId);
		return getSuccessResponseVO(list);
	}

}