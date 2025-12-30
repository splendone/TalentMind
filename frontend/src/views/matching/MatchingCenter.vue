<template>
  <div class="matching-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>AI智能匹配</span>
          <el-radio-group v-model="matchMode" size="default">
            <el-radio-button label="job">为岗位匹配简历</el-radio-button>
            <el-radio-button label="resume">为简历推荐岗位</el-radio-button>
          </el-radio-group>
        </div>
      </template>

      <!-- 匹配参数选择 -->
      <el-form :model="matchForm" label-width="120px">
        <el-form-item v-if="matchMode === 'job'" label="选择岗位">
          <el-select v-model="matchForm.jobId" placeholder="请选择岗位" filterable style="width: 100%">
            <el-option
              v-for="job in jobList"
              :key="job.id"
              :label="`${job.title} - ${job.city}`"
              :value="job.id"
            />
          </el-select>
        </el-form-item>

        <el-form-item v-else label="选择简历">
          <el-select v-model="matchForm.resumeId" placeholder="请选择简历" filterable style="width: 100%">
            <el-option
              v-for="resume in resumeList"
              :key="resume.id"
              :label="`${resume.name} - ${resume.position}`"
              :value="resume.id"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="返回结果数">
          <el-input-number v-model="matchForm.topN" :min="1" :max="100" />
        </el-form-item>

        <el-form-item label="最低匹配分数">
          <el-slider v-model="matchForm.minScore" :min="0" :max="100" show-stops />
        </el-form-item>

        <el-form-item>
          <el-button type="primary" :loading="loading" @click="startMatching">
            <el-icon><MagicStick /></el-icon>
            开始匹配
          </el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 匹配结果 -->
    <el-card v-if="matchResults.length > 0" style="margin-top: 20px">
      <template #header>
        <div class="card-header">
          <span>匹配结果 (共 {{ matchResults.length }} 条)</span>
          <el-button type="primary" size="small" @click="exportResults">
            <el-icon><Download /></el-icon>
            导出结果
          </el-button>
        </div>
      </template>

      <el-table :data="matchResults" style="width: 100%">
        <el-table-column type="index" label="#" width="60" />
        
        <el-table-column v-if="matchMode === 'job'" label="候选人" width="150">
          <template #default="scope">
            <div class="candidate-info">
              <div class="name">{{ scope.row.candidateName }}</div>
              <div class="position">{{ scope.row.position }}</div>
            </div>
          </template>
        </el-table-column>

        <el-table-column v-else label="岗位" width="200">
          <template #default="scope">
            <div class="job-info">
              <div class="title">{{ scope.row.jobTitle }}</div>
              <div class="company">{{ scope.row.companyName }}</div>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="总体匹配度" width="150">
          <template #default="scope">
            <el-progress 
              :percentage="scope.row.matchScore" 
              :color="getScoreColor(scope.row.matchScore)"
            />
          </template>
        </el-table-column>

        <el-table-column label="维度分数" width="400">
          <template #default="scope">
            <div class="dimension-scores">
              <el-tag size="small">技能: {{ scope.row.skillScore }}%</el-tag>
              <el-tag size="small" type="success">经验: {{ scope.row.experienceScore }}%</el-tag>
              <el-tag size="small" type="warning">学历: {{ scope.row.educationScore }}%</el-tag>
              <el-tag size="small" type="danger">薪资: {{ scope.row.salaryScore }}%</el-tag>
              <el-tag size="small" type="info">地域: {{ scope.row.locationScore }}%</el-tag>
            </div>
          </template>
        </el-table-column>

        <el-table-column label="匹配亮点" min-width="200">
          <template #default="scope">
            <el-text type="success">{{ scope.row.highlights }}</el-text>
          </template>
        </el-table-column>

        <el-table-column label="AI建议" min-width="250">
          <template #default="scope">
            <el-text type="info" size="small">{{ scope.row.suggestion }}</el-text>
          </template>
        </el-table-column>

        <el-table-column label="操作" width="180" fixed="right">
          <template #default="scope">
            <el-button type="text" size="small" @click="viewDetail(scope.row)">
              查看详情
            </el-button>
            <el-button type="text" size="small" @click="inviteInterview(scope.row)">
              邀约面试
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 空状态 -->
    <el-empty v-else-if="!loading" description="请选择匹配参数并开始匹配" />
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import { matchResumesForJob, matchJobsForResume } from '@/api/matching'

