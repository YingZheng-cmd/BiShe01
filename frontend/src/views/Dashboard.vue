<template>
  <el-row :gutter="12">
    <el-col :span="6" v-for="item in cards" :key="item.title">
      <el-card>
        <div>{{ item.title }}</div>
        <h2>{{ item.value }}</h2>
      </el-card>
    </el-col>
  </el-row>
  <el-card style="margin-top: 16px">欢迎使用莞香种植管理系统，已完成基础前后端 CRUD 骨架搭建。</el-card>
</template>

<script setup>
const cards = [
  { title: '本月新增批次', value: 0 },
  { title: '管护记录数', value: 0 },
  { title: '库存总量', value: 0 },
  { title: '本月销售额', value: 0 }
]
</script>
