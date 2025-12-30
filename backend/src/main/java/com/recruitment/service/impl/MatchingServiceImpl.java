package com.recruitment.service.impl;

import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.recruitment.entity.JobPosition;
import com.recruitment.entity.MatchRecord;
import com.recruitment.entity.Resume;
import com.recruitment.mapper.JobPositionMapper;
import com.recruitment.mapper.MatchRecordMapper;
import com.recruitment.mapper.ResumeMapper;
import com.recruitment.service.MatchingService;
import com.recruitment.utils.AIMatchingUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 智能匹配服务实现
 *
 * @author AI Recruitment Team
 */
@Slf4j
@Service
public class MatchingServiceImpl implements MatchingService {
    
    @Autowired
    private JobPositionMapper jobPositionMapper;
    
    @Autowired
    private ResumeMapper resumeMapper;
    
    @Autowired
    private MatchRecordMapper matchRecordMapper;
    
    @Autowired
    private AIMatchingUtil aiMatchingUtil;
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<MatchRecord> matchResumesForJob(Long jobId, Integer topN) {
        log.info("开始为岗位[{}]匹配简历, topN={}", jobId, topN);
        
        // 1. 获取岗位信息
        JobPosition job = jobPositionMapper.selectById(jobId);
        if (job == null) {
            throw new RuntimeException("岗位不存在");
        }
        
        // 2. 获取所有已解析的简历
        List<Resume> resumes = resumeMapper.selectList(
                new LambdaQueryWrapper<Resume>()
                        .eq(Resume::getParseStatus, 2) // 已解析
        );
        
        if (resumes.isEmpty()) {
            log.warn("没有可用的简历");
            return new ArrayList<>();
        }
        
        // 3. 批量计算匹配度
        List<MatchRecord> matchRecords = new ArrayList<>();
        for (Resume resume : resumes) {
            try {
                MatchRecord record = calculateAndSaveMatch(job, resume);
                matchRecords.add(record);
            } catch (Exception e) {
                log.error("匹配计算失败: jobId={}, resumeId={}", jobId, resume.getId(), e);
            }
        }
        
        // 4. 按匹配度排序并返回topN
        if (topN == null) {
            topN = 20;
        }
        
        return matchRecords.stream()
                .sorted(Comparator.comparing(MatchRecord::getMatchScore).reversed())
                .limit(topN)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<MatchRecord> matchJobsForResume(Long resumeId, Integer topN) {
        log.info("开始为简历[{}]匹配岗位, topN={}", resumeId, topN);
        
        // 1. 获取简历信息
        Resume resume = resumeMapper.selectById(resumeId);
        if (resume == null) {
            throw new RuntimeException("简历不存在");
        }
        
        // 2. 获取所有在招岗位
        List<JobPosition> jobs = jobPositionMapper.selectList(
                new LambdaQueryWrapper<JobPosition>()
                        .eq(JobPosition::getJobStatus, 1) // 招聘中
        );
        
        if (jobs.isEmpty()) {
            log.warn("没有在招岗位");
            return new ArrayList<>();
        }
        
        // 3. 批量计算匹配度
        List<MatchRecord> matchRecords = new ArrayList<>();
        for (JobPosition job : jobs) {
            try {
                MatchRecord record = calculateAndSaveMatch(job, resume);
                matchRecords.add(record);
            } catch (Exception e) {
                log.error("匹配计算失败: jobId={}, resumeId={}", job.getId(), resumeId, e);
            }
        }
        
        // 4. 按匹配度排序并返回topN
        if (topN == null) {
            topN = 20;
        }
        
        return matchRecords.stream()
                .sorted(Comparator.comparing(MatchRecord::getMatchScore).reversed())
                .limit(topN)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public MatchRecord matchJobAndResume(Long jobId, Long resumeId) {
        log.info("匹配岗位[{}]和简历[{}]", jobId, resumeId);
        
        // 1. 获取岗位和简历
        JobPosition job = jobPositionMapper.selectById(jobId);
        if (job == null) {
            throw new RuntimeException("岗位不存在");
        }
        
        Resume resume = resumeMapper.selectById(resumeId);
        if (resume == null) {
            throw new RuntimeException("简历不存在");
        }
        
        // 2. 计算并保存匹配记录
        return calculateAndSaveMatch(job, resume);
    }
    
    @Override
    public List<MatchRecord> getMatchResultsByJob(Long jobId, Integer minScore) {
        LambdaQueryWrapper<MatchRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MatchRecord::getJobId, jobId);
        
        if (minScore != null) {
            wrapper.ge(MatchRecord::getMatchScore, new BigDecimal(minScore));
        }
        
        wrapper.orderByDesc(MatchRecord::getMatchScore);
        
        return matchRecordMapper.selectList(wrapper);
    }
    
    /**
     * 计算并保存匹配记录
     */
    private MatchRecord calculateAndSaveMatch(JobPosition job, Resume resume) {
        // 1. 检查是否已存在匹配记录
        MatchRecord existingRecord = matchRecordMapper.selectOne(
                new LambdaQueryWrapper<MatchRecord>()
                        .eq(MatchRecord::getJobId, job.getId())
                        .eq(MatchRecord::getResumeId, resume.getId())
        );
        
        // 2. 使用AI工具计算匹配度
        Map<String, Object> matchResult = aiMatchingUtil.calculateMatchScore(job, resume);
        
        // 3. 创建或更新匹配记录
        MatchRecord record = existingRecord != null ? existingRecord : new MatchRecord();
        record.setJobId(job.getId());
        record.setResumeId(resume.getId());
        record.setMatchScore((BigDecimal) matchResult.get("matchScore"));
        record.setSkillScore((BigDecimal) matchResult.get("skillScore"));
        record.setExperienceScore((BigDecimal) matchResult.get("experienceScore"));
        record.setEducationScore((BigDecimal) matchResult.get("educationScore"));
        record.setSalaryScore((BigDecimal) matchResult.get("salaryScore"));
        record.setLocationScore((BigDecimal) matchResult.get("locationScore"));
        
        @SuppressWarnings("unchecked")
        List<String> highlights = (List<String>) matchResult.get("highlights");
        record.setMatchHighlights(String.join(", ", highlights));
        
        @SuppressWarnings("unchecked")
        List<String> gaps = (List<String>) matchResult.get("gaps");
        record.setMatchGaps(String.join(", ", gaps));
        
        record.setAiSuggestion((String) matchResult.get("suggestion"));
        record.setMatchTime(LocalDateTime.now());
        record.setMatchStatus(0); // 待查看
        
        // 4. 保存到数据库
        if (existingRecord != null) {
            matchRecordMapper.updateById(record);
        } else {
            matchRecordMapper.insert(record);
        }
        
        log.info("匹配完成: jobId={}, resumeId={}, score={}", 
                job.getId(), resume.getId(), record.getMatchScore());
        
        return record;
    }
}
