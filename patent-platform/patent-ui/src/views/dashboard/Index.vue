<template>
  <div class="dashboard">
    <el-row :gutter="16">
      <el-col v-for="card in statCards" :key="card.title" :span="6">
        <el-card shadow="hover">
          <div class="stat-card">
            <div class="stat-value">{{ card.value }}</div>
            <div class="stat-title">{{ card.title }}</div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-card class="mt-4">
      <template #header>欢迎使用</template>
      <p>欢迎登录专利知识产权信息智慧服务平台。</p>
    </el-card>
  </div>
</template>

<script setup lang="ts">
const statCards = [
  { title: '专利总数', value: '1,286' },
  { title: '本月新增', value: '48' },
  { title: '企业用户', value: '36' },
  { title: '高校用户', value: '12' },
]
</script>

<style lang="scss" scoped>
.stat-card {
  text-align: center;
  .stat-value {
    font-size: 28px;
    font-weight: bold;
    color: #409eff;
  }
  .stat-title {
    font-size: 14px;
    color: #909399;
    margin-top: 4px;
  }
}
.mt-4 {
  margin-top: 16px;
}
</style>
