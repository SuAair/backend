<template>
  <div class="admin-page">
    <div class="admin-sidebar">
      <div class="admin-logo">[ MyBlog Admin ]</div>
      <nav class="admin-nav">
        <button
          v-for="item in navItems"
          :key="item.key"
          class="admin-nav-item"
          :class="{ active: activeNav === item.key }"
          @click="switchNav(item.key)"
        >
          <span v-html="item.icon"></span>
          {{ item.label }}
        </button>
      </nav>
      <div class="admin-footer">
        <router-link to="/" class="back-home">← 返回博客</router-link>
        <button class="logout-btn" @click="logout">退出登录</button>
      </div>
    </div>

    <div class="admin-content">
      <!-- Dashboard -->
      <div v-if="activeNav === 'dashboard'" class="admin-panel">
        <h2 class="panel-title">📊 仪表盘</h2>
        <div class="stats-grid">
          <div class="stat-card glass-card">
            <div class="stat-icon">📝</div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.articles }}</div>
              <div class="stat-label">文章总数</div>
            </div>
          </div>
          <div class="stat-card glass-card">
            <div class="stat-icon">💬</div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.comments }}</div>
              <div class="stat-label">评论总数</div>
            </div>
          </div>
          <div class="stat-card glass-card">
            <div class="stat-icon">👁️</div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.views }}</div>
              <div class="stat-label">总阅读量</div>
            </div>
          </div>
          <div class="stat-card glass-card">
            <div class="stat-icon">❤️</div>
            <div class="stat-info">
              <div class="stat-value">{{ stats.likes }}</div>
              <div class="stat-label">总点赞量</div>
            </div>
          </div>
        </div>
        <p class="welcome-text">欢迎回来，{{ currentUser }}！</p>
      </div>

      <!-- Articles -->
      <div v-if="activeNav === 'articles'" class="admin-panel">
        <div class="panel-header">
          <h2 class="panel-title">📝 文章管理</h2>
          <button class="btn btn-amber" @click="openEditor()">+ 新建文章</button>
        </div>

        <!-- Article list -->
        <div v-if="!editorOpen" class="article-list">
          <table class="admin-table">
            <thead>
              <tr>
                <th>标题</th>
                <th>分类</th>
                <th>状态</th>
                <th>阅读</th>
                <th>点赞</th>
                <th>时间</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="a in articles" :key="a.id">
                <td class="title-cell">{{ a.title }}</td>
                <td><span class="tag">{{ a.categoryName }}</span></td>
                <td>
                  <span class="status-badge" :class="a.published ? 'published' : 'draft'">
                    {{ a.published ? '已发布' : '草稿' }}
                  </span>
                </td>
                <td>{{ a.views }}</td>
                <td>{{ a.likes }}</td>
                <td>{{ formatDate(a.createdAt) }}</td>
                <td>
                  <button class="action-btn edit" @click="openEditor(a)">编辑</button>
                  <button class="action-btn delete" @click="deleteArticle(a.id)">删除</button>
                </td>
              </tr>
            </tbody>
          </table>
        </div>

        <!-- Editor -->
        <div v-else class="article-editor glass-card">
          <div class="editor-header">
            <input v-model="editor.title" placeholder="文章标题..." class="editor-title-input" />
            <div class="editor-actions">
              <button class="btn btn-ghost" @click="editorOpen = false">取消</button>
              <button class="btn btn-amber" @click="saveArticle">保存</button>
            </div>
          </div>
          <div class="editor-body">
            <div class="editor-left">
              <div class="editor-field">
                <label>摘要</label>
                <textarea v-model="editor.summary" placeholder="文章摘要..." rows="2"></textarea>
              </div>
              <div class="editor-field">
                <label>封面图 URL</label>
                <input v-model="editor.coverImage" placeholder="https://..." />
              </div>
              <div class="editor-field">
                <label>分类</label>
                <select v-model="editor.categoryId">
                  <option value="">请选择</option>
                  <option v-for="cat in categories" :key="cat.id" :value="cat.id">{{ cat.name }}</option>
                </select>
              </div>
              <div class="editor-field">
                <label>标签（逗号分隔）</label>
                <input v-model="editor.tags" placeholder="Vue, JavaScript, Spring" />
              </div>
              <div class="editor-field">
                <label class="checkbox-label">
                  <input type="checkbox" v-model="editor.published" />
                  发布文章
                </label>
              </div>
            </div>
            <div class="editor-right">
              <label>正文（Markdown）</label>
              <textarea v-model="editor.content" class="content-editor" placeholder="# 标题&#10;&#10;正文内容..."></textarea>
            </div>
          </div>
        </div>
      </div>

      <!-- Categories -->
      <div v-if="activeNav === 'categories'" class="admin-panel">
        <div class="panel-header">
          <h2 class="panel-title">📂 分类管理</h2>
          <button class="btn btn-amber" @click="addCategory">+ 新建分类</button>
        </div>
        <div class="admin-table-wrap">
          <table class="admin-table">
            <thead><tr><th>ID</th><th>名称</th><th>别名</th><th>排序</th><th>操作</th></tr></thead>
            <tbody>
              <tr v-for="cat in categories" :key="cat.id">
                <td>{{ cat.id }}</td>
                <td><input v-model="cat.name" @blur="updateCategory(cat)" class="inline-input" /></td>
                <td><input v-model="cat.slug" @blur="updateCategory(cat)" class="inline-input" /></td>
                <td><input v-model="cat.sort" type="number" @blur="updateCategory(cat)" class="inline-input short" /></td>
                <td><button class="action-btn delete" @click="deleteCategory(cat.id)">删除</button></td>
              </tr>
            </tbody>
          </table>
        </div>
      </div>

      <!-- Tags -->
      <div v-if="activeNav === 'tags'" class="admin-panel">
        <div class="panel-header">
          <h2 class="panel-title">🏷️ 标签管理</h2>
          <button class="btn btn-amber" @click="addTag">+ 新建标签</button>
        </div>
        <div class="tag-grid">
          <div v-for="tag in tags" :key="tag.id" class="tag-item glass-card">
            <span>{{ tag.name }}</span>
            <button class="tag-del" @click="deleteTag(tag.id)">×</button>
          </div>
        </div>
      </div>

      <!-- Comments -->
      <div v-if="activeNav === 'comments'" class="admin-panel">
        <h2 class="panel-title">💬 评论管理</h2>
        <div class="comment-list">
          <div v-for="c in comments" :key="c.id" class="comment-row glass-card">
            <div class="comment-info">
              <strong>{{ c.nickname }}</strong>
              <span class="comment-article">文章 #{{ c.articleId }}</span>
            </div>
            <p class="comment-text">{{ c.content }}</p>
            <div class="comment-time">{{ formatDate(c.createdAt) }}</div>
            <button class="action-btn delete" @click="deleteComment(c.id)">删除</button>
          </div>
          <p v-if="comments.length === 0" class="empty-hint">暂无评论</p>
        </div>
      </div>

      <!-- Config -->
      <div v-if="activeNav === 'config'" class="admin-panel">
        <h2 class="panel-title">⚙️ 网站配置</h2>
        <div class="config-section">
          <h3 class="config-section-title">基本信息</h3>
          <div class="config-grid">
            <div class="config-item">
              <label>网站标题</label>
              <input v-model="configForm.site_title" placeholder="MyBlog" />
            </div>
            <div class="config-item">
              <label>网站副标题</label>
              <input v-model="configForm.site_subtitle" placeholder="一个关于技术、设计与生活的博客" />
            </div>
            <div class="config-item">
              <label>作者昵称</label>
              <input v-model="configForm.author_name" placeholder="小浩" />
            </div>
            <div class="config-item">
              <label>作者简介</label>
              <input v-model="configForm.author_bio" placeholder="Java开发 / 全栈爱好者" />
            </div>
          </div>
        </div>
        <div class="config-section">
          <h3 class="config-section-title">备案信息</h3>
          <div class="config-grid">
            <div class="config-item">
              <label>ICP备案号</label>
              <input v-model="configForm.icp_number" placeholder="ICP备xxxxxxxx号" />
            </div>
            <div class="config-item">
              <label>公安备案号</label>
              <input v-model="configForm.police_number" placeholder="xxx公网安备xxxx号" />
            </div>
            <div class="config-item">
              <label>网站上线日期</label>
              <input v-model="configForm.start_date" type="date" />
            </div>
          </div>
        </div>
        <div class="config-section">
          <h3 class="config-section-title">外观设置</h3>
          <div class="config-grid">
            <div class="config-item">
              <label>网站图标 (Favicon URL)</label>
              <input v-model="configForm.site_favicon" placeholder="/favicon.svg 或图片URL" />
              <p class="config-hint">支持 .svg, .ico, .png 格式</p>
            </div>
            <div class="config-item">
              <label>网站 Logo (图片URL)</label>
              <input v-model="configForm.site_logo" placeholder="留空则显示文字Logo" />
            </div>
          </div>
        </div>
        <div class="config-section">
          <h3 class="config-section-title">联系方式</h3>
          <div class="config-grid">
            <div class="config-item">
              <label>联系邮箱</label>
              <input v-model="configForm.email" placeholder="admin@myblog.com" />
            </div>
            <div class="config-item">
              <label>GitHub 主页</label>
              <input v-model="configForm.github_url" placeholder="https://github.com" />
            </div>
          </div>
        </div>
        <div class="config-actions">
          <button class="btn btn-amber" @click="saveConfig">保存配置</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { adminGetArticles, adminCreateArticle, adminUpdateArticle, adminDeleteArticle,
         adminGetCategories, adminCreateCategory, adminUpdateCategory, adminDeleteCategory,
         adminGetTags, adminCreateTag, adminDeleteTag,
         adminGetComments, adminDeleteComment, adminGetStats,
         adminGetConfig, adminBatchUpdateConfig } from '@/api'
