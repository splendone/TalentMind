package com.recruitment.service;

import com.recruitment.entity.MatchRecord;
import java.util.List;
import java.util.Map;

/**
 * 智能匹配服务接口
 *
 * @author AI Recruitment Team
 */
public interface MatchingService {
    
    /**
     * 为岗位匹配简历
     * 
     * @param jobId 岗位ID
     * @param topN 返回前N个匹配结果
     * @return 匹配记录列表
     */
    List<MatchRecord> matchResumesForJob(Long jobId, Integer topN);
    
    /**
     * 为简历匹配岗位
     * 
     * @param resumeId 简历ID
     * @param topN 返回前N个匹配结果
     * @return 匹配记录列表
     */
    List<MatchRecord> matchJobsForResume(Long resumeId, Integer topN);
    
    /**
     * 单个岗位与简历匹配
     * 
     * @param jobId 岗位ID
     * @param resumeId 简历ID
     * @return 匹配记录
     */
    MatchRecord matchJobAndResume(Long jobId, Long resumeId);
    
    /**
     * 获取岗位的匹配结果
     * 
     * @param jobId 岗位ID
     * @param minScore 最低匹配分数
     * @return 匹配记录列表
     */
    List<MatchRecord> getMatchResultsByJob(Long jobId, Integer minScore);
}
