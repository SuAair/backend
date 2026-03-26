<template>
  <div class="article-page">
    <!-- Reading Progress -->
    <div class="reading-progress" :style="{ width: readingProgress + '%' }"></div>

    <!-- Loading -->
    <div v-if="loading" class="article-loading container">
      <div class="skeleton" style="height: 40px; width: 70%; margin-bottom: 16px;"></div>
      <div class="skeleton" style="height: 16px; width: 40%; margin-bottom: 40px;"></div>
      <div class="skeleton" style="height: 300px; margin-bottom: 32px;"></div>
      <div v-for="i in 6" :key="i" class="skeleton" style="height: 16px; margin-bottom: 12px;"></div>
    </div>

    <!-- Content -->
    <div v-else-if="article" class="article-wrap">
      <!-- Hero -->
      <div class="article-hero" :class="{ 'has-cover': article.coverImage }">
        <div class="article-cover-bg" v-if="article.coverImage" :style="{ backgroundImage: `url(${article.coverImage})` }"></div>
        <div class="article-cover-overlay" v-if="article.coverImage"></div>

        <div class="container article-hero-content">
          <!-- Category -->
          <div class="article-category" v-if="article.categoryName">
            {{ article.categoryName }}
          </div>

          <!-- Title -->
          <h1 class="article-title">{{ article.title }}</h1>

          <!-- Meta -->
          <div class="article-meta-bar">
            <div class="meta-left">
              <span class="meta-author">
                <img :src="authorAvatar" alt="avatar" class="meta-avatar" />
                {{ authorName }}
              </span>
              <span class="meta-sep">·</span>
              <span class="meta-date">{{ formatDate(article.createdAt) }}</span>
              <span class="meta-sep">·</span>
              <span class="meta-read-time">{{ readTime }} 分钟阅读</span>
            </div>
            <div class="meta-right">
              <span class="meta-views">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M1 12s4-8 11-8 11 8 11 8-4 8-11 8-11-8-11-8z"/><circle cx="12" cy="12" r="3"/></svg>
                {{ article.views || 0 }}
              </span>
            </div>
          </div>

          <!-- Tags -->
          <div class="article-tags" v-if="article.tags && article.tags.length">
            <span v-for="tag in article.tags" :key="tag.id" class="tag">{{ tag.name }}</span>
          </div>
        </div>
      </div>

      <!-- Body -->
      <div class="article-body">
        <div class="container">
          <div class="article-layout">
            <!-- Main content -->
            <div class="article-content-wrap">
              <!-- TOC (mobile) -->
              <div class="toc-mobile" v-if="toc.length > 0">
                <el-popover placement="bottom-start" width="280" trigger="click">
                  <div class="toc-list">
                    <a
                      v-for="item in toc"
                      :key="item.id"
                      :href="`#${item.id}`"
                      class="toc-item"
                      :class="`toc-h${item.level}`"
                    >{{ item.text }}</a>
                  </div>
                  <button slot="reference" class="toc-toggle-btn">
                    <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><line x1="8" y1="6" x2="21" y2="6"/><line x1="8" y1="12" x2="21" y2="12"/><line x1="8" y1="18" x2="21" y2="18"/><line x1="3" y1="6" x2="3.01" y2="6"/><line x1="3" y1="12" x2="3.01" y2="12"/><line x1="3" y1="18" x2="3.01" y2="18"/></svg>
                    目录
                  </button>
                </el-popover>
              </div>

              <!-- Markdown content -->
              <div
                ref="contentRef"
                class="markdown-body article-content"
                v-html="renderedContent"
              ></div>

              <!-- Like bar -->
              <div class="like-bar">
                <button class="like-btn" :class="{ liked: hasLiked }" @click="handleLike">
                  <svg width="20" height="20" viewBox="0 0 24 24" :fill="hasLiked ? 'currentColor' : 'none'" stroke="currentColor" stroke-width="2">
                    <path d="M20.84 4.61a5.5 5.5 0 0 0-7.78 0L12 5.67l-1.06-1.06a5.5 5.5 0 0 0-7.78 7.78l1.06 1.06L12 21.23l7.78-7.78 1.06-1.06a5.5 5.5 0 0 0 0-7.78z"/>
                  </svg>
                  <span>{{ article.likes || 0 }} 赞</span>
                </button>
                <div class="share-btns">
                  <button class="share-btn" @click="copyLink" title="复制链接">
                    <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M10 13a5 5 0 0 0 7.54.54l3-3a5 5 0 0 0-7.07-7.07l-1.72 1.71"/><path d="M14 11a5 5 0 0 0-7.54-.54l-3 3a5 5 0 0 0 7.07 7.07l1.71-1.71"/></svg>
                  </button>
                </div>
              </div>
            </div>

            <!-- TOC Sidebar (desktop) -->
            <aside class="toc-sidebar" v-if="toc.length > 0">
              <div class="toc-sticky">
                <div class="toc-title">目录</div>
                <a
                  v-for="item in toc"
                  :key="item.id"
                  :href="`#${item.id}`"
                  class="toc-item"
                  :class="[`toc-h${item.level}`, { active: activeHeading === item.id }]"
                  @click.prevent="scrollToHeading(item.id)"
                >{{ item.text }}</a>
              </div>
            </aside>
          </div>

          <!-- Comments -->
          <div class="comments-section">
            <h3 class="comments-title">
              <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z"/></svg>
              评论 <span class="comment-count">{{ comments.length }}</span>
            </h3>

            <!-- Comment form -->
            <div class="comment-form glass-card">
              <textarea
                v-model="commentContent"
                placeholder="写下你的想法... (支持 Markdown)"
                rows="3"
                class="comment-textarea"
              ></textarea>
              <div class="comment-form-footer">
                <input v-model="commentNickname" placeholder="昵称" class="comment-input" />
                <input v-model="commentEmail" placeholder="邮箱（不公开）" class="comment-input" type="email" />
                <button class="btn btn-amber" @click="submitComment" :disabled="submitting">
                  {{ submitting ? '发布中...' : '发表评论' }}
                </button>
              </div>
            </div>

            <!-- Comment list -->
            <div class="comment-list">
              <CommentItem
                v-for="comment in comments"
                :key="comment.id"
                :comment="comment"
                :articleId="article.id"
              />
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import MarkdownIt from 'markdown-it'
import hljs from 'highlight.js'
import dayjs from 'dayjs'
import { getArticle, likeArticle, getComments, postComment } from '@/api'
import CommentItem from '@/components/CommentItem.vue'

