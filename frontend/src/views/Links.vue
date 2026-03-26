<template>
  <div class="links-page">
    <div class="container">
      <div class="page-header fade-in-up">
        <h1 class="page-title">
          <span class="title-prefix">~/</span> 友情链接
        </h1>
        <p class="page-desc">这里汇集了一些优秀的技术博客和网站，欢迎访问交流。</p>
      </div>

      <!-- Add link CTA -->
      <div class="add-link-cta glass-card fade-in-up fade-in-up-1">
        <div class="cta-content">
          <h3>想要交换友链？</h3>
          <p>如果你有自己的技术博客，欢迎通过邮件联系我交换友链。</p>
        </div>
        <a href="mailto:example@email.com?subject=友链申请" class="btn btn-amber">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M4 4h16c1.1 0 2 .9 2 2v12c0 1.1-.9 2-2 2H4c-1.1 0-2-.9-2-2V6c0-1.1.9-2 2-2z"/><polyline points="22,6 12,13 2,6"/></svg>
          申请友链
        </a>
      </div>

      <!-- Links grid -->
      <div class="links-grid">
        <a
          v-for="(link, idx) in links"
          :key="link.id"
          :href="link.url"
          target="_blank"
          class="link-card glass-card fade-in-up"
          :class="`fade-in-up-${Math.min(idx + 2, 5)}`"
        >
          <div class="link-avatar">
            <img :src="link.avatar" :alt="link.name" />
          </div>
          <div class="link-info">
            <h3 class="link-name">{{ link.name }}</h3>
            <p class="link-desc">{{ link.description }}</p>
          </div>
          <div class="link-arrow">
            <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M7 17L17 7"/><path d="M7 7h10v10"/></svg>
          </div>
        </a>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Links',
  data() {
    return {
      links: [
        { id: 1, name: '阮一峰的网络日志', url: 'https://ruanyifeng.com', avatar: 'https://api.dicebear.com/7.x/initials/svg?seed=ruanyifeng', description: '科技爱好者周刊，关注技术趋势' },
        { id: 2, name: '张鑫旭的博客', url: 'https://www.zhangxinxu.com', avatar: 'https://api.dicebear.com/7.x/initials/svg?seed=zhangxinxu', description: '前端开发技术分享' },
        { id: 3, name: '掘金社区', url: 'https://juejin.cn', avatar: 'https://api.dicebear.com/7.x/initials/svg?seed=juejin', description: '技术社区，分享与成长' },
        { id: 4, name: 'GitHub', url: 'https://github.com', avatar: 'https://api.dicebear.com/7.x/initials/svg?seed=github', description: '全球最大的代码托管平台' },
        { id: 5, name: 'Stack Overflow', url: 'https://stackoverflow.com', avatar: 'https://api.dicebear.com/7.x/initials/svg?seed=so', description: '程序员问答社区' },
        { id: 6, name: 'MDN Web Docs', url: 'https://developer.mozilla.org', avatar: 'https://api.dicebear.com/7.x/initials/svg?seed=mdn', description: 'Web 开发者文档' }
      ]
    }
  }
}
</script>

<style lang="scss" scoped>
.links-page {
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

.add-link-cta {
  display: flex;
  justify-content: space-between;
  align-items: center;
  gap: 24px;
  padding: 24px;
  margin-bottom: 40px;
  flex-wrap: wrap;

  .cta-content {
    h3 {
      font-family: var(--font-display);
      font-size: 18px;
      font-weight: 600;
      margin-bottom: 6px;
    }
    p {
      font-family: var(--font-sans);
      font-size: 14px;
      color: var(--text-secondary);
    }
  }
}

.links-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}

.link-card {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 20px;
  transition: all var(--transition-base);
  cursor: pointer;

  &:hover {
    border-color: rgba(240, 165, 0, 0.3);
    .link-arrow { color: var(--accent-amber); transform: translate(2px, -2px); }
    .link-name { color: var(--accent-amber); }
  }
}

.link-avatar {
  width: 48px;
  height: 48px;
  border-radius: 50%;
  overflow: hidden;
  flex-shrink: 0;
  border: 1px solid var(--border-color);

  img { width: 100%; height: 100%; object-fit: cover; }
}

.link-info {
  flex: 1;
  min-width: 0;
}

.link-name {
  font-family: var(--font-sans);
  font-size: 15px;
  font-weight: 600;
  color: var(--text-heading);
  margin-bottom: 4px;
  transition: color var(--transition-fast);
}

.link-desc {
  font-family: var(--font-sans);
  font-size: 13px;
  color: var(--text-muted);
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.link-arrow {
  color: var(--text-muted);
  transition: all var(--transition-fast);
}

@media (max-width: 600px) {
  .add-link-cta { flex-direction: column; align-items: stretch; }
  .links-grid { grid-template-columns: 1fr; }
}
</style>
