package com.recruitment.controller;

import com.recruitment.common.Result;
import com.recruitment.entity.MatchRecord;
import com.recruitment.service.MatchingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 智能匹配控制器
 *
 * @author AI Recruitment Team
 */
@Slf4j
@Tag(name = "智能匹配", description = "AI智能匹配相关接口")
@RestController
@RequestMapping("/match")
public class MatchingController {
    
    @Autowired
    private MatchingService matchingService;
    
    @Operation(summary = "为岗位匹配简历", description = "根据岗位要求智能匹配合适的简历")
    @PostMapping("/job/{jobId}/resumes")
    public Result<List<MatchRecord>> matchResumesForJob(
            @Parameter(description = "岗位ID", required = true) @PathVariable Long jobId,
            @Parameter(description = "返回前N个结果", example = "20") @RequestParam(required = false, defaultValue = "20") Integer topN) {
        try {
            List<MatchRecord> records = matchingService.matchResumesForJob(jobId, topN);
            return Result.success("匹配成功", records);
        } catch (Exception e) {
            log.error("岗位匹配简历失败", e);
            return Result.error("匹配失败: " + e.getMessage());
        }
    }
    
    @Operation(summary = "为简历匹配岗位", description = "根据简历信息智能推荐合适的岗位")
    @PostMapping("/resume/{resumeId}/jobs")
    public Result<List<MatchRecord>> matchJobsForResume(
            @Parameter(description = "简历ID", required = true) @PathVariable Long resumeId,
            @Parameter(description = "返回前N个结果", example = "20") @RequestParam(required = false, defaultValue = "20") Integer topN) {
        try {
            List<MatchRecord> records = matchingService.matchJobsForResume(resumeId, topN);
            return Result.success("匹配成功", records);
        } catch (Exception e) {
            log.error("简历匹配岗位失败", e);
            return Result.error("匹配失败: " + e.getMessage());
        }
    }
    
    @Operation(summary = "单个岗位与简历匹配", description = "计算指定岗位和简历的匹配度")
    @PostMapping("/analyze")
    public Result<MatchRecord> matchJobAndResume(
            @Parameter(description = "岗位ID", required = true) @RequestParam Long jobId,
            @Parameter(description = "简历ID", required = true) @RequestParam Long resumeId) {
        try {
            MatchRecord record = matchingService.matchJobAndResume(jobId, resumeId);
            return Result.success("匹配分析完成", record);
        } catch (Exception e) {
            log.error("匹配分析失败", e);
            return Result.error("匹配分析失败: " + e.getMessage());
        }
    }
    
    @Operation(summary = "获取岗位匹配结果", description = "获取指定岗位的所有匹配结果")
    @GetMapping("/result/{jobId}")
    public Result<List<MatchRecord>> getMatchResults(
            @Parameter(description = "岗位ID", required = true) @PathVariable Long jobId,
            @Parameter(description = "最低匹配分数", example = "60") @RequestParam(required = false) Integer minScore) {
        try {
            List<MatchRecord> records = matchingService.getMatchResultsByJob(jobId, minScore);
            return Result.success("查询成功", records);
        } catch (Exception e) {
            log.error("获取匹配结果失败", e);
            return Result.error("查询失败: " + e.getMessage());
        }
    }
}
