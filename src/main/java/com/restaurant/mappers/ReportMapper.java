package com.restaurant.mappers;

import com.restaurant.entity.po.Report;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Description:  Mapper
 * @Author: false
 * @Date: 2025/12/08 08:18:37
 */
@Mapper
public interface ReportMapper{

	@Insert("INSERT INTO report(report_id, report_type, generated_time, start_time, end_time) " +
			"VALUES(#{reportId}, #{reportType}, #{generatedTime}, #{startTime}, #{endTime})")
	void insert(Report report);

	List<Report> list();
}