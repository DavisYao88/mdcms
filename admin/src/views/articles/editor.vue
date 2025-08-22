<template>
  <div>
    <iframe ref="iframe" :src="url" width="100%" :style="{ height: iframeHeight + 'px' }" class="iframe"></iframe>
  </div>
</template>

<script>
import { getToken } from '@/utils/auth'

export default {
  name: 'ArticleEditor',
  data() {
    return {
      iframeHeight: 0
    }
  },
  computed: {
    url() {
      return import.meta.env.VITE_APP_MD_PROJECT_URL + `?token=Bearer ${getToken()}`
    }
  },
  mounted() {
    this.setIframeHeight();
    window.addEventListener('resize', this.setIframeHeight);
  },
  beforeDestroy() {
    window.removeEventListener('resize', this.setIframeHeight);
  },
  methods: {
    setIframeHeight() {
      // 获取页面可视区域高度
      this.iframeHeight = window.innerHeight - this.$refs.iframe.getBoundingClientRect().top;
    }
  }
}
</script>

<style scoped>
/* 在这里添加组件样式 */
.iframe{
  border: none;
  outline: none;
}
</style>