package com.restaurant.mappers;

import com.restaurant.entity.po.DailyProfitDetail;
import com.restaurant.entity.vo.DailyProfitVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProfitDetailMapper {
    void insertBatch(List<DailyProfitDetail> detailList);

    List<DailyProfitVO> selectByReportId(String reportId);
}
