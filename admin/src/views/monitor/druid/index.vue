<template>
   <div>
      <i-frame v-model:src="url"></i-frame>
   </div>
</template>

<script setup>
import iFrame from '@/components/iFrame'

import { ref } from 'vue'
const BASE_API = import.meta.env.VITE_APP_ENV === 'production' ? import.meta.env.VITE_APP_MD_PROJECT_URL : import.meta.env.VITE_APP_BASE_API
const url = ref(BASE_API + '/api/druid/login.html')
</script>
