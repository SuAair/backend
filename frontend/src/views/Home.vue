<template>
  <div class="home-page">
    <!-- Hero Section -->
    <section class="hero fade-in-up">
      <div class="hero-bg"></div>
      <div class="container hero-content">
        <div class="hero-label">
          <span class="hero-label-dot"></span>
          欢迎来到{{ siteTitle }}
        </div>
        <h1 class="hero-title">
          {{ heroTitle1 }}<br>
          <em>{{ heroTitle2 }}</em>
        </h1>
        <p class="hero-desc">
          {{ heroDesc }}
        </p>
        <div class="hero-actions">
          <a href="#articles" class="btn btn-amber">
            <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 5v14M5 12l7 7 7-7"/></svg>
            开始阅读
          </a>
          <router-link to="/about" class="btn btn-ghost">
            关于我 →
          </router-link>
        </div>
        <div class="hero-stats">
          <div class="stat-item">
            <span class="stat-num">{{ totalArticles }}</span>
            <span class="stat-label">篇文章</span>
          </div>
          <div class="stat-sep"></div>
          <div class="stat-item">
            <span class="stat-num">{{ totalViews }}</span>
            <span class="stat-label">次阅读</span>
          </div>
          <div class="stat-sep"></div>
          <div class="stat-item">
            <span class="stat-num">{{ categoryCount }}</span>
            <span class="stat-label">个分类</span>
          </div>
        </div>
      </div>
    </section>

    <!-- Articles -->
    <section id="articles" class="articles-section">
      <div class="container">
        <div class="content-wrapper">
          <!-- Main -->
          <main class="articles-main">
            <!-- Filter bar -->
            <div class="filter-bar fade-in-up fade-in-up-1">
              <button
                v-for="cat in filterCategories"
                :key="cat.id || 'all'"
                class="filter-btn"
                :class="{ active: activeCategory === (cat.id || null) }"
                @click="filterByCategory(cat.id)"
              >
                {{ cat.name }}
              </button>
            </div>

            <!-- Skeleton loading -->
            <div v-if="loading" class="articles-grid">
              <div v-for="i in 6" :key="i" class="article-card-skeleton glass-card">
                <div class="skeleton" style="height: 180px; margin-bottom: 16px; border-radius: 8px;"></div>
                <div class="skeleton" style="height: 20px; width: 60%; margin-bottom: 8px;"></div>
                <div class="skeleton" style="height: 16px; margin-bottom: 6px;"></div>
                <div class="skeleton" style="height: 16px; width: 75%;"></div>
              </div>
            </div>

            <!-- Articles grid -->
            <div v-else-if="articles.length" class="articles-grid">
              <ArticleCard
                v-for="(article, idx) in articles"
                :key="article.id"
                :article="article"
                :class="`fade-in-up fade-in-up-${Math.min(idx + 1, 5)}`"
              />
            </div>

            <!-- Empty -->
            <div v-else class="empty-state">
              <div class="empty-icon">📭</div>
              <p>还没有文章，<router-link to="/admin">去写一篇</router-link>吧 ✍️</p>
            </div>

            <!-- Pagination -->
            <div class="pagination-wrap" v-if="total > 0">
              <el-pagination
                background
                layout="prev, pager, next"
                :total="total"
                :page-size="pageSize"
                :current-page.sync="currentPage"
                @current-change="handlePageChange"
              />
            </div>
          </main>

          <!-- Sidebar -->
          <Sidebar :data="sidebarData" class="fade-in-up fade-in-up-2" />
        </div>
      </div>
    </section>
  </div>
</template>

<script>
import ArticleCard from '@/components/ArticleCard.vue'
import Sidebar from '@/components/Sidebar.vue'
import { getArticles, getSidebar } from '@/api'

