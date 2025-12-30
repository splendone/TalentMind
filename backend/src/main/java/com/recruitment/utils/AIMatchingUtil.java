package com.recruitment.utils;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.recruitment.entity.JobPosition;
import com.recruitment.entity.Resume;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

/**
 * AI智能匹配工具类
 *
 * @author AI Recruitment Team
 */
@Slf4j
@Component
public class AIMatchingUtil {
    
    // 权重配置
    private static final BigDecimal SKILL_WEIGHT = new BigDecimal("0.35");
    private static final BigDecimal EXPERIENCE_WEIGHT = new BigDecimal("0.25");
    private static final BigDecimal EDUCATION_WEIGHT = new BigDecimal("0.15");
    private static final BigDecimal SALARY_WEIGHT = new BigDecimal("0.15");
    private static final BigDecimal LOCATION_WEIGHT = new BigDecimal("0.10");
    
    /**
     * 计算岗位与简历的匹配度
     */
    public Map<String, Object> calculateMatchScore(JobPosition job, Resume resume) {
        try {
            // 1. 技能匹配度
            BigDecimal skillScore = calculateSkillScore(job.getSkillTags(), resume.getSkillTags());
            
            // 2. 经验匹配度
            BigDecimal experienceScore = calculateExperienceScore(
                    job.getExperienceRequirement(), resume.getWorkYears());
            
            // 3. 学历匹配度
            BigDecimal educationScore = calculateEducationScore(
                    job.getEducationRequirement(), resume.getEducationLevel());
            
            // 4. 薪资匹配度
            BigDecimal salaryScore = calculateSalaryScore(
                    job.getSalaryMin(), job.getSalaryMax(), resume.getExpectedSalary());
            
            // 5. 地域匹配度
            BigDecimal locationScore = calculateLocationScore(
                    job.getWorkCity(), resume.getExpectedCity());
            
            // 6. 计算总分
            BigDecimal totalScore = skillScore.multiply(SKILL_WEIGHT)
                    .add(experienceScore.multiply(EXPERIENCE_WEIGHT))
                    .add(educationScore.multiply(EDUCATION_WEIGHT))
                    .add(salaryScore.multiply(SALARY_WEIGHT))
                    .add(locationScore.multiply(LOCATION_WEIGHT))
                    .setScale(2, RoundingMode.HALF_UP);
            
            // 7. 生成匹配详情
            Map<String, Object> result = new HashMap<>();
            result.put("matchScore", totalScore);
            result.put("skillScore", skillScore);
            result.put("experienceScore", experienceScore);
            result.put("educationScore", educationScore);
            result.put("salaryScore", salaryScore);
            result.put("locationScore", locationScore);
            
            // 8. 生成匹配亮点和差距
            List<String> highlights = new ArrayList<>();
            List<String> gaps = new ArrayList<>();
            
            if (skillScore.compareTo(new BigDecimal("80")) >= 0) {
                highlights.add("技能高度匹配");
            } else if (skillScore.compareTo(new BigDecimal("60")) < 0) {
                gaps.add("部分核心技能不匹配");
            }
            
            if (experienceScore.compareTo(new BigDecimal("80")) >= 0) {
                highlights.add("工作经验符合要求");
            } else if (experienceScore.compareTo(new BigDecimal("60")) < 0) {
                gaps.add("工作经验不足");
            }
            
            if (educationScore.compareTo(new BigDecimal("80")) >= 0) {
                highlights.add("学历背景优秀");
            }
            
            if (locationScore.compareTo(new BigDecimal("100")) == 0) {
                highlights.add("期望工作地点一致");
            }
            
            result.put("highlights", highlights);
            result.put("gaps", gaps);
            result.put("suggestion", generateAISuggestion(totalScore, highlights, gaps));
            
            return result;
            
        } catch (Exception e) {
            log.error("计算匹配度失败", e);
            throw new RuntimeException("匹配计算异常");
        }
    }
    
    /**
     * 计算技能匹配度
     */
    private BigDecimal calculateSkillScore(String jobSkillsJson, String resumeSkillsJson) {
        try {
            if (jobSkillsJson == null || resumeSkillsJson == null) {
                return BigDecimal.ZERO;
            }
            
            Set<String> jobSkills = new HashSet<>(JSON.parseArray(jobSkillsJson, String.class));
            Set<String> resumeSkills = new HashSet<>(JSON.parseArray(resumeSkillsJson, String.class));
            
            if (jobSkills.isEmpty()) {
                return new BigDecimal("100");
            }
            
            // 计算交集
            Set<String> intersection = new HashSet<>(jobSkills);
            intersection.retainAll(resumeSkills);
            
            // 匹配率
            double matchRate = (double) intersection.size() / jobSkills.size();
            return new BigDecimal(matchRate * 100).setScale(2, RoundingMode.HALF_UP);
            
        } catch (Exception e) {
            log.warn("技能匹配计算异常", e);
            return new BigDecimal("50");
        }
    }
    
