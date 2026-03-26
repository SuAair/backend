<template>
  <header class="site-header" :class="{ scrolled: isScrolled }">
    <div class="header-inner container">
      <!-- Logo -->
      <router-link to="/" class="logo">
        <span class="logo-bracket">[</span>
        <span class="logo-text">{{ siteTitle }}</span>
        <span class="logo-bracket">]</span>
      </router-link>

      <!-- Nav -->
      <nav class="main-nav">
        <router-link to="/" class="nav-link" exact-active-class="active">首页</router-link>
        
        <!-- 分类下拉 -->
        <div class="nav-dropdown">
          <span class="nav-link" :class="{ active: isCategoryActive }">
            分类
            <svg class="dropdown-arrow" width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M6 9l6 6 6-6"/>
            </svg>
          </span>
          <div class="dropdown-menu">
            <router-link 
              v-for="cat in categories" 
              :key="cat.id" 
              :to="`/archive?category=${cat.id}`"
              class="dropdown-item"
            >
              <span class="item-icon">📁</span>
              {{ cat.name }}
              <span class="item-count">{{ cat.articleCount || 0 }}</span>
            </router-link>
          </div>
        </div>

        <!-- 标签下拉 -->
        <div class="nav-dropdown">
          <span class="nav-link">
            标签
            <svg class="dropdown-arrow" width="12" height="12" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M6 9l6 6 6-6"/>
            </svg>
          </span>
          <div class="dropdown-menu dropdown-menu--wide">
            <router-link 
              v-for="tag in tags" 
              :key="tag.id" 
              :to="`/archive?tag=${tag.id}`"
              class="dropdown-tag"
            >
              {{ tag.name }}
            </router-link>
          </div>
        </div>

        <router-link to="/archive" class="nav-link" active-class="active">归档</router-link>
        <router-link to="/links" class="nav-link" active-class="active">友链</router-link>
        <router-link to="/about" class="nav-link" active-class="active">关于</router-link>
      </nav>

      <!-- Right: Search + Admin -->
      <div class="header-right">
        <button class="search-btn" @click="openSearch" title="搜索 (Ctrl+K)">
          <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <circle cx="11" cy="11" r="8"/><path d="m21 21-4.35-4.35"/>
          </svg>
        </button>
        <router-link to="/admin" class="btn btn-ghost btn-sm">
          <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"/>
            <circle cx="12" cy="7" r="4"/>
          </svg>
          管理
        </router-link>
      </div>

      <!-- Mobile menu -->
      <button class="mobile-menu-btn" @click="mobileOpen = !mobileOpen">
        <span></span><span></span><span></span>
      </button>
    </div>

    <!-- Mobile nav -->
    <div class="mobile-nav" v-show="mobileOpen" @click="mobileOpen = false">
      <router-link to="/" class="mobile-nav-link">首页</router-link>
      <div class="mobile-nav-group">
        <div class="mobile-nav-title">分类</div>
        <router-link v-for="cat in categories" :key="cat.id" :to="`/archive?category=${cat.id}`" class="mobile-nav-sublink">
          {{ cat.name }}
        </router-link>
      </div>
      <router-link to="/archive" class="mobile-nav-link">归档</router-link>
      <router-link to="/links" class="mobile-nav-link">友链</router-link>
      <router-link to="/about" class="mobile-nav-link">关于</router-link>
    </div>

    <!-- Search Modal -->
    <transition name="modal">
      <div class="search-overlay" v-if="searchVisible" @click.self="closeSearch">
        <div class="search-modal">
          <div class="search-input-wrap">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <circle cx="11" cy="11" r="8"/><path d="m21 21-4.35-4.35"/>
            </svg>
            <input
              ref="searchInput"
              v-model="searchKeyword"
              placeholder="搜索文章..."
              @input="debounceSearch"
              @keyup.escape="closeSearch"
            />
            <kbd>ESC</kbd>
          </div>
          <div class="search-results" v-if="searchResults.length">
            <div
              v-for="item in searchResults"
              :key="item.id"
              class="search-result-item"
              @click="goArticle(item.id)"
            >
              <span class="result-title" v-html="highlight(item.title)"></span>
              <span class="result-summary" v-html="highlight(item.summary)"></span>
            </div>
          </div>
          <div class="search-empty" v-else-if="searchKeyword && !searching">
            未找到相关文章
          </div>
        </div>
      </div>
    </transition>
  </header>
</template>

<script>
import { searchArticles, getCategories, getTags, getConfig } from '@/api'