export default {
  name: 'Home',
  components: { ArticleCard, Sidebar },
  data() {
    return {
      articles: [],
      total: 0,
      pageSize: 9,
      currentPage: 1,
      loading: false,
      sidebarData: {},
      activeCategory: null,
      filterCategories: [
        { id: null, name: '全部' },
        { id: 1, name: '前端' },
        { id: 2, name: '后端' },
        { id: 3, name: '工具' },
        { id: 4, name: '随笔' }
      ],
      totalArticles: 0,
      totalViews: 0,
      categoryCount: 0,
      config: {}
    }
  },
  computed: {
    siteTitle() {
      return this.config.site_title || '我的数字花园'
    },
    heroTitle1() {
      return this.config.author_name ? `${this.config.author_name}的博客` : '写代码，'
    },
    heroTitle2() {
      return this.config.author_bio || '也写生活。'
    },
    heroDesc() {
      return this.config.site_subtitle || '一个关于技术、设计与生活的博客。'
    }
  },
  mounted() {
    this.fetchArticles()
    this.fetchSidebar()
    this.fetchStats()
    this.fetchConfig()
  },
  methods: {
    async fetchConfig() {
      try {
        const res = await fetch('http://localhost:8080/api/config').then(r => r.json())
        this.config = res.data || {}
      } catch (e) {}
    },
    async fetchStats() {
      try {
        const res = await fetch('http://localhost:8080/api/stats').then(r => r.json())
        if (res.data) {
          this.totalArticles = res.data.articles || 0
          this.totalViews = res.data.views || 0
          this.categoryCount = res.data.categories || 0
        }
      } catch (e) {
        console.error('获取统计失败', e)
      }
    },
    async fetchArticles() {
      this.loading = true
      try {
        const params = {
          page: this.currentPage,
          size: this.pageSize
        }
        if (this.activeCategory) params.categoryId = this.activeCategory
        const res = await getArticles(params)
        const data = res.data || {}
        this.articles = data.records || []
        this.total = data.total || 0
      } catch (e) {
        console.error('获取文章失败', e)
        // 演示数据
        this.articles = this.getDemoArticles()
        this.total = 3
      } finally {
        this.loading = false
      }
    },
    async fetchSidebar() {
      try {
        const res = await getSidebar()
        this.sidebarData = res.data || {}
      } catch (e) {
        console.error('获取侧边栏失败', e)
      }
    },
    filterByCategory(id) {
      this.activeCategory = id
      this.currentPage = 1
      this.fetchArticles()
    },
    handlePageChange(page) {
      this.currentPage = page
      this.fetchArticles()
      window.scrollTo({ top: 0, behavior: 'smooth' })
    },
    getDemoArticles() {
      return [
        {
          id: 1,
          title: 'Vue3 响应式原理深度剖析：从 Proxy 到依赖追踪',
          summary: '深入理解 Vue3 的响应式系统，探讨 Proxy 的工作原理、依赖收集机制、以及 computed 和 watch 的实现细节。通过源码分析和实际案例，帮助你彻底掌握 Vue3 的响应式核心。',
          coverImage: 'https://images.unsplash.com/photo-1555066931-4365d14bab8c?w=800&q=80',
          views: 3420,
          likes: 156,
          commentCount: 23,
          categoryName: '前端',
          tags: [{ id: 1, name: 'Vue3' }, { id: 2, name: 'JavaScript' }],
          createdAt: '2024-12-15T10:00:00'
        },
        {
          id: 2,
          title: 'Spring Boot 3 + GraalVM：AOT 编译实战与性能对比',
          summary: '探索 Spring Boot 3 的原生镜像（AOT）支持，结合 GraalVM 实现极速启动。通过实际压测数据，对比传统 JVM 启动速度与内存占用，展示云原生时代的 Java 新范式。',
          coverImage: 'https://images.unsplash.com/photo-1518770660439-4636190af475?w=800&q=80',
          views: 2180,
          likes: 98,
          commentCount: 15,
          categoryName: '后端',
          tags: [{ id: 3, name: 'Spring Boot' }, { id: 4, name: 'GraalVM' }],
          createdAt: '2024-12-10T14:30:00'
        },
        {
          id: 3,
          title: '用 GitHub Actions 打造全自动化 CI/CD 流水线',
          summary: '手把手教你用 GitHub Actions 搭建从代码提交到生产部署的完整流水线。涵盖单元测试、代码质量检查、Docker 镜像构建、多环境部署、以及自动回滚机制。',
          coverImage: 'https://images.unsplash.com/photo-1618401471353-b98afee0b2eb?w=800&q=80',
          views: 1560,
          likes: 72,
          commentCount: 8,
          categoryName: '工具',
          tags: [{ id: 5, name: 'DevOps' }, { id: 6, name: 'CI/CD' }],
          createdAt: '2024-12-05T09:00:00'
        }
      ]
    }
  }
}
</script>

