<template>
  <div class="about-page">
    <div class="container">
      <div class="about-hero fade-in-up">
        <div class="about-avatar">
          <img src="https://api.dicebear.com/7.x/bottts-neutral/svg?seed=blog" alt="avatar" />
        </div>
        <h1 class="about-name">小浩</h1>
        <p class="about-bio">Java 开发工程师 / 全栈爱好者 / 技术博主</p>
        <div class="about-social">
          <a href="https://github.com" target="_blank" class="social-link" title="GitHub">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="currentColor"><path d="M12 0c-6.626 0-12 5.373-12 12 0 5.302 3.438 9.8 8.207 11.387.599.111.793-.261.793-.577v-2.234c-3.338.726-4.033-1.416-4.033-1.416-.546-1.387-1.333-1.756-1.333-1.756-1.089-.745.083-.729.083-.729 1.205.084 1.839 1.237 1.839 1.237 1.07 1.834 2.807 1.304 3.492.997.107-.775.418-1.305.762-1.604-2.665-.305-5.467-1.334-5.467-5.931 0-1.311.469-2.381 1.236-3.221-.124-.303-.535-1.524.117-3.176 0 0 1.008-.322 3.301 1.23.957-.266 1.983-.399 3.003-.404 1.02.005 2.047.138 3.006.404 2.291-1.552 3.297-1.23 3.297-1.23.653 1.653.242 2.874.118 3.176.77.84 1.235 1.911 1.235 3.221 0 4.609-2.807 5.624-5.479 5.921.43.372.823 1.102.823 2.222v3.293c0 .319.192.694.801.576 4.765-1.589 8.199-6.086 8.199-11.386 0-6.627-5.373-12-12-12z"/></svg>
          </a>
          <a href="mailto:example@email.com" class="social-link" title="Email">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M4 4h16c1.1 0 2 .9 2 2v12c0 1.1-.9 2-2 2H4c-1.1 0-2-.9-2-2V6c0-1.1.9-2 2-2z"/><polyline points="22,6 12,13 2,6"/></svg>
          </a>
          <a href="#" class="social-link" title="Twitter">
            <svg width="20" height="20" viewBox="0 0 24 24" fill="currentColor"><path d="M18.244 2.25h3.308l-7.227 8.26 8.502 11.24H16.17l-5.214-6.817L4.99 21.75H1.68l7.73-8.835L1.254 2.25H8.08l4.713 6.231zm-1.161 17.52h1.833L7.084 4.126H5.117z"/></svg>
          </a>
        </div>
      </div>

      <div class="about-content">
        <div class="about-section fade-in-up fade-in-up-1">
          <h2 class="section-title">关于我</h2>
          <div class="markdown-body">
            <p>你好，我是小浩，一名热爱技术的 Java 开发工程师。</p>
            <p>这个博客是我记录学习笔记、分享技术心得的地方。我相信技术的价值在于分享，也相信每一行代码背后都有值得讲述的故事。</p>
            <p>在这里，你会看到关于：</p>
            <ul>
              <li><strong>后端开发</strong> — Java、Spring Boot、数据库优化、微服务架构</li>
              <li><strong>前端技术</strong> — Vue、React、现代前端工程化</li>
              <li><strong>工具与实践</strong> — DevOps、CI/CD、开发效率提升</li>
              <li><strong>技术思考</strong> — 架构设计、代码质量、职业发展</li>
            </ul>
            <p>工作之余，我喜欢阅读、摄影，偶尔也写一些非技术类的随笔。</p>
          </div>
        </div>

        <div class="about-section fade-in-up fade-in-up-2">
          <h2 class="section-title">技术栈</h2>
          <div class="tech-stack">
            <div class="tech-group">
              <h3>后端</h3>
              <div class="tech-tags">
                <span class="tech-tag">Java</span>
                <span class="tech-tag">Spring Boot</span>
                <span class="tech-tag">MyBatis</span>
                <span class="tech-tag">MySQL</span>
                <span class="tech-tag">Redis</span>
                <span class="tech-tag">RabbitMQ</span>
              </div>
            </div>
            <div class="tech-group">
              <h3>前端</h3>
              <div class="tech-tags">
                <span class="tech-tag">Vue.js</span>
                <span class="tech-tag">JavaScript</span>
                <span class="tech-tag">TypeScript</span>
                <span class="tech-tag">HTML/CSS</span>
              </div>
            </div>
            <div class="tech-group">
              <h3>工具</h3>
              <div class="tech-tags">
                <span class="tech-tag">Git</span>
                <span class="tech-tag">Docker</span>
                <span class="tech-tag">Linux</span>
                <span class="tech-tag">IntelliJ IDEA</span>
              </div>
            </div>
          </div>
        </div>

        <div class="about-section fade-in-up fade-in-up-3">
          <h2 class="section-title">联系我</h2>
          <p class="contact-desc">如果你有任何问题、建议，或者想交流技术，欢迎通过以下方式联系我：</p>
          <div class="contact-info">
            <div class="contact-item">
              <span class="contact-label">Email</span>
              <a href="mailto:example@email.com" class="contact-value">qingyu@email.cn</a>
            </div>
            <div class="contact-item">
              <span class="contact-label">GitHub</span>
              <a href="https://github.com/SuAair" target="_blank" class="contact-value">https://github.com/SuAair</a>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'About'
}
</script>

