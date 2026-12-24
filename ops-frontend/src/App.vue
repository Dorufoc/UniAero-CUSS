<template>
  <el-container style="height: 100vh;">
    <el-aside width="220px" style="background:#0b3d91;color:#fff;">
      <div style="padding:16px;font-size:16px;font-weight:600;border-bottom:1px solid rgba(255,255,255,0.2);">
        UniAero 运维台
      </div>
      <el-menu
        :default-active="activeMenu"
        router
        background-color="#0b3d91"
        text-color="#cfd8ef"
        active-text-color="#fff"
      >
        <el-menu-item index="/dashboard">
          <el-icon><Odometer /></el-icon><span>总览</span>
        </el-menu-item>
        <el-menu-item index="/terminals">
          <el-icon><Monitor /></el-icon><span>终端机状态</span>
        </el-menu-item>
        <el-menu-item index="/flights">
          <el-icon><Place /></el-icon><span>航班管理</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header style="background:#fff;border-bottom:1px solid #e4e7ed;">
        <span style="color:#606266;">总服务器 & 终端机运维</span>
      </el-header>
      <el-main>
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { useRoute } from 'vue-router'
import { computed } from 'vue'
import { Odometer, Monitor, Place } from '@element-plus/icons-vue'

const route = useRoute()
const activeMenu = computed(() => route.path)
</script>
