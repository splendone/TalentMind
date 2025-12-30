<template>
  <div class="dashboard-container">
    <el-container>
      <!-- 侧边栏 -->
      <el-aside width="200px">
        <div class="logo">
          <h2>AI招聘系统</h2>
        </div>
        <el-menu
          :default-active="activeMenu"
          router
          background-color="#001529"
          text-color="#fff"
          active-text-color="#1890ff"
        >
          <el-menu-item index="/dashboard">
            <el-icon><House /></el-icon>
            <span>工作台</span>
          </el-menu-item>
          <el-menu-item index="/jobs">
            <el-icon><Briefcase /></el-icon>
            <span>岗位管理</span>
          </el-menu-item>
          <el-menu-item index="/resumes">
            <el-icon><Document /></el-icon>
            <span>简历库</span>
          </el-menu-item>
          <el-menu-item index="/matching">
            <el-icon><MagicStick /></el-icon>
            <span>智能匹配</span>
          </el-menu-item>
          <el-menu-item index="/candidates">
            <el-icon><User /></el-icon>
            <span>候选人</span>
          </el-menu-item>
          <el-menu-item index="/interview">
            <el-icon><ChatDotRound /></el-icon>
            <span>面试管理</span>
          </el-menu-item>
          <el-menu-item index="/analytics">
            <el-icon><DataLine /></el-icon>
            <span>数据分析</span>
          </el-menu-item>
        </el-menu>
      </el-aside>

      <!-- 主内容区 -->
      <el-container>
        <el-header>
          <div class="header-content">
            <h3>{{ pageTitle }}</h3>
            <div class="user-info">
              <el-icon><User /></el-icon>
              <span>管理员</span>
            </div>
          </div>
        </el-header>
        
        <el-main>
          <!-- 数据统计卡片 -->
          <el-row :gutter="20" class="stats-row">
            <el-col :span="6">
              <el-card shadow="hover" class="stats-card">
                <div class="stats-content">
                  <div class="stats-icon" style="background: #1890ff">
                    <el-icon size="24"><Briefcase /></el-icon>
                  </div>
                  <div class="stats-info">
                    <div class="stats-value">128</div>
                    <div class="stats-label">在招岗位</div>
                  </div>
                </div>
              </el-card>
            </el-col>
            <el-col :span="6">
              <el-card shadow="hover" class="stats-card">
                <div class="stats-content">
                  <div class="stats-icon" style="background: #52c41a">
                    <el-icon size="24"><Document /></el-icon>
                  </div>
                  <div class="stats-info">
                    <div class="stats-value">3,456</div>
                    <div class="stats-label">简历总数</div>
                  </div>
                </div>
              </el-card>
            </el-col>
            <el-col :span="6">
              <el-card shadow="hover" class="stats-card">
                <div class="stats-content">
                  <div class="stats-icon" style="background: #faad14">
                    <el-icon size="24"><User /></el-icon>
                  </div>
                  <div class="stats-info">
                    <div class="stats-value">256</div>
                    <div class="stats-label">候选人</div>
                  </div>
                </div>
              </el-card>
            </el-col>
            <el-col :span="6">
              <el-card shadow="hover" class="stats-card">
                <div class="stats-content">
                  <div class="stats-icon" style="background: #f5222d">
                    <el-icon size="24"><ChatDotRound /></el-icon>
                  </div>
                  <div class="stats-info">
                    <div class="stats-value">89</div>
                    <div class="stats-label">待面试</div>
                  </div>
                </div>
              </el-card>
            </el-col>
          </el-row>

          <!-- 快捷操作 -->
          <el-card shadow="hover" class="quick-actions">
            <template #header>
              <span>快捷操作</span>
            </template>
            <el-row :gutter="20">
              <el-col :span="6">
                <el-button type="primary" size="large" @click="$router.push('/jobs/create')">
                  <el-icon><Plus /></el-icon>
                  发布岗位
                </el-button>
              </el-col>
              <el-col :span="6">
                <el-button type="success" size="large" @click="$router.push('/resumes/upload')">
                  <el-icon><Upload /></el-icon>
                  上传简历
                </el-button>
              </el-col>
              <el-col :span="6">
                <el-button type="warning" size="large" @click="$router.push('/matching')">
                  <el-icon><MagicStick /></el-icon>
                  智能匹配
                </el-button>
              </el-col>
              <el-col :span="6">
                <el-button type="info" size="large" @click="$router.push('/analytics')">
                  <el-icon><DataLine /></el-icon>
                  数据分析
                </el-button>
              </el-col>
            </el-row>
          </el-card>

          <!-- 最近活动 -->
          <el-row :gutter="20" style="margin-top: 20px">
            <el-col :span="12">
              <el-card shadow="hover">
                <template #header>
                  <span>最新岗位</span>
                </template>
                <el-table :data="recentJobs" style="width: 100%">
                  <el-table-column prop="title" label="岗位名称" />
                  <el-table-column prop="city" label="城市" width="100" />
                  <el-table-column prop="salary" label="薪资" width="120" />
                  <el-table-column label="操作" width="100">
                    <template #default>
                      <el-button type="text" size="small">查看</el-button>
                    </template>
                  </el-table-column>
                </el-table>
              </el-card>
            </el-col>
            <el-col :span="12">
              <el-card shadow="hover">
                <template #header>
                  <span>最新简历</span>
                </template>
                <el-table :data="recentResumes" style="width: 100%">
                  <el-table-column prop="name" label="姓名" />
                  <el-table-column prop="position" label="职位" />
                  <el-table-column prop="years" label="经验" width="100" />
                  <el-table-column label="操作" width="100">
                    <template #default>
                      <el-button type="text" size="small">查看</el-button>
                    </template>
                  </el-table-column>
                </el-table>
              </el-card>
            </el-col>
          </el-row>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()

const activeMenu = computed(() => route.path)
const pageTitle = computed(() => route.meta.title || '工作台')

// 模拟数据
const recentJobs = ref([
  { title: 'Java高级开发工程师', city: '北京', salary: '20-40K' },
  { title: '前端开发工程师', city: '上海', salary: '15-30K' },
  { title: 'Python开发工程师', city: '深圳', salary: '18-35K' },
  { title: '产品经理', city: '杭州', salary: '25-45K' }
])

const recentResumes = ref([
  { name: '张三', position: 'Java开发', years: '5年' },
  { name: '李四', position: '前端开发', years: '3年' },
  { name: '王五', position: 'Python开发', years: '4年' },
  { name: '赵六', position: '产品经理', years: '6年' }
])
</script>

<style scoped>
.dashboard-container {
  width: 100%;
  height: 100vh;
}

.el-aside {
  background-color: #001529;
  height: 100vh;
}

.logo {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  background-color: #002140;
}

.logo h2 {
  font-size: 18px;
  margin: 0;
}

.el-header {
  background-color: #fff;
  box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
  padding: 0 20px;
}

.header-content {
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 100%;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 8px;
  cursor: pointer;
}

.el-main {
  background-color: #f0f2f5;
  padding: 20px;
}

.stats-row {
  margin-bottom: 20px;
}

.stats-card {
  cursor: pointer;
  transition: all 0.3s;
}

.stats-card:hover {
  transform: translateY(-4px);
}

.stats-content {
  display: flex;
  align-items: center;
  gap: 20px;
}

.stats-icon {
  width: 60px;
  height: 60px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
}

.stats-value {
  font-size: 28px;
  font-weight: bold;
  color: #262626;
}

.stats-label {
  font-size: 14px;
  color: #8c8c8c;
  margin-top: 4px;
}

.quick-actions .el-button {
  width: 100%;
}
</style>