export default {
  name: 'SiteHeader',
  data() {
    return {
      isScrolled: false,
      mobileOpen: false,
      searchVisible: false,
      searchKeyword: '',
      searchResults: [],
      searching: false,
      categories: [],
      tags: [],
      config: {},
      searchTimer: null
    }
  },
  computed: {
    isCategoryActive() {
      return this.$route.path === '/archive' && this.$route.query.category
    },
    siteTitle() {
      return this.config.site_title || 'MyBlog'
    }
  },
  mounted() {
    window.addEventListener('scroll', this.onScroll)
    document.addEventListener('keydown', this.onKeydown)
    this.loadCategories()
    this.loadTags()
    this.loadConfig()
  },
  beforeDestroy() {
    window.removeEventListener('scroll', this.onScroll)
    document.removeEventListener('keydown', this.onKeydown)
  },
  methods: {
    async loadCategories() {
      try {
        const res = await getCategories()
        this.categories = res.data || []
      } catch (e) {
        this.categories = []
      }
    },
    async loadTags() {
      try {
        const res = await getTags()
        this.tags = res.data || []
      } catch (e) {
        this.tags = []
      }
    },
    async loadConfig() {
      try {
        const res = await getConfig()
        this.config = res.data || {}
      } catch (e) {}
    },
    onScroll() {
      this.isScrolled = window.scrollY > 20
    },
    onKeydown(e) {
      if ((e.ctrlKey || e.metaKey) && e.key === 'k') {
        e.preventDefault()
        this.openSearch()
      }
    },
    openSearch() {
      this.searchVisible = true
      this.$nextTick(() => {
        this.$refs.searchInput?.focus()
      })
    },
    closeSearch() {
      this.searchVisible = false
      this.searchKeyword = ''
      this.searchResults = []
    },
    debounceSearch() {
      clearTimeout(this.searchTimer)
      this.searchTimer = setTimeout(() => {
        this.doSearch()
      }, 300)
    },
    async doSearch() {
      if (!this.searchKeyword.trim()) {
        this.searchResults = []
        return
      }
      this.searching = true
      try {
        const res = await searchArticles(this.searchKeyword)
        this.searchResults = res.data || []
      } catch (e) {
        this.searchResults = []
      } finally {
        this.searching = false
      }
    },
    goArticle(id) {
      this.closeSearch()
      this.$router.push(`/article/${id}`)
    },
    highlight(text) {
      if (!this.searchKeyword || !text) return text
      const re = new RegExp(`(${this.searchKeyword})`, 'gi')
      return text.replace(re, '<mark>$1</mark>')
    }
  }
}
</script>

<style lang="scss" scoped>
.site-header {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  height: var(--header-height);
  z-index: 1000;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(12px);
  border-bottom: 1px solid var(--border-color);
  box-shadow: 0 1px 12px rgba(0,0,0,0.06);
  transition: all var(--transition-base);

  &.scrolled {
    box-shadow: 0 2px 20px rgba(0,0,0,0.08);
  }
}

.header-inner {
  height: 100%;
  display: flex;
  align-items: center;
  gap: 32px;
}

.logo {
  font-family: var(--font-mono);
  font-size: 18px;
  font-weight: 600;
  color: var(--text-heading);
  letter-spacing: -0.5px;
  white-space: nowrap;

  .logo-bracket { color: var(--accent-blue); }
  .logo-text { margin: 0 2px; }

  &:hover .logo-text { color: var(--accent-blue); }
}

.main-nav {
  display: flex;
  align-items: center;
  gap: 4px;
  flex: 1;
}

.nav-link {
  font-family: var(--font-sans);
  font-size: 14px;
  font-weight: 500;
  color: var(--text-secondary);
  padding: 8px 16px;
  border-radius: var(--radius-sm);
  transition: all var(--transition-fast);
  cursor: pointer;
  display: inline-flex;
  align-items: center;
  gap: 4px;

  &:hover, &.active {
    color: var(--text-primary);
    background: var(--bg-hover);
  }

  &.active {
    color: var(--accent-blue);
  }

  .dropdown-arrow {
    opacity: 0.5;
    transition: transform var(--transition-fast);
  }
}

/* 下拉菜单 */
.nav-dropdown {
  position: relative;

  &:hover {
    .nav-link {
      color: var(--text-primary);
      background: var(--bg-hover);

      .dropdown-arrow {
        opacity: 1;
        transform: rotate(180deg);
      }
    }

    .dropdown-menu {
      opacity: 1;
      visibility: visible;
      transform: translateY(0);
    }
  }
}

.dropdown-menu {
  position: absolute;
  top: 100%;
  left: 0;
  min-width: 180px;
  background: #fff;
  border: 1px solid var(--border-color);
  border-radius: var(--radius-md);
  box-shadow: 0 8px 32px rgba(0,0,0,0.12);
  padding: 8px;
  opacity: 0;
  visibility: hidden;
  transform: translateY(-8px);
  transition: all var(--transition-fast);
  z-index: 100;

  &--wide {
    display: flex;
    flex-wrap: wrap;
    gap: 6px;
    min-width: 280px;
    max-width: 360px;
    padding: 12px;
  }
}

.dropdown-item {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 10px 14px;
  font-size: 14px;
  color: var(--text-secondary);
  border-radius: var(--radius-sm);
  transition: all var(--transition-fast);

  .item-icon {
    font-size: 16px;
    opacity: 0.7;
  }

  .item-count {
    margin-left: auto;
    font-size: 12px;
    color: var(--text-muted);
    background: var(--bg-secondary);
    padding: 2px 8px;
    border-radius: 10px;
  }

  &:hover {
    color: var(--accent-blue);
    background: var(--accent-blue-dim);

    .item-count {
      background: var(--accent-blue);
      color: #fff;
    }
  }
}

