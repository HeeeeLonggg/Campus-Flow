package com.wwhy.dao;

import com.wwhy.entity.VenueEntity;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VenueDao {
    int insertSelective(VenueEntity entity);
    List<VenueEntity> selectAll(VenueEntity condition);
    VenueEntity selectByPrimaryKey(Long id);
    int updateStatus(@Param("id") Long id, @Param("status") Byte status);
}
