package com.wwhy.dao;

import com.wwhy.entity.CreditRecordEntity;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CreditRecordDao {
    int insertSelective(CreditRecordEntity entity);
    int existsByActivityAndStudent(@Param("activityId") Long activityId, @Param("studentId") Long studentId);
    List<CreditRecordEntity> selectByStudentId(Long studentId);
}
