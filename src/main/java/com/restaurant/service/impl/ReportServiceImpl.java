package com.restaurant.service.impl;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.restaurant.entity.dto.DailyProfitDTO;
import com.restaurant.entity.dto.DishFrequencyDTO;
import com.restaurant.entity.dto.ReportGenerateDTO;
import com.restaurant.entity.po.*;
import com.restaurant.entity.vo.DailyProfitVO;
import com.restaurant.entity.vo.DishFrequencyVO;
import com.restaurant.mappers.*;
import com.restaurant.service.ReportService;
import com.restaurant.utils.IdUtil;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

@Service
public class ReportServiceImpl implements ReportService {

	@Resource
	private ReportMapper reportMapper;
	@Resource
	private OrderDetailMapper orderDetailMapper;
	@Resource
	private DishFrequencyMapper dishFrequencyMapper;
	@Resource
	private ProfitDetailMapper profitDetailMapper;


	@Override
	@Transactional
	public String generate(ReportGenerateDTO dto) {
		String reportId = IdUtil.randomId15Digit();
		Report report = new Report();
		report.setReportId(reportId);
		report.setReportType(dto.getReportType());
		report.setGeneratedTime(new Date());
		report.setStartTime(dto.getStartTime());
		report.setEndTime(dto.getEndTime());
		reportMapper.insert(report);

		// 确保结束时间包括当天
		Date endTime = DateUtils.addDays(dto.getEndTime(), 1);

		if (dto.getReportType() == 1) {
			List<DishFrequencyDTO> list = orderDetailMapper.selectDishCountBetween(dto.getStartTime(), endTime);
			if (!list.isEmpty()) {
				List<DishFrequencyDetail> detailList = new ArrayList<>();
				for (DishFrequencyDTO item : list) {
					DishFrequencyDetail detail = new DishFrequencyDetail();
					detail.setReportId(reportId);
					detail.setDishId(item.getDishId());
					detail.setDishCount(item.getDishCount());
					detail.setDishName(item.getDishName());
					detailList.add(detail);
				}
				dishFrequencyMapper.insertBatch(detailList);
			}
		} else if (dto.getReportType() == 0) {
			List<DailyProfitDTO> list = orderDetailMapper.selectDailyProfit(dto.getStartTime(), endTime);
			if (!list.isEmpty()) {
				List<DailyProfitDetail> detailList = new ArrayList<>();
				for (DailyProfitDTO item : list) {
					DailyProfitDetail detail = new DailyProfitDetail();
					detail.setReportId(reportId);
					detail.setDate(item.getDate());
					detail.setProfit(item.getProfit());
					detailList.add(detail);
				}
				profitDetailMapper.insertBatch(detailList);
			}
		}
		return reportId;
	}

	@Override
	public List<Report> list() {
		return reportMapper.list();
	}

	@Override
	public List<DishFrequencyVO> getDishFrequency(String reportId) {
		return dishFrequencyMapper.selectByReportId(reportId);
	}

	@Override
	public List<DailyProfitVO> getDailyProfit(String reportId) {
		return profitDetailMapper.selectByReportId(reportId);
	}
}