import dayjs from 'dayjs'

export default {
  name: 'Admin',
  data() {
    return {
      activeNav: 'dashboard',
      editorOpen: false,
      editingId: null,
      articles: [],
      categories: [],
      tags: [],
      comments: [],
      currentUser: localStorage.getItem('blog_user') || '游客',
      editor: { title: '', summary: '', content: '', coverImage: '', categoryId: '', tags: '', published: false },
      stats: { articles: 3, comments: 2, views: 7160, likes: 326 },
      configs: [],
      configForm: {}
    }
  },
  computed: {
    navItems() {
      return [
        { key: 'dashboard', label: '仪表盘', icon: '📊' },
        { key: 'articles', label: '文章', icon: '📝' },
        { key: 'categories', label: '分类', icon: '📂' },
        { key: 'tags', label: '标签', icon: '🏷️' },
        { key: 'comments', label: '评论', icon: '💬' },
        { key: 'config', label: '配置', icon: '⚙️' }
      ]
    }
  },
  mounted() {
    this.loadAll()
    this.loadStats()
  },
  methods: {
    async loadAll() {
      await Promise.all([this.loadArticles(), this.loadCategories(), this.loadTags(), this.loadConfig()])
    },
    switchNav(key) {
      this.activeNav = key
      // 按需加载
      if (key === 'comments' && this.comments.length === 0) {
        this.loadComments()
      }
    },
    async loadArticles() {
      try {
        const res = await adminGetArticles({ page: 1, size: 100 })
        this.articles = res.data || []
      } catch (e) {
        this.articles = []
      }
    },
    async loadCategories() {
      try { this.categories = await (await adminGetCategories()).data } catch (e) {}
    },
    async loadTags() {
      try { this.tags = await (await adminGetTags()).data } catch (e) {}
    },
    async loadComments() {
      try {
        const res = await adminGetComments()
        this.comments = res.data || []
      } catch (e) { this.comments = [] }
    },
    async loadStats() {
      try {
        const res = await adminGetStats()
        if (res.data) this.stats = res.data
      } catch (e) {}
    },
    async loadConfig() {
      try {
        const res = await adminGetConfig()
        this.configs = res.data || []
        // 转成 form
        this.configs.forEach(c => {
          this.$set(this.configForm, c.configKey, c.configValue)
        })
      } catch (e) {}
    },
    async saveConfig() {
      try {
        await adminBatchUpdateConfig(this.configForm)
        this.$message.success('配置已保存')
      } catch (e) {
        this.$message.error('保存失败')
      }
    },
    openEditor(article = null) {
      if (article) {
        this.editingId = article.id
        this.editor = { title: article.title, summary: article.summary, content: article.content, coverImage: article.coverImage, categoryId: article.categoryId, tags: (article.tags || []).map(t => t.name).join(','), published: article.published }
      } else {
        this.editingId = null
        this.editor = { title: '', summary: '', content: '', coverImage: '', categoryId: '', tags: '', published: false }
      }
      this.editorOpen = true
    },
    async saveArticle() {
      const data = { ...this.editor, published: this.editor.published }
      try {
        if (this.editingId) {
          await adminUpdateArticle(this.editingId, data)
        } else {
          await adminCreateArticle(data)
        }
        this.$message.success('保存成功')
        this.editorOpen = false
        this.loadArticles()
      } catch (e) {
        this.$message.error('保存失败')
      }
    },
    async deleteArticle(id) {
      if (!confirm('确认删除？')) return
      await adminDeleteArticle(id)
      this.loadArticles()
    },
    async addCategory() {
      const name = prompt('分类名称：')
      if (!name) return
      const slug = prompt('别名（URL）：') || name
      await adminCreateCategory({ name, slug, sort: 0 })
      this.loadCategories()
    },
    async updateCategory(cat) {
      await adminUpdateCategory(cat.id, cat)
    },
    async deleteCategory(id) {
      if (!confirm('确认删除分类？')) return
      await adminDeleteCategory(id)
      this.loadCategories()
    },
    async addTag() {
      const name = prompt('标签名称：')
      if (!name) return
      await adminCreateTag({ name, slug: name })
      this.loadTags()
    },
    async deleteTag(id) {
      await adminDeleteTag(id)
      this.loadTags()
    },
    async deleteComment(id) {
      await adminDeleteComment(id)
      this.loadComments()
    },
    logout() {
      localStorage.removeItem('blog_token')
      localStorage.removeItem('blog_user')
      this.$router.push('/')
    },
    formatDate(d) { return dayjs(d).format('YYYY-MM-DD') }
  }
}
</script>

