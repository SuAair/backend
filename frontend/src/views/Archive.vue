<template>
  <div class="archive-page">
    <div class="container">
      <div class="page-header fade-in-up">
        <h1 class="page-title">
          <span class="title-prefix">~/</span> 归档
        </h1>
        <p class="page-desc">全部 {{ total }} 篇文章，持续更新中...</p>
      </div>

      <!-- Filter -->
      <div class="filter-bar fade-in-up fade-in-up-1">
        <button
          v-for="cat in categories"
          :key="cat.id || 'all'"
          class="filter-btn"
          :class="{ active: activeCategory === (cat.id || null) }"
          @click="filterByCategory(cat.id)"
        >{{ cat.name }}</button>
      </div>

      <!-- Loading -->
      <div v-if="loading" class="archive-list">
        <div v-for="i in 6" :key="i" class="archive-item-skeleton">
          <div class="skeleton" style="height: 16px; width: 120px; margin-bottom: 8px;"></div>
          <div class="skeleton" style="height: 22px; width: 60%; margin-bottom: 6px;"></div>
          <div class="skeleton" style="height: 14px; width: 40%;"></div>
        </div>
      </div>

      <!-- Grouped by year -->
      <div v-else class="archive-groups">
        <div
          v-for="(group, year) in groupedArticles"
          :key="year"
          class="archive-group fade-in-up"
        >
          <div class="year-label">{{ year }}</div>
          <div class="year-articles">
            <router-link
              v-for="article in group"
              :key="article.id"
              :to="`/article/${article.id}`"
              class="archive-item"
            >
              <span class="archive-date">{{ formatMonth(article.createdAt) }}</span>
              <span class="archive-title">{{ article.title }}</span>
              <span class="archive-category" v-if="article.categoryName">{{ article.categoryName }}</span>
              <span class="archive-views">{{ article.views || 0 }} 阅读</span>
            </router-link>
          </div>
        </div>
      </div>

      <div v-if="!loading && Object.keys(groupedArticles).length === 0" class="empty-state">
        <p>暂无归档文章</p>
      </div>
    </div>
  </div>
</template>

<script>
import { getArticles } from '@/api'
import dayjs from 'dayjs'

export default {
  name: 'Archive',
  data() {
    return {
      articles: [],
      total: 0,
      loading: true,
      activeCategory: null,
      categories: [
        { id: null, name: '全部' },
        { id: 1, name: '前端' },
        { id: 2, name: '后端' },
        { id: 3, name: '工具' },
        { id: 4, name: '随笔' }
      ]
    }
  },
  computed: {
    groupedArticles() {
      const groups = {}
      this.articles.forEach(a => {
        const year = dayjs(a.createdAt).year()
        if (!groups[year]) groups[year] = []
        groups[year].push(a)
      })
      // Sort years descending
      const sorted = {}
      Object.keys(groups).sort((a, b) => b - a).forEach(k => { sorted[k] = groups[k] })
      return sorted
    }
  },
  mounted() {
    this.fetchArticles()
  },
  methods: {
    async fetchArticles() {
      this.loading = true
      try {
        const params = { page: 1, size: 100 }
        if (this.activeCategory) params.categoryId = this.activeCategory
        const res = await getArticles(params)
        const data = res.data || {}
        this.articles = data.records || []
        this.total = data.total || 0
      } catch (e) {
        this.articles = this.getDemo()
        this.total = this.articles.length
      } finally {
        this.loading = false
      }
    },
    filterByCategory(id) {
      this.activeCategory = id
      this.fetchArticles()
    },
    formatMonth(date) {
      return dayjs(date).format('MM-DD')
    },
    getDemo() {
      return [
        { id: 1, title: 'Vue3 响应式原理深度剖析', categoryName: '前端', views: 3420, createdAt: '2024-12-15T10:00:00' },
        { id: 2, title: 'Spring Boot 3 + GraalVM：AOT 编译实战', categoryName: '后端', views: 2180, createdAt: '2024-12-10T14:00:00' },
        { id: 3, title: 'GitHub Actions CI/CD 流水线搭建', categoryName: '工具', views: 1560, createdAt: '2024-11-28T09:00:00' },
        { id: 4, title: 'TypeScript 类型体操进阶', categoryName: '前端', views: 2890, createdAt: '2024-11-20T11:00:00' },
        { id: 5, title: 'MySQL 索引优化实战', categoryName: '后端', views: 4100, createdAt: '2024-11-10T15:00:00' },
        { id: 6, title: 'Docker 从入门到精通', categoryName: '工具', views: 5200, createdAt: '2024-10-25T10:00:00' },
        { id: 7, title: 'React Hooks 最佳实践', categoryName: '前端', views: 3100, createdAt: '2023-12-15T10:00:00' },
        { id: 8, title: 'Redis 缓存设计与实践', categoryName: '后端', views: 4600, createdAt: '2023-11-20T14:00:00' }
      ]
    }
  }
}
</script>

