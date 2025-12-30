<template>
  <div class="page-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>简历库</span>
          <el-button type="primary" @click="$router.push('/resumes/upload')">
            <el-icon><Upload /></el-icon>
            上传简历
          </el-button>
        </div>
      </template>
      <el-empty description="简历库功能开发中..." />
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
