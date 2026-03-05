<template>
  <CrudScaffold :title="meta.title" :path="meta.path" :fields="meta.fields" />
</template>

<script setup>
import { useRoute } from 'vue-router'
import CrudScaffold from '../components/CrudScaffold.vue'
const route = useRoute()
const meta = route.meta
</script>
