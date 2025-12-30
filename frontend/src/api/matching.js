import request from '@/utils/request'

/**
 * 为岗位匹配简历
 */
export function matchResumesForJob(jobId, topN = 20) {
  return request({
    url: `/match/job/${jobId}/resumes`,
    method: 'post',
    params: { topN }
  })
}

/**
 * 为简历匹配岗位
 */
export function matchJobsForResume(resumeId, topN = 20) {
  return request({
    url: `/match/resume/${resumeId}/jobs`,
    method: 'post',
    params: { topN }
  })
}

/**
 * 单个岗位与简历匹配分析
 */
export function matchAnalyze(jobId, resumeId) {
  return request({
    url: '/match/analyze',
    method: 'post',
    params: { jobId, resumeId }
  })
}

/**
 * 获取岗位匹配结果
 */
export function getMatchResults(jobId, minScore) {
  return request({
    url: `/match/result/${jobId}`,
    method: 'get',
    params: { minScore }
  })
}
