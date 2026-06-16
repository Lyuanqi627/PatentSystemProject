<template>
  <el-card>
    <template #header>
      <div class="card-header">
        <span>角色管理</span>
        <el-button type="primary" size="small">新增角色</el-button>
      </div>
    </template>

    <el-table :data="tableData" border stripe>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="角色名称" width="150" />
      <el-table-column prop="code" label="角色标识" width="150" />
      <el-table-column prop="description" label="描述" />
      <el-table-column prop="status" label="状态" width="80" />
      <el-table-column label="操作" width="200" fixed="right">
        <el-button link type="primary" size="small">编辑</el-button>
        <el-button link type="primary" size="small">分配权限</el-button>
        <el-button link type="danger" size="small">删除</el-button>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script setup lang="ts">
const tableData = [
  { id: 1, name: '超级管理员', code: 'ROLE_SUPER_ADMIN', description: '系统超级管理员', status: '启用' },
  { id: 2, name: '企业用户', code: 'ROLE_ENTERPRISE', description: '企业用户', status: '启用' },
  { id: 3, name: '高校用户', code: 'ROLE_UNIVERSITY', description: '高校用户', status: '启用' },
]
</script>
