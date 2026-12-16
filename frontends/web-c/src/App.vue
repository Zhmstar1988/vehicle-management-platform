<template>
  <el-container style="height: 100vh">
    <el-header>车辆管理平台 - 车主端</el-header>
    <el-main>
      <el-row :gutter="20">
        <el-col :span="8"><el-card><template #header>车辆查询</template><p>查询车辆信息</p></el-card></el-col>
        <el-col :span="8"><el-card><template #header>证件管理</template><p>查看驾驶证有效期</p></el-card></el-col>
        <el-col :span="8"><el-card><template #header>业务办理</template><p>发起保养/加油登记</p></el-card></el-col>
      </el-row>
    </el-main>
  </el-container>
</template>
<script setup>
</script>