const matchMode = ref('job')
const loading = ref(false)

const matchForm = reactive({
  jobId: null,
  resumeId: null,
  topN: 20,
  minScore: 60
})

// 模拟数据
const jobList = ref([
  { id: 1, title: 'Java高级开发工程师', city: '北京' },
  { id: 2, title: '前端开发工程师', city: '上海' },
  { id: 3, title: 'Python开发工程师', city: '深圳' },
  { id: 4, title: '产品经理', city: '杭州' }
])

const resumeList = ref([
  { id: 1, name: '张三', position: 'Java开发' },
  { id: 2, name: '李四', position: '前端开发' },
  { id: 3, name: '王五', position: 'Python开发' },
  { id: 4, name: '赵六', position: '产品经理' }
])

const matchResults = ref([])

// 开始匹配
const startMatching = async () => {
  if (matchMode.value === 'job' && !matchForm.jobId) {
    ElMessage.warning('请选择岗位')
    return
  }
  if (matchMode.value === 'resume' && !matchForm.resumeId) {
    ElMessage.warning('请选择简历')
    return
  }

  loading.value = true
  try {
    let res
    if (matchMode.value === 'job') {
      res = await matchResumesForJob(matchForm.jobId, matchForm.topN)
    } else {
      res = await matchJobsForResume(matchForm.resumeId, matchForm.topN)
    }

    // 模拟数据（实际应从res.data获取）
    matchResults.value = generateMockResults()
    
    ElMessage.success('匹配完成！')
  } catch (error) {
    console.error('匹配失败:', error)
    ElMessage.error('匹配失败，请重试')
  } finally {
    loading.value = false
  }
}

// 生成模拟结果
const generateMockResults = () => {
  const results = []
  for (let i = 0; i < matchForm.topN; i++) {
    const matchScore = Math.floor(Math.random() * 40) + 60
    results.push({
      id: i + 1,
      candidateName: `候选人${i + 1}`,
      position: '软件开发工程师',
      jobTitle: 'Java开发工程师',
      companyName: '科技有限公司',
      matchScore: matchScore,
      skillScore: Math.floor(Math.random() * 30) + 70,
      experienceScore: Math.floor(Math.random() * 30) + 70,
      educationScore: Math.floor(Math.random() * 40) + 60,
      salaryScore: Math.floor(Math.random() * 40) + 60,
      locationScore: Math.floor(Math.random() * 50) + 50,
      highlights: '技能高度匹配、工作经验符合要求',
      suggestion: matchScore >= 80 ? '高度匹配，建议优先安排面试' : '基本符合要求，可以考虑面试'
    })
  }
  return results.filter(r => r.matchScore >= matchForm.minScore)
}

// 获取分数颜色
const getScoreColor = (score) => {
  if (score >= 80) return '#67c23a'
  if (score >= 60) return '#e6a23c'
  return '#f56c6c'
}

// 重置表单
const resetForm = () => {
  matchForm.jobId = null
  matchForm.resumeId = null
  matchForm.topN = 20
  matchForm.minScore = 60
  matchResults.value = []
}

// 查看详情
const viewDetail = (row) => {
  ElMessage.info('查看详情功能开发中...')
}

// 邀约面试
const inviteInterview = (row) => {
  ElMessage.success('面试邀约已发送')
}

// 导出结果
const exportResults = () => {
  ElMessage.success('导出功能开发中...')
}
</script>

<style scoped>
.matching-container {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.candidate-info,
.job-info {
  line-height: 1.5;
}

.name,
.title {
  font-weight: bold;
  color: #303133;
}

.position,
.company {
  font-size: 12px;
  color: #909399;
}

.dimension-scores {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}
</style>