const md = new MarkdownIt({
  html: false,
  linkify: true,
  typographer: true,
  highlight(str, lang) {
    if (lang && hljs.getLanguage(lang)) {
      try {
        const highlighted = hljs.highlight(str, { language: lang, ignoreIllegals: true }).value
        return `<pre class="hljs-code-block"><div class="code-lang-label">${lang}</div><code class="hljs language-${lang}">${highlighted}</code></pre>`
      } catch (e) {}
    }
    return `<pre class="hljs-code-block"><code class="hljs">${md.utils.escapeHtml(str)}</code></pre>`
  }
})

export default {
  name: 'Article',
  components: { CommentItem },
  data() {
    return {
      article: null,
      loading: true,
      readingProgress: 0,
      hasLiked: false,
      comments: [],
      commentContent: '',
      commentNickname: '',
      commentEmail: '',
      submitting: false,
      toc: [],
      activeHeading: '',
      authorName: '小浩',
      authorAvatar: 'https://api.dicebear.com/7.x/bottts-neutral/svg?seed=blog'
    }
  },
  computed: {
    renderedContent() {
      return md.render(this.article?.content || '')
    },
    readTime() {
      const content = this.article?.content || ''
      return Math.max(1, Math.ceil(content.length / 400))
    }
  },
  watch: {
    $route(to) {
      this.fetchArticle(to.params.id)
    }
  },
  mounted() {
    this.fetchArticle(this.$route.params.id)
    this.fetchComments(this.$route.params.id)
    window.addEventListener('scroll', this.onScroll)
  },
  beforeDestroy() {
    window.removeEventListener('scroll', this.onScroll)
  },
  methods: {
    async fetchArticle(id) {
      this.loading = true
      try {
        const res = await getArticle(id)
        this.article = res.data || res
        this.buildToc()
        // 懒加载图片
        this.$nextTick(() => {
          const imgs = this.$refs.contentRef?.querySelectorAll('img')
          imgs?.forEach(img => {
            img.loading = 'lazy'
            img.addEventListener('click', () => window.open(img.src, '_blank'))
          })
        })
      } catch (e) {
        console.error('获取文章失败', e)
        this.article = this.getDemoArticle()
        this.buildToc()
      } finally {
        this.loading = false
      }
    },
    async fetchComments(id) {
      try {
        const res = await getComments(id)
        this.comments = this.buildCommentTree(res.data || [])
      } catch (e) {
        this.comments = []
      }
    },
    buildCommentTree(flat) {
      const map = {}
      const roots = []
      flat.forEach(c => { map[c.id] = { ...c, children: [] } })
      flat.forEach(c => {
        if (c.parentId) {
          map[c.parentId]?.children.push(map[c.id])
        } else {
          roots.push(map[c.id])
        }
      })
      return roots
    },
    buildToc() {
      if (!this.$refs.contentRef) return
      const headings = this.$refs.contentRef.querySelectorAll('h1, h2, h3')
      this.toc = Array.from(headings).map((h, i) => {
        h.id = `heading-${i}`
        return { id: h.id, text: h.textContent, level: parseInt(h.tagName[1]) }
      })
    },
    scrollToHeading(id) {
      const el = document.getElementById(id)
      el?.scrollIntoView({ behavior: 'smooth', block: 'start' })
    },
    onScroll() {
      const scrollTop = window.scrollY
      const docHeight = document.documentElement.scrollHeight - window.innerHeight
      this.readingProgress = docHeight > 0 ? Math.min(100, (scrollTop / docHeight) * 100) : 0

      // Active TOC
      const headings = this.$refs.contentRef?.querySelectorAll('h1, h2, h3')
      headings?.forEach(h => {
        const rect = h.getBoundingClientRect()
        if (rect.top <= 120) {
          this.activeHeading = h.id
        }
      })
    },
    async handleLike() {
      if (this.hasLiked) return
      this.hasLiked = true
      if (this.article) this.article.likes = (this.article.likes || 0) + 1
      try {
        await likeArticle(this.$route.params.id)
      } catch (e) {}
    },
    async submitComment() {
      if (!this.commentContent.trim()) return
      this.submitting = true
      try {
        await postComment({
          articleId: this.article.id,
          content: this.commentContent,
          nickname: this.commentNickname || '匿名用户',
          email: this.commentEmail
        })
        this.commentContent = ''
        this.fetchComments(this.article.id)
        this.$message.success('评论成功')
      } catch (e) {
        this.$message.error('评论失败')
      } finally {
        this.submitting = false
      }
    },
    copyLink() {
      navigator.clipboard.writeText(window.location.href)
      this.$message.success('链接已复制')
    },
    formatDate(date) {
      return dayjs(date).format('YYYY-MM-DD')
    },
    getDemoArticle() {
      return {
        id: 1,
        title: 'Vue3 响应式原理深度剖析：从 Proxy 到依赖追踪',
        summary: '深入理解 Vue3 的响应式系统',
        content: `# 深入理解 Vue3 响应式原理\n\nVue3 带来了全新的响应式系统，基于 ES6 Proxy 实现。本文将从源码层面剖析其工作原理。\n\n## 什么是 Proxy？\n\nProxy 是 ES6 新增的元编程特性，可以拦截并重定义对象的基本操作。\n\n\`\`\`javascript\nconst target = { name: 'Vue' }\nconst proxy = new Proxy(target, {\n  get(target, key) {\n    console.log(\`Getting \${key}\`)\n    return Reflect.get(target, key)\n  },\n  set(target, key, value) {\n    console.log(\`Setting \${key} to \${value}\`)\n    return Reflect.set(target, key, value)\n  }\n})\n\`\`\`\n\n## reactive 与 ref\n\nVue3 提供了两个主要的响应式 API：\`reactive\` 和 \`ref\`。\n\n### reactive\n\n用于将普通对象转换为响应式对象：\n\n\`\`\`javascript\nimport { reactive } from 'vue'\nconst state = reactive({\n  count: 0,\n  name: 'Vue3'\n})\n\`\`\`\n\n### ref\n\n用于处理基本类型，通过 getter/setter 包装：\n\n\`\`\`javascript\nimport { ref } from 'vue'\nconst count = ref(0)\nconsole.log(count.value) // 0\n\`\`\`\n\n## 依赖收集\n\n当组件渲染时，Vue 会追踪所访问的属性，这通过 Proxy 的 get 拦截实现。\n\n## 订阅与通知\n\n当属性变化时，通过 Proxy 的 set 拦截触发更新通知，驱动视图重新渲染。\n\n> 响应式是现代前端框架的核心，理解其原理能帮助你写出更高效的代码。\n\n## 总结\n\nVue3 的响应式系统利用了 Proxy 的强大能力，相比 Vue2 的 Object.defineProperty，它能够检测到更多操作类型，性能更优。`,
        coverImage: 'https://images.unsplash.com/photo-1555066931-4365d14bab8c?w=1200&q=80',
        views: 3420,
        likes: 156,
        commentCount: 2,
        categoryName: '前端',
        tags: [{ id: 1, name: 'Vue3' }, { id: 2, name: 'JavaScript' }, { id: 3, name: '原理' }],
        createdAt: '2024-12-15T10:00:00'
      }
    }
  }
}
</script>

