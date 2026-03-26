<template>
  <aside class="sidebar">
    <!-- 博主信息 -->
    <div class="widget glass-card">
      <div class="widget-author">
        <div class="author-avatar">
          <img src="https://api.dicebear.com/7.x/bottts-neutral/svg?seed=blog" alt="avatar" />
        </div>
        <div class="author-info">
          <div class="author-name">{{ authorName }}</div>
          <div class="author-bio">{{ authorBio }}</div>
        </div>
      </div>
      <div class="author-links">
        <a href="https://github.com" target="_blank" class="author-link" title="GitHub">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="currentColor"><path d="M12 0c-6.626 0-12 5.373-12 12 0 5.302 3.438 9.8 8.207 11.387.599.111.793-.261.793-.577v-2.234c-3.338.726-4.033-1.416-4.033-1.416-.546-1.387-1.333-1.756-1.333-1.756-1.089-.745.083-.729.083-.729 1.205.084 1.839 1.237 1.839 1.237 1.07 1.834 2.807 1.304 3.492.997.107-.775.418-1.305.762-1.604-2.665-.305-5.467-1.334-5.467-5.931 0-1.311.469-2.381 1.236-3.221-.124-.303-.535-1.524.117-3.176 0 0 1.008-.322 3.301 1.23.957-.266 1.983-.399 3.003-.404 1.02.005 2.047.138 3.006.404 2.291-1.552 3.297-1.23 3.297-1.23.653 1.653.242 2.874.118 3.176.77.84 1.235 1.911 1.235 3.221 0 4.609-2.807 5.624-5.479 5.921.43.372.823 1.102.823 2.222v3.293c0 .319.192.694.801.576 4.765-1.589 8.199-6.086 8.199-11.386 0-6.627-5.373-12-12-12z"/></svg>
        </a>
        <a href="mailto:example@email.com" class="author-link" title="Email">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M4 4h16c1.1 0 2 .9 2 2v12c0 1.1-.9 2-2 2H4c-1.1 0-2-.9-2-2V6c0-1.1.9-2 2-2z"/><polyline points="22,6 12,13 2,6"/></svg>
        </a>
        <a href="#" class="author-link" title="RSS">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M4 11a9 9 0 0 1 9 9"/><path d="M4 4a16 16 0 0 1 16 16"/><circle cx="5" cy="19" r="1"/></svg>
        </a>
      </div>
    </div>

    <!-- 分类 -->
    <div class="widget glass-card" v-if="categories.length">
      <div class="widget-title">
        <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 19a2 2 0 0 1-2 2H4a2 2 0 0 1-2-2V5a2 2 0 0 1 2-2h5l2 3h9a2 2 0 0 1 2 2z"/></svg>
        分类
      </div>
      <div class="category-list">
        <router-link
          v-for="cat in categories"
          :key="cat.id"
          :to="`/?category=${cat.id}`"
          class="category-item"
        >
          <span class="cat-name">{{ cat.name }}</span>
          <span class="cat-count">{{ cat.articleCount || 0 }}</span>
        </router-link>
      </div>
    </div>

    <!-- 标签 -->
    <div class="widget glass-card" v-if="tags.length">
      <div class="widget-title">
        <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M20.59 13.41l-7.17 7.17a2 2 0 0 1-2.83 0L2 12V2h10l8.59 8.59a2 2 0 0 1 0 2.82z"/><line x1="7" y1="7" x2="7.01" y2="7"/></svg>
        标签云
      </div>
      <div class="tag-cloud">
        <span v-for="tag in tags" :key="tag.id" class="tag tag-cloud-item">
          {{ tag.name }}
        </span>
      </div>
    </div>

    <!-- 热门文章 -->
    <div class="widget glass-card" v-if="hotArticles.length">
      <div class="widget-title">
        <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 2l3.09 6.26L22 9.27l-5 4.87 1.18 6.88L12 17.77l-6.18 3.25L7 14.14 2 9.27l6.91-1.01L12 2z"/></svg>
        热门文章
      </div>
      <div class="hot-list">
        <router-link
          v-for="(article, idx) in hotArticles"
          :key="article.id"
          :to="`/article/${article.id}`"
          class="hot-item"
        >
          <span class="hot-rank" :class="`rank-${idx + 1}`">{{ idx + 1 }}</span>
          <span class="hot-title">{{ article.title }}</span>
        </router-link>
      </div>
    </div>

    <!-- 友链 -->
    <div class="widget glass-card" v-if="links.length">
      <div class="widget-title">
        <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><line x1="2" y1="12" x2="22" y2="12"/><path d="M12 2a15.3 15.3 0 0 1 4 10 15.3 15.3 0 0 1-4 10 15.3 15.3 0 0 1-4-10 15.3 15.3 0 0 1 4-10z"/></svg>
        友情链接
      </div>
      <div class="friend-list">
        <a
          v-for="link in links"
          :key="link.id"
          :href="link.url"
          target="_blank"
          class="friend-item"
        >
          <img v-if="link.avatar" :src="link.avatar" :alt="link.name" class="friend-avatar" />
          <div class="friend-info">
            <span class="friend-name">{{ link.name }}</span>
            <span class="friend-desc">{{ link.description }}</span>
          </div>
        </a>
      </div>
    </div>
  </aside>
</template>

