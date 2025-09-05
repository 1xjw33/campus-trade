<template>
  <div>
    <el-input
      v-model="keyword"
      placeholder="输入关键词搜索商品"
      style="width: 300px"
      @keyup.enter="doSearch"
    />
    <el-button type="primary" @click="doSearch">搜索</el-button>

    <el-row :gutter="20" style="margin-top: 20px">
      <el-col :span="6" v-for="item in page.records" :key="item.id">
        <el-card :body-style="{ padding: '10px' }">
          <img :src="item.cover || 'https://via.placeholder.com/150'" class="cover" />
          <div class="title">{{ item.title }}</div>
          <div class="price">¥{{ item.price }}</div>
        </el-card>
      </el-col>
    </el-row>

    <el-pagination
      v-model:current-page="current"
      :total="page.total"
      :page-size="10"
      @current-change="doSearch"
      style="margin-top: 20px; justify-content: center"
    />
  </div>
</template>

<script setup>
import { ref } from 'vue'
import axios from 'axios'

const keyword = ref('')
const current = ref(1)
const page = ref({ records: [], total: 0 })

async function doSearch() {
  const res = await axios.get('/api/goods/search', {
    params: { keyword: keyword.value, current: current.value }
  })
  page.value = res.data
}
doSearch()
</script>

<style scoped>
.cover {
  width: 100%;
  height: 150px;
  object-fit: cover;
}
.title {
  margin: 8px 0;
  font-size: 14px;
}
.price {
  color: #f56c6c;
  font-weight: bold;
}
</style>