<template>
  <el-card>
    <template #header>
      <div class="card-header">
        <span>专利管理</span>
        <el-button type="primary" size="small">新增专利</el-button>
      </div>
    </template>

    <el-table :data="tableData" border stripe style="width: 100%">
      <el-table-column prop="id" label="编号" width="80" />
      <el-table-column prop="name" label="专利名称" min-width="200" />
      <el-table-column prop="type" label="类型" width="100" />
      <el-table-column prop="applicant" label="申请人" width="150" />
      <el-table-column prop="status" label="状态" width="100" />
      <el-table-column prop="createTime" label="申请日期" width="160" />
      <el-table-column label="操作" width="200" fixed="right">
        <el-button link type="primary" size="small">查看</el-button>
        <el-button link type="primary" size="small">编辑</el-button>
        <el-button link type="danger" size="small">删除</el-button>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script setup lang="ts">
const tableData = [
  { id: 1, name: '一种智能专利检索方法及系统', type: '发明专利', applicant: '山东科技大学', status: '已授权', createTime: '2024-01-15' },
  { id: 2, name: '基于大数据的专利分析平台', type: '发明专利', applicant: '山东科技大学', status: '审查中', createTime: '2024-03-20' },
]
</script>

<style lang="scss" scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