<style lang="scss" scoped>
.admin-page {
  display: flex;
  min-height: 100vh;
  background: var(--bg-primary);
}

.admin-sidebar {
  width: 220px;
  flex-shrink: 0;
  background: var(--bg-secondary);
  border-right: 1px solid var(--border-color);
  display: flex;
  flex-direction: column;
  padding: 24px 0;
  position: sticky;
  top: 0;
  height: 100vh;
}

.admin-logo {
  font-family: var(--font-mono);
  font-size: 13px;
  font-weight: 700;
  color: var(--accent-amber);
  padding: 0 20px 24px;
  border-bottom: 1px solid var(--border-color);
  margin-bottom: 16px;
}

.admin-nav {
  flex: 1;
  display: flex;
  flex-direction: column;
  gap: 2px;
  padding: 0 12px;
}

.admin-nav-item {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 10px 12px;
  border-radius: var(--radius-sm);
  border: none;
  background: transparent;
  color: var(--text-secondary);
  font-family: var(--font-sans);
  font-size: 14px;
  cursor: pointer;
  text-align: left;
  transition: all var(--transition-fast);
  width: 100%;

  &:hover { background: rgba(255,255,255,0.04); color: var(--text-primary); }
  &.active { background: var(--accent-amber-dim); color: var(--accent-amber); }
}

