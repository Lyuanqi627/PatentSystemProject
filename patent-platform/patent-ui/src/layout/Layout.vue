<template>
  <div class="app-layout">
    <!-- 侧边栏 -->
    <div class="sidebar-container" :class="{ collapsed: appStore.sidebarCollapsed }">
      <Sidebar />
    </div>

    <!-- 主区域 -->
    <div class="main-container">
      <Header />
      <div class="app-main">
        <router-view />
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import Sidebar from './Sidebar.vue'
import Header from './Header.vue'
import { useAppStore } from '@/stores/app'

const appStore = useAppStore()
</script>
