<template>
  <div id="app" class="dark-theme">
    <!-- 阅读进度条 -->
    <div class="reading-progress" :style="{ width: scrollProgress + '%' }"></div>
    
    <Header />
    <main class="main-container">
      <router-view />
    </main>
    <Footer />
  </div>
</template>

<script>
import Header from '@/components/Header.vue'
import Footer from '@/components/Footer.vue'

export default {
  name: 'App',
  components: { Header, Footer },
  data() {
    return {
      scrollProgress: 0
    }
  },
  mounted() {
    window.addEventListener('scroll', this.updateScrollProgress)
    this.loadConfig()
  },
  beforeDestroy() {
    window.removeEventListener('scroll', this.updateScrollProgress)
  },
  methods: {
    updateScrollProgress() {
      const scrollTop = window.scrollY
      const docHeight = document.documentElement.scrollHeight - window.innerHeight
      this.scrollProgress = docHeight > 0 ? (scrollTop / docHeight) * 100 : 0
    },
    async loadConfig() {
      try {
        const res = await fetch('http://localhost:8080/api/config').then(r => r.json())
        const config = res.data || {}
        
        // 更新页面标题
        if (config.site_title) {
          document.title = config.site_title
        }
        
        // 更新 meta description
        if (config.site_subtitle) {
          const metaDesc = document.getElementById('meta-desc')
          if (metaDesc) metaDesc.setAttribute('content', config.site_subtitle)
        }
        
        // 更新 favicon（如果配置了自定义图标）
        if (config.site_favicon) {
          const favicon = document.getElementById('favicon')
          if (favicon) favicon.setAttribute('href', config.site_favicon)
        }
      } catch (e) {
        console.error('加载配置失败', e)
      }
    }
  }
}
</script>