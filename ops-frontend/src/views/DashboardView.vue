<template>
  <el-row :gutter="16">
    <el-col :span="6">
      <el-card shadow="hover">
        <div style="color:#909399;">在线终端</div>
        <div style="font-size:28px;font-weight:600;">12 / 15</div>
      </el-card>
    </el-col>
    <el-col :span="6">
      <el-card shadow="hover">
        <div style="color:#909399;">今日值机数</div>
        <div style="font-size:28px;font-weight:600;">342</div>
      </el-card>
    </el-col>
    <el-col :span="6">
      <el-card shadow="hover">
        <div style="color:#909399;">故障告警</div>
        <div style="font-size:28px;font-weight:600;color:#f56c6c;">2</div>
      </el-card>
    </el-col>
    <el-col :span="6">
      <el-card shadow="hover">
        <div style="color:#909399;">CPU 平均</div>
        <div style="font-size:28px;font-weight:600;">38%</div>
      </el-card>
    </el-col>
  </el-row>
</template>

<script setup>
// 后续接入 /api/ops/dashboard
</script>
