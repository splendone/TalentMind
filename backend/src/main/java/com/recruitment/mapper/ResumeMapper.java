package com.recruitment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.recruitment.entity.Resume;
import org.apache.ibatis.annotations.Mapper;

/**
 * 简历Mapper
 *
 * @author AI Recruitment Team
 */
@Mapper
public interface ResumeMapper extends BaseMapper<Resume> {
}