<style lang="scss" scoped>
.archive-page {
  padding: calc(var(--header-height) + 60px) 0 100px;
}

.page-header {
  margin-bottom: 40px;
}

.page-title {
  font-family: var(--font-display);
  font-size: 2.5rem;
  font-weight: 700;
  margin-bottom: 10px;

  .title-prefix {
    color: var(--accent-amber);
    font-family: var(--font-mono);
  }
}

.page-desc {
  font-family: var(--font-sans);
  font-size: 15px;
  color: var(--text-secondary);
}

.filter-bar {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
  margin-bottom: 40px;
}

.filter-btn {
  font-family: var(--font-sans);
  font-size: 13px;
  padding: 6px 16px;
  border-radius: 100px;
  border: 1px solid var(--border-color);
  background: transparent;
  color: var(--text-secondary);
  cursor: pointer;
  transition: all var(--transition-fast);

  &:hover { border-color: rgba(240, 165, 0, 0.3); color: var(--accent-amber); }
  &.active { background: var(--accent-amber); border-color: var(--accent-amber); color: #0a0a0f; }
}

.archive-groups {
  display: flex;
  flex-direction: column;
  gap: 48px;
}

.archive-group {
  display: flex;
  gap: 32px;
}

.year-label {
  font-family: var(--font-display);
  font-size: 3rem;
  font-weight: 700;
  color: var(--border-color);
  width: 80px;
  flex-shrink: 0;
  line-height: 1;
  padding-top: 4px;
  letter-spacing: -2px;
}

.year-articles {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 2px;
}

.archive-item {
  display: grid;
  grid-template-columns: 60px 1fr auto auto;
  gap: 16px;
  align-items: center;
  padding: 14px 16px;
  border-radius: var(--radius-sm);
  transition: all var(--transition-fast);
  border-bottom: 1px solid rgba(255,255,255,0.03);

  &:hover {
    background: var(--bg-card);
    .archive-title { color: var(--accent-amber); }
  }
}

.archive-date {
  font-family: var(--font-mono);
  font-size: 13px;
  color: var(--accent-amber);
  opacity: 0.7;
}

.archive-title {
  font-family: var(--font-sans);
  font-size: 15px;
  color: var(--text-primary);
  transition: color var(--transition-fast);
}

.archive-category {
  font-family: var(--font-sans);
  font-size: 12px;
  padding: 2px 10px;
  background: var(--accent-purple-dim);
  color: var(--accent-purple);
  border-radius: 100px;
}

.archive-views {
  font-family: var(--font-mono);
  font-size: 12px;
  color: var(--text-muted);
  white-space: nowrap;
}

.archive-list {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.archive-item-skeleton {
  padding: 16px;
  border-radius: var(--radius-sm);
}

.empty-state {
  text-align: center;
  padding: 80px 0;
  color: var(--text-secondary);
}

@media (max-width: 768px) {
  .archive-item {
    grid-template-columns: 50px 1fr;
    grid-template-rows: auto auto;
    .archive-category, .archive-views { display: none; }
  }
  .year-label { font-size: 2rem; width: 60px; }
}
</style>
