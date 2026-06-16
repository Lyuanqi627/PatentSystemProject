<template>
  <el-menu
    :default-active="route.path"
    :collapse="appStore.sidebarCollapsed"
    :background-color="sidebarBg"
    :text-color="sidebarText"
    :active-text-color="sidebarActiveText"
    router
    unique-opened
  >
    <div class="sidebar-logo">
      <span v-if="!appStore.sidebarCollapsed">专利服务平台</span>
      <span v-else>专</span>
    </div>

    <template v-for="item in menuItems" :key="item.path">
      <!-- 有子菜单 -->
      <el-sub-menu v-if="item.children?.length" :index="item.path">
        <template #title>
          <el-icon v-if="item.meta?.icon">
            <Component :is="item.meta.icon" />
          </el-icon>
          <span>{{ item.meta?.title }}</span>
        </template>
        <el-menu-item v-for="child in item.children" :key="child.path" :index="`${item.path}/${child.path}`">
          {{ child.meta?.title }}
        </el-menu-item>
      </el-sub-menu>

      <!-- 无子菜单 -->
      <el-menu-item v-else :index="item.path">
        <el-icon v-if="item.meta?.icon">
          <Component :is="item.meta.icon" />
        </el-icon>
        <template #title>{{ item.meta?.title }}</template>
      </el-menu-item>
    </template>
  </el-menu>
</template>

<script setup lang="ts">
import { useRoute } from 'vue-router'
import { useAppStore } from '@/stores/app'
import router from '@/router'

const route = useRoute()
const appStore = useAppStore()

const sidebarBg = '#304156'
const sidebarText = '#bfcbd9'
const sidebarActiveText = '#409eff'

// 从路由配置生成菜单
const menuItems = router.options.routes.filter((r) => !r.meta?.hidden)
</script>

<style lang="scss" scoped>
.sidebar-logo {
  height: 56px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 18px;
  font-weight: bold;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}
.el-menu {
  border-right: none;
}
</style>
