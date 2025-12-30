<template>
  <div class="page-container">
    <el-card>
      <template #header>
        <span>{{ $route.params.id ? '编辑岗位' : '发布岗位' }}</span>
      </template>
      <el-empty description="岗位表单功能开发中..." />
    </el-card>
  </div>
</template>

<script setup>
</script>

<style scoped>
.page-container {
  padding: 20px;
}
</style>
