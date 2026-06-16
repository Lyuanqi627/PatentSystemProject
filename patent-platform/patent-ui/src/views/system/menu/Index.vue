<template>
  <el-card>
    <template #header>
      <div class="card-header">
        <span>菜单管理</span>
        <el-button type="primary" size="small">新增菜单</el-button>
      </div>
    </template>

    <el-table :data="tableData" border stripe row-key="id" default-expand-all :tree-props="{ children: 'children' }">
      <el-table-column prop="name" label="菜单名称" min-width="200" />
      <el-table-column prop="icon" label="图标" width="80" />
      <el-table-column prop="path" label="路由路径" width="200" />
      <el-table-column prop="sort" label="排序" width="60" />
      <el-table-column prop="status" label="状态" width="80" />
      <el-table-column label="操作" width="200" fixed="right">
        <el-button link type="primary" size="small">编辑</el-button>
        <el-button link type="danger" size="small">删除</el-button>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script setup lang="ts">
const tableData = [
  { id: 1, name: '系统管理', icon: 'Setting', path: '/system', sort: 1, status: '启用', children: [
    { id: 11, name: '用户管理', icon: '', path: '/system/user', sort: 1, status: '启用' },
    { id: 12, name: '角色管理', icon: '', path: '/system/role', sort: 2, status: '启用' },
    { id: 13, name: '菜单管理', icon: '', path: '/system/menu', sort: 3, status: '启用' },
  ]},
  { id: 2, name: '专利管理', icon: 'Document', path: '/patent', sort: 2, status: '启用' },
]
</script>