<style lang="scss" scoped>
/* Hero */
.article-hero {
  position: relative;
  padding: 120px 0 60px;
  background: var(--bg-secondary);
  overflow: hidden;

  &.has-cover {
    min-height: 480px;
    display: flex;
    align-items: flex-end;
  }
}

.article-cover-bg {
  position: absolute;
  inset: 0;
  background-size: cover;
  background-position: center;
  filter: blur(2px) brightness(0.3);
  transform: scale(1.05);
}

.article-cover-overlay {
  position: absolute;
  inset: 0;
  background: linear-gradient(to bottom, rgba(10,10,15,0.3) 0%, rgba(10,10,15,0.9) 100%);
}

.article-hero-content {
  position: relative;
  z-index: 1;
  max-width: var(--article-max);
}

.article-category {
  display: inline-block;
  font-family: var(--font-sans);
  font-size: 12px;
  font-weight: 600;
  text-transform: uppercase;
  letter-spacing: 1px;
  padding: 4px 14px;
  background: var(--accent-amber);
  color: #0a0a0f;
  border-radius: 100px;
  margin-bottom: 20px;
}

.article-title {
  font-family: var(--font-display);
  font-size: clamp(1.8rem, 4vw, 3rem);
  font-weight: 700;
  color: var(--text-heading);
  line-height: 1.25;
  margin-bottom: 24px;
  letter-spacing: -0.5px;
}

