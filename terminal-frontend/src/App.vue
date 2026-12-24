<template>
  <el-container style="height: 100vh;">
    <el-header style="display:flex;align-items:center;gap:12px;background:#0b3d91;color:#fff;">
      <el-icon><Tickets /></el-icon>
      <span style="font-size:18px;font-weight:600;">UniAero CUSS 值机终端</span>
    </el-header>
    <el-main>
      <router-view />
    </el-main>
  </el-container>
</template>

<script setup>
import { Tickets } from '@element-plus/icons-vue'
</script>