    /**
     * 计算经验匹配度
     */
    private BigDecimal calculateExperienceScore(String requirement, Integer workYears) {
        if (requirement == null || workYears == null) {
            return new BigDecimal("70");
        }
        
        if (requirement.contains("不限")) {
            return new BigDecimal("100");
        }
        
        // 解析经验要求
        if (requirement.contains("1年以下") && workYears < 1) {
            return new BigDecimal("100");
        } else if (requirement.contains("1-3年") && workYears >= 1 && workYears <= 3) {
            return new BigDecimal("100");
        } else if (requirement.contains("3-5年") && workYears >= 3 && workYears <= 5) {
            return new BigDecimal("100");
        } else if (requirement.contains("5-10年") && workYears >= 5 && workYears <= 10) {
            return new BigDecimal("100");
        } else if (requirement.contains("10年以上") && workYears >= 10) {
            return new BigDecimal("100");
        }
        
        // 经验过多或不足，降低分数
        return new BigDecimal("60");
    }
    
    /**
     * 计算学历匹配度
     */
    private BigDecimal calculateEducationScore(String requirement, String educationLevel) {
        if (requirement == null || educationLevel == null) {
            return new BigDecimal("70");
        }
        
        if (requirement.contains("不限")) {
            return new BigDecimal("100");
        }
        
        Map<String, Integer> educationLevelMap = new HashMap<>();
        educationLevelMap.put("高中", 1);
        educationLevelMap.put("大专", 2);
        educationLevelMap.put("本科", 3);
        educationLevelMap.put("硕士", 4);
        educationLevelMap.put("博士", 5);
        
        Integer reqLevel = educationLevelMap.getOrDefault(requirement, 3);
        Integer candidateLevel = educationLevelMap.getOrDefault(educationLevel, 3);
        
        if (candidateLevel >= reqLevel) {
            return new BigDecimal("100");
        } else if (candidateLevel == reqLevel - 1) {
            return new BigDecimal("70");
        } else {
            return new BigDecimal("40");
        }
    }
    
    /**
     * 计算薪资匹配度
     */
    private BigDecimal calculateSalaryScore(BigDecimal salaryMin, BigDecimal salaryMax, 
                                            BigDecimal expectedSalary) {
        if (expectedSalary == null) {
            return new BigDecimal("70");
        }
        
        if (salaryMin == null || salaryMax == null) {
            return new BigDecimal("70");
        }
        
        // 期望薪资在范围内
        if (expectedSalary.compareTo(salaryMin) >= 0 && expectedSalary.compareTo(salaryMax) <= 0) {
            return new BigDecimal("100");
        }
        
        // 期望薪资略低于下限
        if (expectedSalary.compareTo(salaryMin) < 0) {
            BigDecimal diff = salaryMin.subtract(expectedSalary);
            if (diff.compareTo(new BigDecimal("5")) <= 0) {
                return new BigDecimal("90");
            }
            return new BigDecimal("80");
        }
        
        // 期望薪资略高于上限
        BigDecimal diff = expectedSalary.subtract(salaryMax);
        if (diff.compareTo(new BigDecimal("5")) <= 0) {
            return new BigDecimal("80");
        } else if (diff.compareTo(new BigDecimal("10")) <= 0) {
            return new BigDecimal("60");
        } else {
            return new BigDecimal("40");
        }
    }
    
    /**
     * 计算地域匹配度
     */
    private BigDecimal calculateLocationScore(String workCity, String expectedCity) {
        if (expectedCity == null || workCity == null) {
            return new BigDecimal("70");
        }
        
        if (expectedCity.contains(workCity) || workCity.contains(expectedCity)) {
            return new BigDecimal("100");
        }
        
        return new BigDecimal("30");
    }
    
    /**
     * 生成AI建议
     */
    private String generateAISuggestion(BigDecimal totalScore, List<String> highlights, List<String> gaps) {
        StringBuilder suggestion = new StringBuilder();
        
        if (totalScore.compareTo(new BigDecimal("80")) >= 0) {
            suggestion.append("该候选人与岗位高度匹配，建议优先安排面试。");
        } else if (totalScore.compareTo(new BigDecimal("60")) >= 0) {
            suggestion.append("该候选人基本符合岗位要求，可以考虑面试。");
        } else {
            suggestion.append("该候选人与岗位匹配度较低，建议谨慎考虑。");
        }
        
        if (!highlights.isEmpty()) {
            suggestion.append(" 优势：").append(String.join("、", highlights)).append("。");
        }
        
        if (!gaps.isEmpty()) {
            suggestion.append(" 不足：").append(String.join("、", gaps)).append("。");
        }
        
        return suggestion.toString();
    }
}
