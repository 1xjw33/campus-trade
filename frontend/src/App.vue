<template>
  <el-container>
    <el-header>
      <el-menu mode="horizontal" router>
        <el-menu-item index="/">首页</el-menu-item>
        <el-menu-item index="/publish">发布商品</el-menu-item>
        <el-menu-item index="/login" v-if="!user">登录</el-menu-item>
        <el-sub-menu v-else :title="user">
          <el-menu-item @click="logout">退出</el-menu-item>
        </el-sub-menu>
      </el-menu>
    </el-header>

    <el-main>
      <router-view />
    </el-main>
  </el-container>
</template>

<script setup>
import { ref } from 'vue'
const user = ref(localStorage.getItem('user'))
function logout() {
  localStorage.removeItem('token')
  localStorage.removeItem('user')
  location.reload()
}
</script>

<style scoped>
.el-header {
  padding: 0;
}
</style>