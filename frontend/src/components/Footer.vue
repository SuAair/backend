<template>
  <footer class="site-footer">
    <div class="container footer-inner">
      <div class="footer-left">
        <span class="footer-logo">[ {{ config.site_title || 'MyBlog' }} ]</span>
        <p class="footer-desc">{{ config.site_subtitle || '记录技术，也记录生活。' }}</p>
      </div>
      <div class="footer-right">
        <div class="footer-links">
          <router-link to="/">首页</router-link>
          <router-link to="/archive">归档</router-link>
          <router-link to="/about">关于</router-link>
          <router-link to="/links">友链</router-link>
        </div>
        <p class="footer-copy">
          © {{ year }} {{ config.site_title || 'MyBlog' }} · Built with ☕ & ❤️
        </p>
        <p class="footer-icp" v-if="config.icp_number">
          <a href="https://beian.miit.gov.cn/" target="_blank">{{ config.icp_number }}</a>
        </p>
        <p class="footer-runtime" v-if="config.start_date">
          🕛 本站已运行 {{ runDays }} 天
        </p>
      </div>
    </div>
  </footer>
</template>

<script>
import { getConfig } from '@/api'

export default {
  name: 'SiteFooter',
  data() {
    return {
      config: {}
    }
  },
  computed: {
    year() {
      return new Date().getFullYear()
    },
    runDays() {
      if (!this.config.start_date) return 0
      const start = new Date(this.config.start_date)
      const now = new Date()
      return Math.floor((now - start) / (1000 * 60 * 60 * 24))
    }
  },
  mounted() {
    this.loadConfig()
  },
  methods: {
    async loadConfig() {
      try {
        const res = await getConfig()
        this.config = res.data || {}
      } catch (e) {}
    }
  }
}
</script>

<style lang="scss" scoped>
.site-footer {
  border-top: 1px solid var(--border-color);
  padding: 40px 0;
  background: var(--bg-secondary);
}

.footer-inner {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 24px;
  flex-wrap: wrap;
}

.footer-logo {
  font-family: var(--font-mono);
  font-size: 16px;
  font-weight: 600;
  color: var(--accent-blue);
  display: block;
  margin-bottom: 8px;
}

.footer-desc {
  font-family: var(--font-sans);
  font-size: 13px;
  color: var(--text-muted);
  line-height: 1.7;
}

.footer-right {
  text-align: right;
}

.footer-links {
  display: flex;
  gap: 20px;
  margin-bottom: 12px;
  justify-content: flex-end;

  a {
    font-family: var(--font-sans);
    font-size: 13px;
    color: var(--text-muted);
    transition: color var(--transition-fast);
    &:hover { color: var(--accent-blue); }
  }
}

.footer-copy {
  font-family: var(--font-mono);
  font-size: 12px;
  color: var(--text-muted);
  margin-bottom: 8px;
}

.footer-icp {
  font-size: 12px;
  color: var(--text-muted);
  margin-bottom: 4px;

  a {
    color: var(--text-muted);
    &:hover { color: var(--accent-blue); }
  }
}

.footer-runtime {
  font-size: 12px;
  color: var(--text-muted);
}

@media (max-width: 600px) {
  .footer-inner { flex-direction: column; align-items: flex-start; }
  .footer-right { text-align: left; }
  .footer-links { justify-content: flex-start; }
}
</style>