.admin-footer {
  padding: 16px 20px;
  border-top: 1px solid var(--border-color);
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.back-home {
  font-family: var(--font-sans);
  font-size: 13px;
  color: var(--text-muted);
  &:hover { color: var(--accent-amber); }
}

.logout-btn {
  font-family: var(--font-sans);
  font-size: 13px;
  color: var(--accent-red);
  background: none;
  border: none;
  cursor: pointer;
  text-align: left;
  padding: 0;
  opacity: 0.7;
  &:hover { opacity: 1; }
}

.admin-content {
  flex: 1;
  padding: 32px;
  overflow-y: auto;
}

.admin-panel {
  max-width: 1100px;
}

.panel-title {
  font-family: var(--font-display);
  font-size: 1.5rem;
  font-weight: 600;
  margin-bottom: 24px;
}

.panel-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(200px, 1fr));
  gap: 16px;
  margin-bottom: 32px;
}

.stat-card {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 20px;
}

.stat-icon { font-size: 28px; }

.stat-value {
  font-family: var(--font-display);
  font-size: 2rem;
  font-weight: 700;
  color: var(--accent-amber);
  line-height: 1;
}

.stat-label {
  font-family: var(--font-sans);
  font-size: 13px;
  color: var(--text-muted);
  margin-top: 4px;
}