.article-meta-bar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 16px;
  margin-bottom: 20px;
  flex-wrap: wrap;
}

.meta-left {
  display: flex;
  align-items: center;
  gap: 10px;
  font-family: var(--font-sans);
  font-size: 14px;
  color: var(--text-secondary);
}

.meta-author {
  display: flex;
  align-items: center;
  gap: 8px;
  color: var(--text-primary);
  font-weight: 500;
}

.meta-avatar {
  width: 24px;
  height: 24px;
  border-radius: 50%;
  border: 1px solid rgba(240, 165, 0, 0.3);
}

.meta-sep { color: var(--text-muted); }

.meta-read-time {
  color: var(--text-muted);
  font-size: 13px;
}

.meta-views {
  display: flex;
  align-items: center;
  gap: 4px;
  font-family: var(--font-sans);
  font-size: 13px;
  color: var(--text-muted);
}

.article-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

/* Article body */
.article-body {
  padding: 60px 0 100px;
}

.article-layout {
  display: flex;
  gap: 48px;
  align-items: flex-start;
}

.article-content-wrap {
  flex: 1;
  min-width: 0;
  max-width: var(--article-max);
}

.article-content {
  animation: fadeInUp 0.5s ease both;
}

/* Like bar */
.like-bar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 28px 0;
  border-top: 1px solid var(--border-color);
  border-bottom: 1px solid var(--border-color);
  margin-top: 48px;
}

.like-btn {
  display: flex;
  align-items: center;
  gap: 8px;
  font-family: var(--font-sans);
  font-size: 16px;
  font-weight: 500;
  padding: 10px 24px;
  border-radius: var(--radius-md);
  border: 1px solid var(--border-color);
  background: transparent;
  color: var(--text-secondary);
  cursor: pointer;
  transition: all var(--transition-base);

  &:hover {
    border-color: rgba(248, 113, 113, 0.4);
    color: #f87171;
    background: rgba(248, 113, 113, 0.06);
  }

  &.liked {
    border-color: rgba(248, 113, 113, 0.4);
    color: #f87171;
    background: rgba(248, 113, 113, 0.08);
  }
}

