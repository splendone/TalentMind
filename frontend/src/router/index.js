import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    redirect: '/dashboard'
  },
  {
    path: '/dashboard',
    name: 'Dashboard',
    component: () => import('@/views/Dashboard.vue'),
    meta: { title: '工作台' }
  },
  {
    path: '/jobs',
    name: 'JobList',
    component: () => import('@/views/job/JobList.vue'),
    meta: { title: '岗位管理' }
  },
  {
    path: '/jobs/create',
    name: 'JobCreate',
    component: () => import('@/views/job/JobForm.vue'),
    meta: { title: '发布岗位' }
  },
  {
    path: '/jobs/:id/edit',
    name: 'JobEdit',
    component: () => import('@/views/job/JobForm.vue'),
    meta: { title: '编辑岗位' }
  },
  {
    path: '/resumes',
    name: 'ResumeList',
    component: () => import('@/views/resume/ResumeList.vue'),
    meta: { title: '简历库' }
  },
  {
    path: '/resumes/upload',
    name: 'ResumeUpload',
    component: () => import('@/views/resume/ResumeUpload.vue'),
    meta: { title: '上传简历' }
  },
  {
    path: '/matching',
    name: 'Matching',
    component: () => import('@/views/matching/MatchingCenter.vue'),
    meta: { title: '智能匹配' }
  },
  {
    path: '/candidates',
    name: 'CandidateList',
    component: () => import('@/views/candidate/CandidateList.vue'),
    meta: { title: '候选人管理' }
  },
  {
    path: '/interview',
    name: 'Interview',
    component: () => import('@/views/interview/InterviewManage.vue'),
    meta: { title: '面试管理' }
  },
  {
    path: '/analytics',
    name: 'Analytics',
    component: () => import('@/views/analytics/DataAnalytics.vue'),
    meta: { title: '数据分析' }
  }
]

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes
})

router.beforeEach((to, from, next) => {
  if (to.meta.title) {
    document.title = `${to.meta.title} - AI智能招聘系统`
  }
  next()
})

export default router