.welcome-text {
  font-family: var(--font-sans);
  font-size: 15px;
  color: var(--text-secondary);
}

/* Admin Table */
.admin-table-wrap { overflow-x: auto; }

.admin-table {
  width: 100%;
  border-collapse: collapse;
  font-family: var(--font-sans);
  font-size: 14px;

  th, td {
    padding: 12px 16px;
    border-bottom: 1px solid var(--border-color);
    text-align: left;
  }

  th {
    font-size: 12px;
    text-transform: uppercase;
    letter-spacing: 0.5px;
    color: var(--text-muted);
    background: var(--bg-card);
  }

  tr:hover td { background: rgba(255,255,255,0.02); }
}

.title-cell { max-width: 300px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }

.status-badge {
  padding: 2px 10px;
  border-radius: 100px;
  font-size: 12px;
  font-weight: 500;
  &.published { background: rgba(52,211,153,0.1); color: var(--accent-emerald); }
  &.draft { background: rgba(255,255,255,0.05); color: var(--text-muted); }
}

.action-btn {
  padding: 4px 10px;
  border-radius: 4px;
  border: 1px solid transparent;
  font-size: 12px;
  cursor: pointer;
  font-family: var(--font-sans);
  background: transparent;
  transition: all var(--transition-fast);
  margin-right: 4px;

  &.edit { color: var(--accent-purple); border-color: rgba(167,139,250,0.3); &:hover { background: var(--accent-purple-dim); } }
  &.delete { color: var(--accent-red); border-color: rgba(248,113,113,0.3); &:hover { background: rgba(248,113,113,0.1); } }
}

/* Article Editor */
.article-editor { padding: 24px; }

.editor-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  gap: 16px;
}

.editor-title-input {
  flex: 1;
  background: var(--bg-primary);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-sm);
  padding: 12px 16px;
  font-family: var(--font-display);
  font-size: 20px;
  color: var(--text-heading);
  outline: none;
  &:focus { border-color: rgba(240,165,0,0.4); }
  &::placeholder { color: var(--text-muted); }
}

.editor-actions { display: flex; gap: 8px; }

.editor-body {
  display: grid;
  grid-template-columns: 320px 1fr;
  gap: 24px;
}

.editor-left { display: flex; flex-direction: column; gap: 16px; }

