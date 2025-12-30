<template>
  <div class="page-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>岗位管理</span>
          <el-button type="primary" @click="$router.push('/jobs/create')">
            <el-icon><Plus /></el-icon>
            发布岗位
          </el-button>
        </div>
      </template>
      <el-empty description="岗位管理功能开发中..." />
    </el-card>
  </div>
</template>

<script setup>
</script>

<style scoped>
.page-container {
  padding: 20px;
}
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