<script>
export default {
  name: 'Sidebar',
  props: {
    data: { type: Object, default: () => ({}) }
  },
  data() {
    return {
      authorName: '小浩',
      authorBio: 'Java 开发 / 热爱技术 / 偶尔写诗',
      categories: [],
      tags: [],
      hotArticles: [],
      links: []
    }
  },
  watch: {
    data: {
      handler(val) {
        if (val) {
          this.categories = val.categories || []
          this.tags = val.tags || []
          this.hotArticles = val.hotArticles || []
          this.links = val.links || []
        }
      },
      immediate: true
    }
  }
}
</script>

<style lang="scss" scoped>
.sidebar {
  width: 280px;
  flex-shrink: 0;
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.widget {
  padding: 20px;
}

.widget-title {
  display: flex;
  align-items: center;
  gap: 8px;
  font-family: var(--font-sans);
  font-size: 13px;
  font-weight: 600;
  color: var(--text-secondary);
  text-transform: uppercase;
  letter-spacing: 1px;
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 1px solid var(--border-color);

  svg { color: var(--accent-amber); }
}

/* Author widget */
.widget-author {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 14px;
  text-align: center;
}

.author-avatar {
  width: 72px;
  height: 72px;
  border-radius: 50%;
  border: 2px solid rgba(240, 165, 0, 0.3);
  overflow: hidden;
  padding: 2px;
  background: var(--bg-primary);

  img { width: 100%; height: 100%; object-fit: cover; }
}

.author-name {
  font-family: var(--font-display);
  font-size: 16px;
  font-weight: 600;
  color: var(--text-heading);
}

.author-bio {
  font-family: var(--font-sans);
  font-size: 13px;
  color: var(--text-secondary);
  line-height: 1.5;
}

.author-links {
  display: flex;
  justify-content: center;
  gap: 12px;
  margin-top: 4px;
}

.author-link {
  width: 32px;
  height: 32px;
  border-radius: var(--radius-sm);
  border: 1px solid var(--border-color);
  display: flex;
  align-items: center;
  justify-content: center;
  color: var(--text-secondary);
  transition: all var(--transition-fast);
  &:hover {
    color: var(--accent-amber);
    border-color: rgba(240, 165, 0, 0.3);
    background: var(--accent-amber-dim);
  }
}

/* Category list */
.category-list {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.category-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 8px 10px;
  border-radius: var(--radius-sm);
  font-family: var(--font-sans);
  font-size: 13px;
  color: var(--text-secondary);
  transition: all var(--transition-fast);
  cursor: pointer;

  &:hover {
    background: var(--accent-amber-dim);
    color: var(--accent-amber);
    .cat-count { background: rgba(240, 165, 0, 0.2); color: var(--accent-amber); }
  }

  .cat-name { flex: 1; }
  .cat-count {
    font-size: 11px;
    background: var(--bg-primary);
    padding: 2px 7px;
    border-radius: 100px;
    color: var(--text-muted);
    transition: all var(--transition-fast);
  }
}

/* Tag cloud */
.tag-cloud {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.tag-cloud-item {
  cursor: pointer;
  font-size: 12px;
}

/* Hot list */
.hot-list {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.hot-item {
  display: flex;
  align-items: flex-start;
  gap: 10px;
  padding: 6px 0;
  border-bottom: 1px solid rgba(255,255,255,0.03);
  &:last-child { border-bottom: none; }

  .hot-rank {
    width: 18px;
    height: 18px;
    border-radius: 4px;
    font-family: var(--font-mono);
    font-size: 11px;
    font-weight: 700;
    display: flex;
    align-items: center;
    justify-content: center;
    flex-shrink: 0;
    margin-top: 1px;
  }

  .rank-1 { background: rgba(240, 165, 0, 0.2); color: var(--accent-amber); }
  .rank-2 { background: rgba(167, 139, 250, 0.2); color: var(--accent-purple); }
  .rank-3 { background: rgba(52, 211, 153, 0.2); color: var(--accent-emerald); }
  .rank-4, .rank-5 { background: rgba(255,255,255,0.05); color: var(--text-muted); }

  .hot-title {
    font-family: var(--font-sans);
    font-size: 13px;
    color: var(--text-secondary);
    line-height: 1.5;
    display: -webkit-box;
    -webkit-box-orient: vertical;
    -webkit-line-clamp: 2;
    overflow: hidden;
    transition: color var(--transition-fast);
  }

  &:hover .hot-title { color: var(--accent-amber); }
}

/* Friend list */
.friend-list {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.friend-item {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 8px;
  border-radius: var(--radius-sm);
  transition: background var(--transition-fast);

  &:hover { background: rgba(255,255,255,0.04); }

  .friend-avatar {
    width: 32px;
    height: 32px;
    border-radius: 50%;
    object-fit: cover;
    border: 1px solid var(--border-color);
    flex-shrink: 0;
  }

  .friend-info {
    display: flex;
    flex-direction: column;
    gap: 1px;
    min-width: 0;
  }

  .friend-name {
    font-family: var(--font-sans);
    font-size: 13px;
    font-weight: 500;
    color: var(--text-primary);
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
  }

  .friend-desc {
    font-size: 11px;
    color: var(--text-muted);
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
  }
}

@media (max-width: 900px) {
  .sidebar {
    width: 100%;
    display: grid;
    grid-template-columns: repeat(auto-fill, minmax(240px, 1fr));
  }
}
</style>