.editor-field {
  display: flex;
  flex-direction: column;
  gap: 6px;

  label {
    font-family: var(--font-sans);
    font-size: 12px;
    font-weight: 600;
    color: var(--text-muted);
    text-transform: uppercase;
    letter-spacing: 0.5px;
  }

  input, textarea, select {
    background: var(--bg-primary);
    border: 1px solid var(--border-color);
    border-radius: var(--radius-sm);
    padding: 10px 14px;
    font-family: var(--font-sans);
    font-size: 14px;
    color: var(--text-primary);
    outline: none;
    &:focus { border-color: rgba(240,165,0,0.4); }
  }

  textarea { resize: vertical; }
}

// 配置面板样式
.config-section {
  margin-bottom: 32px;
}

.config-section-title {
  font-size: 16px;
  font-weight: 600;
  color: var(--text-heading);
  margin-bottom: 16px;
  padding-bottom: 8px;
  border-bottom: 1px solid var(--border-color);
}

.config-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}

.config-item {
  display: flex;
  flex-direction: column;
  gap: 8px;

  label {
    font-size: 13px;
    font-weight: 500;
    color: var(--text-secondary);
  }

  input {
    padding: 10px 14px;
    border: 1px solid var(--border-color);
    border-radius: var(--radius-sm);
    font-size: 14px;
    transition: all var(--transition-fast);

    &:focus {
      outline: none;
      border-color: var(--accent-blue);
      box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
    }
  }
}

.config-hint {
  font-size: 12px;
  color: var(--text-muted);
  margin-top: 4px;
}

.config-actions {
  margin-top: 32px;
  padding-top: 24px;
  border-top: 1px solid var(--border-color);
}

.checkbox-label {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px !important;
  text-transform: none !important;
  color: var(--text-secondary) !important;
  cursor: pointer;
  input { width: auto; padding: 0; }
}

.content-editor {
  width: 100%;
  height: 500px;
  font-family: var(--font-mono) !important;
  font-size: 14px !important;
  resize: vertical;
}

.inline-input {
  background: transparent;
  border: 1px solid transparent;
  border-radius: 4px;
  padding: 4px 8px;
  font-family: var(--font-sans);
  font-size: 14px;
  color: var(--text-primary);
  outline: none;
  width: 100%;
  &:focus { border-color: var(--border-color); background: var(--bg-primary); }
  &.short { width: 60px; }
}

.tag-grid {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.tag-item {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 8px 14px;
  font-family: var(--font-sans);
  font-size: 14px;
  color: var(--text-secondary);
}

.tag-del {
  background: none;
  border: none;
  color: var(--accent-red);
  font-size: 16px;
  cursor: pointer;
  opacity: 0.5;
  &:hover { opacity: 1; }
}

.comment-list { display: flex; flex-direction: column; gap: 12px; }

.comment-row {
  padding: 16px 20px;
  display: grid;
  grid-template-columns: 1fr auto;
  grid-template-rows: auto auto auto;
  gap: 8px 16px;
  align-items: center;
}

.comment-info {
  display: flex;
  align-items: center;
  gap: 12px;
  strong { font-family: var(--font-sans); font-size: 14px; color: var(--text-primary); }
}

.comment-article {
  font-family: var(--font-mono);
  font-size: 12px;
  color: var(--text-muted);
}

.comment-text {
  font-family: var(--font-serif);
  font-size: 14px;
  color: var(--text-secondary);
  grid-column: 1;
}

.comment-time {
  font-family: var(--font-mono);
  font-size: 12px;
  color: var(--text-muted);
}

.comment-row .action-btn { grid-column: 2; grid-row: 1; }
.empty-hint { color: var(--text-muted); font-size: 14px; }

@media (max-width: 900px) {
  .admin-page { flex-direction: column; }
  .admin-sidebar { width: 100%; height: auto; position: static; flex-direction: row; flex-wrap: wrap; padding: 12px; }
  .admin-nav { flex-direction: row; flex-wrap: wrap; padding: 0; }
  .admin-footer { border-top: none; padding: 0; }
  .editor-body { grid-template-columns: 1fr; }
}
</style>
