<template>
  <div>
    <h2>车辆管理</h2>
    <a-button type="primary" @click="load">刷新</a-button>
    <div v-for="v in vehicles" :key="v.id">{{ v.cheliangmingcheng }} {{ v.chepaihao }}</div>
  </div>
</template>
<script setup>
import { ref } from 'vue'
const vehicles = ref([])
const load = async () => {}
</script>