.dropdown-tag {
  display: inline-block;
  padding: 6px 12px;
  font-size: 13px;
  color: var(--text-secondary);
  background: var(--bg-secondary);
  border-radius: 100px;
  transition: all var(--transition-fast);

  &:hover {
    color: var(--accent-blue);
    background: var(--accent-blue-dim);
  }
}

.header-right {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-left: auto;
}

.search-btn {
  width: 36px;
  height: 36px;
  border-radius: var(--radius-sm);
  background: transparent;
  border: 1px solid var(--border-color);
  color: var(--text-secondary);
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all var(--transition-fast);

  &:hover {
    color: var(--accent-blue);
    border-color: rgba(59, 130, 246, 0.3);
    background: var(--accent-blue-dim);
  }
}

.btn-sm {
  padding: 6px 14px;
  font-size: 13px;
}

/* Mobile */
.mobile-menu-btn {
  display: none;
  flex-direction: column;
  gap: 5px;
  background: none;
  border: none;
  cursor: pointer;
  padding: 6px;
  margin-left: auto;

  span {
    display: block;
    width: 22px;
    height: 2px;
    background: var(--text-secondary);
    border-radius: 1px;
    transition: var(--transition-fast);
  }
}

.mobile-nav {
  background: var(--bg-secondary);
  border-bottom: 1px solid var(--border-color);
  padding: 12px 16px;
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.mobile-nav-link {
  font-family: var(--font-sans);
  font-size: 15px;
  color: var(--text-secondary);
  padding: 10px 12px;
  border-radius: var(--radius-sm);
  &:hover { background: var(--bg-hover); color: var(--text-primary); }
}

.mobile-nav-group {
  padding: 8px 0;
}

.mobile-nav-title {
  font-size: 12px;
  color: var(--text-muted);
  padding: 4px 12px;
  text-transform: uppercase;
  letter-spacing: 0.5px;
}

.mobile-nav-sublink {
  display: block;
  font-size: 14px;
  color: var(--text-secondary);
  padding: 8px 24px;
  &:hover { color: var(--accent-blue); }
}

/* Search Modal */
.search-overlay {
  position: fixed;
  inset: 0;
  background: rgba(0, 0, 0, 0.6);
  backdrop-filter: blur(8px);
  z-index: 2000;
  display: flex;
  align-items: flex-start;
  justify-content: center;
  padding-top: 120px;
}

.search-modal {
  width: 100%;
  max-width: 600px;
  background: #fff;
  border: 1px solid var(--border-color);
  border-radius: var(--radius-lg);
  overflow: hidden;
  box-shadow: 0 20px 60px rgba(0,0,0,0.3);
}

.search-input-wrap {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 16px 20px;
  border-bottom: 1px solid var(--border-color);
  color: var(--text-secondary);

  input {
    flex: 1;
    background: none;
    border: none;
    outline: none;
    font-family: var(--font-sans);
    font-size: 16px;
    color: var(--text-primary);
    &::placeholder { color: var(--text-muted); }
  }

  kbd {
    font-family: var(--font-mono);
    font-size: 11px;
    background: var(--bg-secondary);
    border: 1px solid var(--border-color);
    border-radius: 4px;
    padding: 2px 6px;
    color: var(--text-muted);
  }
}

.search-results {
  max-height: 400px;
  overflow-y: auto;
}

.search-result-item {
  padding: 14px 20px;
  cursor: pointer;
  border-bottom: 1px solid var(--border-color);
  transition: background var(--transition-fast);
  &:hover { background: var(--bg-hover); }

  .result-title {
    display: block;
    font-family: var(--font-sans);
    font-size: 15px;
    font-weight: 500;
    color: var(--text-heading);
    margin-bottom: 4px;
    ::v-deep mark {
      background: rgba(59, 130, 246, 0.3);
      color: var(--accent-blue);
      border-radius: 2px;
    }
  }
  .result-summary {
    display: block;
    font-size: 13px;
    color: var(--text-secondary);
    white-space: nowrap;
    overflow: hidden;
    text-overflow: ellipsis;
    ::v-deep mark {
      background: rgba(59, 130, 246, 0.2);
      color: var(--accent-blue);
    }
  }
}

.search-empty {
  padding: 32px;
  text-align: center;
  color: var(--text-muted);
  font-size: 14px;
}

/* Modal transition */
.modal-enter-active, .modal-leave-active { transition: all 0.25s ease; }
.modal-enter-from, .modal-leave-to { opacity: 0; }
.modal-enter-from .search-modal, .modal-leave-to .search-modal { transform: translateY(-20px) scale(0.97); }

/* Responsive */
@media (max-width: 768px) {
  .main-nav, .header-right { display: none; }
  .mobile-menu-btn { display: flex; }
}
</style>
