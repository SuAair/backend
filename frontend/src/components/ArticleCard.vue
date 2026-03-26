<template>
  <article class="article-card glass-card" @click="goArticle">
    <!-- Cover -->
    <div class="card-cover" v-if="article.coverImage">
      <img :src="article.coverImage" :alt="article.title" loading="lazy" />
      <div class="cover-overlay"></div>
    </div>

    <!-- Cover placeholder -->
    <div class="card-cover-placeholder" v-else>
      <div class="cover-pattern"></div>
    </div>

    <!-- Category badge -->
    <div class="category-badge" v-if="article.categoryName">
      {{ article.categoryName }}
    </div>

    <!-- Body -->
    <div class="card-body">
      <h2 class="card-title">{{ article.title }}</h2>
      <p class="card-summary">{{ article.summary }}</p>

      <!-- Meta -->
      <div class="card-meta">
        <span class="meta-item">
          <svg width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="3" y="4" width="18" height="18" rx="2" ry="2"/><line x1="16" y1="2" x2="16" y2="6"/><line x1="8" y1="2" x2="8" y2="6"/><line x1="3" y1="10" x2="21" y2="10"/></svg>
          {{ formatDate(article.createdAt) }}
        </span>
        <span class="meta-sep">·</span>
        <span class="meta-item">
          <svg width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><polyline points="12 6 12 12 16 14"/></svg>
          {{ readTime }} 分钟
        </span>
        <span class="meta-sep">·</span>
        <span class="meta-item">
          <svg width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M1 12s4-8 11-8 11 8 11 8-4 8-11 8-11-8-11-8z"/><circle cx="12" cy="12" r="3"/></svg>
          {{ article.views || 0 }}
        </span>
      </div>

      <!-- Tags -->
      <div class="card-tags" v-if="article.tags && article.tags.length">
        <span v-for="tag in article.tags.slice(0, 3)" :key="tag.id" class="tag">
          {{ tag.name }}
        </span>
      </div>
    </div>

    <!-- Hover accent line -->
    <div class="card-accent-line"></div>
  </article>
</template>

<script>
import dayjs from 'dayjs'

export default {
  name: 'ArticleCard',
  props: {
    article: { type: Object, required: true }
  },
  computed: {
    readTime() {
      const content = this.article.summary || ''
      return Math.max(1, Math.ceil(content.length / 400))
    }
  },
  methods: {
    formatDate(date) {
      if (!date) return ''
      return dayjs(date).format('YYYY-MM-DD')
    },
    goArticle() {
      this.$router.push(`/article/${this.article.id}`)
    }
  }
}
</script>

<style lang="scss" scoped>
.article-card {
  cursor: pointer;
  overflow: hidden;
  display: flex;
  flex-direction: column;
  animation-fill-mode: both;
}

/* Cover */
.card-cover {
  position: relative;
  height: 180px;
  overflow: hidden;

  img {
    width: 100%;
    height: 100%;
    object-fit: cover;
    transition: transform 0.5s ease;
  }

  .cover-overlay {
    position: absolute;
    inset: 0;
    background: linear-gradient(to bottom, transparent 40%, rgba(19, 19, 29, 0.8) 100%);
  }
}

.card-cover-placeholder {
  height: 140px;
  background: linear-gradient(135deg, #12121a 0%, #1a1a2e 100%);
  position: relative;
  overflow: hidden;

  .cover-pattern {
    position: absolute;
    inset: 0;
    background-image:
      linear-gradient(45deg, rgba(240, 165, 0, 0.03) 25%, transparent 25%),
      linear-gradient(-45deg, rgba(167, 139, 250, 0.03) 25%, transparent 25%);
    background-size: 40px 40px;
  }
}

.category-badge {
  position: absolute;
  top: 12px;
  left: 12px;
  font-family: var(--font-sans);
  font-size: 11px;
  font-weight: 600;
  padding: 3px 10px;
  border-radius: 100px;
  background: rgba(240, 165, 0, 0.9);
  color: #0a0a0f;
  letter-spacing: 0.5px;
  text-transform: uppercase;
  backdrop-filter: blur(8px);
}

/* Body */
.card-body {
  padding: 20px;
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.card-title {
  font-family: var(--font-display);
  font-size: 18px;
  font-weight: 600;
  color: var(--text-heading);
  line-height: 1.4;
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 2;
  overflow: hidden;
  transition: color var(--transition-fast);
}

.card-summary {
  font-family: var(--font-serif);
  font-size: 14px;
  color: var(--text-secondary);
  line-height: 1.7;
  display: -webkit-box;
  -webkit-box-orient: vertical;
  -webkit-line-clamp: 3;
  overflow: hidden;
  flex: 1;
}

/* Meta */
.card-meta {
  display: flex;
  align-items: center;
  gap: 6px;
  flex-wrap: wrap;
}

.meta-item {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  font-family: var(--font-sans);
  font-size: 12px;
  color: var(--text-muted);
}

.meta-sep {
  color: var(--text-muted);
  font-size: 12px;
}

/* Tags */
.card-tags {
  display: flex;
  gap: 6px;
  flex-wrap: wrap;
  margin-top: auto;
  padding-top: 4px;
}

/* Hover accent line */
.card-accent-line {
  height: 2px;
  background: linear-gradient(90deg, var(--accent-amber), var(--accent-purple));
  transform: scaleX(0);
  transform-origin: left;
  transition: transform 0.3s ease;
}

.article-card:hover {
  .card-title { color: var(--accent-amber); }
  .card-cover img { transform: scale(1.05); }
  .card-accent-line { transform: scaleX(1); }
}
</style>
