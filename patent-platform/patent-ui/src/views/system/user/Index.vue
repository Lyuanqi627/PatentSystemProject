<template>
  <el-card>
    <template #header>
      <div class="card-header">
        <span>用户管理</span>
        <el-button type="primary" size="small">新增用户</el-button>
      </div>
    </template>

    <el-table :data="tableData" border stripe style="width: 100%">
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="username" label="用户名" width="120" />
      <el-table-column prop="nickname" label="昵称" width="120" />
      <el-table-column prop="email" label="邮箱" width="200" />
      <el-table-column prop="phone" label="手机号" width="140" />
      <el-table-column prop="status" label="状态" width="80" />
      <el-table-column prop="createTime" label="创建时间" width="160" />
      <el-table-column label="操作" width="220" fixed="right">
        <el-button link type="primary" size="small">编辑</el-button>
        <el-button link type="primary" size="small">重置密码</el-button>
        <el-button link type="danger" size="small">删除</el-button>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script setup lang="ts">
const tableData = [
  { id: 1, username: 'admin', nickname: '管理员', email: 'admin@patent.com', phone: '13800138000', status: '启用', createTime: '2024-01-01' },
  { id: 2, username: 'zhangsan', nickname: '张三', email: 'zhangsan@patent.com', phone: '13900139000', status: '启用', createTime: '2024-02-15' },
]
</script>
