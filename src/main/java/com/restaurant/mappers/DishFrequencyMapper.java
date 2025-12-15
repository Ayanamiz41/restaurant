package com.restaurant.mappers;

import com.restaurant.entity.po.DishFrequencyDetail;
import com.restaurant.entity.vo.DishFrequencyVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Description:  Mapper
 * @Author: false
 * @Date: 2025/12/08 08:18:37
 */
@Mapper
public interface DishFrequencyMapper {


	void insertBatch(List<DishFrequencyDetail> detailList);

	List<DishFrequencyVO> selectByReportId(String reportId);
}