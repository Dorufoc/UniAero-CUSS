<template>
  <div>
    <el-card>
      <template #header><b>值机办理</b></template>
      <el-form :model="form" label-width="100px">
        <el-form-item label="身份证号">
          <el-input v-model="form.idCard" placeholder="请输入身份证号" clearable />
        </el-form-item>
        <el-form-item label="航班号">
          <el-input v-model="form.flightNo" placeholder="如 CA1832" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" :loading="loading" @click="doCheckIn">办理值机</el-button>
        </el-form-item>
      </el-form>
      <el-alert v-if="result" :title="result" type="success" :closable="false" />
    </el-card>
  </div>
</template>

<script setup>
import { reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import axios from 'axios'

const form = reactive({ idCard: '', flightNo: '' })
const loading = ref(false)
const result = ref('')

async function doCheckIn() {
  if (!form.idCard || !form.flightNo) {
    ElMessage.warning('请填写完整')
    return
  }
  loading.value = true
  try {
    // 走 /api 代理到终端本地后端 (terminal-backend)
    const { data } = await axios.post('/api/checkin', form)
    result.value = `值机成功！座位号 ${data.seatNo}，登机口 ${data.gate}`
  } catch (e) {
    ElMessage.error('请求失败：' + (e?.response?.data?.message || e.message))
  } finally {
    loading.value = false
  }
}
</script>
