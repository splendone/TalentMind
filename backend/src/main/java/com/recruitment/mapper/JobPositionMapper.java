package com.recruitment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.recruitment.entity.JobPosition;
import org.apache.ibatis.annotations.Mapper;

/**
 * 岗位Mapper
 *
 * @author AI Recruitment Team
 */
@Mapper
public interface JobPositionMapper extends BaseMapper<JobPosition> {
}
