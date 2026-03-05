<template>
  <el-container style="height: 100vh">
    <el-aside width="220px" style="background: #1f5f3a; color: #fff">
      <div style="padding: 16px; font-weight: bold">莞香种植管理系统</div>
      <el-menu
        :default-active="$route.path"
        router
        background-color="#1f5f3a"
        text-color="#fff"
        active-text-color="#ffd04b"
      >
        <el-menu-item index="/">首页</el-menu-item>
        <el-sub-menu index="basic">
          <template #title>基础档案</template>
          <el-menu-item index="/system-user">系统用户</el-menu-item>
          <el-menu-item index="/planting-base">种植基地</el-menu-item>
          <el-menu-item index="/aquilaria-tree">莞香树种</el-menu-item>
        </el-sub-menu>
        <el-sub-menu index="planting">
          <template #title>种植管理</template>
          <el-menu-item index="/planting-batch">种植批次</el-menu-item>
          <el-menu-item index="/daily-care-record">日常管护</el-menu-item>
          <el-menu-item index="/pest-control-record">病虫害防治</el-menu-item>
        </el-sub-menu>
        <el-sub-menu index="process">
          <template #title>生产流转</template>
          <el-menu-item index="/harvest-record">采收记录</el-menu-item>
          <el-menu-item index="/processing-record">加工处理</el-menu-item>
          <el-menu-item index="/warehouse-info">仓储信息</el-menu-item>
          <el-menu-item index="/sales-record">销售记录</el-menu-item>
        </el-sub-menu>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header style="background: #fff; border-bottom: 1px solid #eee">管理后台</el-header>
      <el-main style="background: #f5f7fa">
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>