<style lang="scss" scoped>
.about-page {
  padding: calc(var(--header-height) + 60px) 0 100px;
}

.about-hero {
  text-align: center;
  padding: 40px 0 60px;
  border-bottom: 1px solid var(--border-color);
  margin-bottom: 60px;
}

.about-avatar {
  width: 120px;
  height: 120px;
  border-radius: 50%;
  overflow: hidden;
  margin: 0 auto 24px;
  border: 3px solid rgba(240, 165, 0, 0.3);
  padding: 4px;
  background: var(--bg-card);

  img { width: 100%; height: 100%; object-fit: cover; border-radius: 50%; }
}

.about-name {
  font-family: var(--font-display);
  font-size: 2.5rem;
  font-weight: 700;
  margin-bottom: 12px;
}

.about-bio {
  font-family: var(--font-sans);
  font-size: 16px;
  color: var(--text-secondary);
  margin-bottom: 24px;
}

.about-social {
  display: flex;
  justify-content: center;
  gap: 12px;
}

.social-link {
  width: 44px;
  height: 44px;
  border-radius: 50%;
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

.about-content {
  max-width: 720px;
  margin: 0 auto;
}

.about-section {
  margin-bottom: 60px;
}

.section-title {
  font-family: var(--font-display);
  font-size: 1.5rem;
  font-weight: 600;
  margin-bottom: 24px;
  color: var(--text-heading);
}

.markdown-body {
  p { margin-bottom: 1.2em; }
  ul { padding-left: 1.5em; margin-bottom: 1.2em; }
  li { margin-bottom: 0.5em; color: var(--text-secondary); }
  strong { color: var(--text-primary); }
}

.tech-stack {
  display: flex;
  flex-direction: column;
  gap: 24px;
}

.tech-group {
  h3 {
    font-family: var(--font-sans);
    font-size: 14px;
    font-weight: 600;
    color: var(--text-muted);
    text-transform: uppercase;
    letter-spacing: 1px;
    margin-bottom: 12px;
  }
}

.tech-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.tech-tag {
  font-family: var(--font-mono);
  font-size: 13px;
  padding: 6px 14px;
  background: var(--bg-card);
  border: 1px solid var(--border-color);
  border-radius: var(--radius-sm);
  color: var(--text-secondary);
}

.contact-desc {
  font-family: var(--font-serif);
  color: var(--text-secondary);
  margin-bottom: 20px;
}

.contact-info {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.contact-item {
  display: flex;
  align-items: center;
  gap: 16px;
}

.contact-label {
  font-family: var(--font-sans);
  font-size: 13px;
  font-weight: 600;
  color: var(--text-muted);
  width: 60px;
  text-transform: uppercase;
  letter-spacing: 1px;
}

.contact-value {
  font-family: var(--font-mono);
  font-size: 14px;
  color: var(--accent-amber);
  border-bottom: 1px solid rgba(240, 165, 0, 0.3);
  &:hover { border-bottom-color: var(--accent-amber); }
}
</style>
