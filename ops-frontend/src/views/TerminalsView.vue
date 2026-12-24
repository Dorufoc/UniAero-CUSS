<template>
  <el-card>
    <template #header><b>终端机列表</b></template>
    <el-table :data="rows" stripe>
      <el-table-column prop="id" label="终端号" width="100" />
      <el-table-column prop="ip" label="IP 地址" />
      <el-table-column prop="location" label="位置" />
      <el-table-column prop="status" label="状态">
        <template #default="{ row }">
          <el-tag :type="row.status === '在线' ? 'success' : 'danger'">{{ row.status }}</el-tag>
        </template>
      </el-table-column>
    </el-table>
  </el-card>
</template>

<script setup>
const rows = [
  { id: 'CUS-001', ip: '192.168.1.11', location: 'T2 值机岛 A', status: '在线' },
  { id: 'CUS-002', ip: '192.168.1.12', location: 'T2 值机岛 A', status: '在线' },
  { id: 'CUS-003', ip: '192.168.1.13', location: 'T2 值机岛 B', status: '离线' },
]
</script>
