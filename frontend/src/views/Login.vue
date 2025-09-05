<template>
  <el-card style="width: 400px; margin: 100px auto">
    <template #header>登录/注册</template>
    <el-form>
      <el-form-item label="用户名">
        <el-input v-model="form.username" />
      </el-form-item>
      <el-form-item label="密码">
        <el-input type="password" v-model="form.password" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="login">登录</el-button>
        <el-button @click="register">注册</el-button>
      </el-form-item>
    </el-form>
  </el-card>
</template>

<script setup>
import { reactive } from 'vue'
import axios from 'axios'
import { useRouter } from 'vue-router'

const router = useRouter()
const form = reactive({ username: '', password: '' })

async function login() {
  const res = await axios.post('/api/user/login', null, { params: form })
  localStorage.setItem('token', res.data)
  localStorage.setItem('user', form.username)
  router.push('/')
}

async function register() {
  await axios.post('/api/user/register', null, { params: form })
  ElMessage.success('注册成功，请登录')
}
</script>