<style lang="scss" scoped>
/* Hero */
.hero {
  position: relative;
  padding: 100px 0 80px;
  overflow: hidden;
}

.hero-bg {
  position: absolute;
  inset: 0;
  background:
    radial-gradient(ellipse 80% 60% at 50% 0%, rgba(59, 130, 246, 0.06) 0%, transparent 60%),
    radial-gradient(ellipse 60% 40% at 80% 100%, rgba(139, 92, 246, 0.04) 0%, transparent 50%);
  pointer-events: none;
}

.hero-content {
  text-align: center;
  position: relative;
  z-index: 1;
}

.hero-label {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  font-family: var(--font-sans);
  font-size: 13px;
  color: var(--accent-amber);
  background: var(--accent-amber-dim);
  border: 1px solid rgba(240, 165, 0, 0.2);
  padding: 6px 16px;
  border-radius: 100px;
  margin-bottom: 28px;
}

.hero-label-dot {
  width: 6px;
  height: 6px;
  background: var(--accent-amber);
  border-radius: 50%;
  animation: pulse 2s infinite;
}

@keyframes pulse {
  0%, 100% { opacity: 1; transform: scale(1); }
  50% { opacity: 0.5; transform: scale(0.8); }
}

.hero-title {
  font-family: var(--font-display);
  font-size: clamp(2.5rem, 6vw, 4.5rem);
  font-weight: 700;
  color: var(--text-heading);
  line-height: 1.15;
  margin-bottom: 24px;
  letter-spacing: -1px;

  em {
    font-style: italic;
    background: linear-gradient(135deg, var(--accent-amber), var(--accent-purple));
    -webkit-background-clip: text;
    -webkit-text-fill-color: transparent;
    background-clip: text;
  }
}

.hero-desc {
  font-family: var(--font-serif);
  font-size: 18px;
  color: var(--text-secondary);
  max-width: 560px;
  margin: 0 auto 36px;
  line-height: 1.8;
}

.hero-actions {
  display: flex;
  justify-content: center;
  gap: 14px;
  margin-bottom: 60px;
  flex-wrap: wrap;
}

.hero-stats {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 32px;
}

.stat-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 2px;
}

.stat-num {
  font-family: var(--font-display);
  font-size: 28px;
  font-weight: 700;
  color: var(--accent-blue);
  line-height: 1;
}

.stat-label {
  font-family: var(--font-sans);
  font-size: 12px;
  color: var(--text-muted);
  text-transform: uppercase;
  letter-spacing: 1px;
}

.stat-sep {
  width: 1px;
  height: 32px;
  background: var(--border-color);
}

/* Articles section */
.articles-section {
  padding: 20px 0 80px;
}

.content-wrapper {
  display: flex;
  gap: 32px;
  align-items: flex-start;
}

.articles-main {
  flex: 1;
  min-width: 0;
}

.filter-bar {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
  margin-bottom: 24px;
}

.filter-btn {
  font-family: var(--font-sans);
  font-size: 13px;
  font-weight: 500;
  padding: 6px 16px;
  border-radius: 100px;
  border: 1px solid var(--border-color);
  background: transparent;
  color: var(--text-secondary);
  cursor: pointer;
  transition: all var(--transition-fast);

  &:hover {
    border-color: rgba(240, 165, 0, 0.3);
    color: var(--accent-amber);
  }

  &.active {
    background: var(--accent-amber);
    border-color: var(--accent-amber);
    color: #0a0a0f;
  }
}

.articles-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}

.empty-state {
  text-align: center;
  padding: 80px 0;
  color: var(--text-secondary);

  .empty-icon {
    font-size: 48px;
    margin-bottom: 16px;
  }

  a { color: var(--accent-amber); border-bottom: 1px solid rgba(240, 165, 0, 0.3); }
}

.pagination-wrap {
  display: flex;
  justify-content: center;
  margin-top: 40px;
}

.hide-mobile { display: inline; }

@media (max-width: 900px) {
  .content-wrapper { flex-direction: column; }
  .hide-mobile { display: none; }
}
</style>