.share-btns {
  display: flex;
  gap: 8px;
}

.share-btn {
  width: 40px;
  height: 40px;
  border-radius: var(--radius-sm);
  border: 1px solid var(--border-color);
  background: transparent;
  color: var(--text-secondary);
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all var(--transition-fast);
  &:hover { color: var(--accent-amber); border-color: rgba(240, 165, 0, 0.3); background: var(--accent-amber-dim); }
}

/* TOC sidebar */
.toc-sidebar {
  width: 220px;
  flex-shrink: 0;
}

.toc-sticky {
  position: sticky;
  top: calc(var(--header-height) + 24px);
  padding: 16px;
  background: var(--bg-card);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-md);
  max-height: calc(100vh - 120px);
  overflow-y: auto;
}

.toc-title {
  font-family: var(--font-sans);
  font-size: 12px;
  font-weight: 600;
  text-transform: uppercase;
  letter-spacing: 1px;
  color: var(--text-muted);
  margin-bottom: 12px;
}

.toc-item {
  display: block;
  font-family: var(--font-sans);
  font-size: 13px;
  color: var(--text-secondary);
  padding: 4px 0 4px 8px;
  border-left: 2px solid transparent;
  transition: all var(--transition-fast);
  margin-bottom: 2px;
  line-height: 1.5;

  &:hover { color: var(--accent-amber); border-left-color: rgba(240, 165, 0, 0.4); }
  &.active { color: var(--accent-amber); border-left-color: var(--accent-amber); }
  &.toc-h2 { padding-left: 16px; }
  &.toc-h3 { padding-left: 24px; font-size: 12px; }
}

/* TOC mobile */
.toc-mobile { display: none; }

.toc-toggle-btn {
  display: flex;
  align-items: center;
  gap: 6px;
  font-family: var(--font-sans);
  font-size: 13px;
  color: var(--text-secondary);
  background: var(--bg-card);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-sm);
  padding: 8px 14px;
  cursor: pointer;
  margin-bottom: 24px;
}

/* Comments */
.comments-section {
  max-width: var(--article-max);
  padding-top: 60px;
}

.comments-title {
  font-family: var(--font-display);
  font-size: 22px;
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 28px;

  svg { color: var(--accent-amber); }
  .comment-count {
    font-size: 16px;
    font-weight: 400;
    color: var(--text-muted);
  }
}

.comment-form {
  padding: 20px;
  margin-bottom: 32px;
}

.comment-textarea {
  width: 100%;
  background: var(--bg-primary);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-md);
  padding: 12px 16px;
  font-family: var(--font-mono);
  font-size: 14px;
  color: var(--text-primary);
  resize: vertical;
  min-height: 100px;
  outline: none;
  transition: border-color var(--transition-fast);
  &:focus { border-color: rgba(240, 165, 0, 0.4); }
  &::placeholder { color: var(--text-muted); }
}

.comment-form-footer {
  display: flex;
  gap: 10px;
  margin-top: 12px;
  flex-wrap: wrap;
}

.comment-input {
  background: var(--bg-primary);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-sm);
  padding: 8px 14px;
  font-family: var(--font-sans);
  font-size: 14px;
  color: var(--text-primary);
  outline: none;
  transition: border-color var(--transition-fast);
  flex: 1;
  min-width: 120px;
  &:focus { border-color: rgba(240, 165, 0, 0.4); }
  &::placeholder { color: var(--text-muted); }
}

.comment-list {
  display: flex;
  flex-direction: column;
  gap: 0;
}

/* Article loading */
.article-loading {
  padding: 120px 0 60px;
  max-width: var(--article-max);
}

@media (max-width: 900px) {
  .toc-sidebar { display: none; }
  .toc-mobile { display: block; }
  .article-hero { padding: 100px 0 40px; }
  .like-bar { flex-direction: column; gap: 12px; align-items: stretch; }
  .like-btn { justify-content: center; }
}
</style>
