-- =============================================
-- My Blog 数据库初始化脚本
-- MySQL 8.0+
-- =============================================

CREATE DATABASE IF NOT EXISTS my_blog DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE my_blog;

-- ============================================= 用户表
CREATE TABLE blog_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '密码(Bcrypt)',
    nickname VARCHAR(100) DEFAULT '' COMMENT '昵称',
    avatar VARCHAR(500) DEFAULT '/avatar/default.png' COMMENT '头像URL',
    email VARCHAR(100) DEFAULT '' COMMENT '邮箱',
    role VARCHAR(20) DEFAULT 'USER' COMMENT '角色: USER/ADMIN',
    bio TEXT COMMENT '个人简介',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 插入管理员账号 admin / 123456(Bcrypt hash)
INSERT INTO blog_user (username, password, nickname, avatar, email, role, bio) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', '小浩', '/avatar/default.png', 'admin@myblog.com', 'ADMIN', 'Java开发 / 全栈爱好者');

-- ============================================= 分类表
CREATE TABLE blog_category (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL COMMENT '分类名',
    slug VARCHAR(50) NOT NULL COMMENT 'URL别名',
    sort INT DEFAULT 0 COMMENT '排序'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='分类表';

INSERT INTO blog_category (name, slug, sort) VALUES
('前端', 'frontend', 1),
('后端', 'backend', 2),
('工具', 'tools', 3),
('随笔', 'essay', 4);

-- ============================================= 标签表
CREATE TABLE blog_tag (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL COMMENT '标签名',
    slug VARCHAR(50) NOT NULL COMMENT 'URL别名'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='标签表';

INSERT INTO blog_tag (name, slug) VALUES
('Vue', 'vue'),
('JavaScript', 'javascript'),
('Spring Boot', 'spring-boot'),
('MySQL', 'mysql'),
('Docker', 'docker'),
('Git', 'git'),
('TypeScript', 'typescript'),
('Redis', 'redis'),
('Linux', 'linux'),
('Python', 'python');

-- ============================================= 文章表
CREATE TABLE blog_article (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL COMMENT '标题',
    summary TEXT COMMENT '摘要',
    content LONGTEXT COMMENT '正文(Markdown)',
    cover_image VARCHAR(500) DEFAULT '' COMMENT '封面图',
    views INT DEFAULT 0 COMMENT '阅读量',
    likes INT DEFAULT 0 COMMENT '点赞数',
    published TINYINT(1) DEFAULT 0 COMMENT '是否发布',
    category_id BIGINT COMMENT '分类ID',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_published (published),
    INDEX idx_category (category_id),
    INDEX idx_created (created_at),
    FOREIGN KEY (category_id) REFERENCES blog_category(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文章表';

-- 插入示例文章
INSERT INTO blog_article (title, summary, content, cover_image, views, likes, published, category_id, created_at) VALUES
('Vue3 响应式原理深度剖析：从 Proxy 到依赖追踪', '深入理解 Vue3 的响应式系统，探讨 Proxy 的工作原理、依赖收集机制、以及 computed 和 watch 的实现细节。', '# 深入理解 Vue3 响应式原理\n\nVue3 带来了全新的响应式系统，基于 ES6 Proxy 实现。本文将从源码层面剖析其工作原理。\n\n## 什么是 Proxy？\n\nProxy 是 ES6 新增的元编程特性，可以拦截并重定义对象的基本操作。\n\n```javascript\nconst target = { name: ''Vue'''' }\nconst proxy = new Proxy(target, {\n  get(target, key) {\n    console.log(`Getting ${key}`)\n    return Reflect.get(target, key)\n  },\n  set(target, key, value) {\n    console.log(`Setting ${key} to ${value}`)\n    return Reflect.set(target, key, value)\n  }\n})\n```\n\n## reactive 与 ref\n\nVue3 提供了两个主要的响应式 API：\`reactive\` 和 \`ref\`。\n\n### reactive\n\n用于将普通对象转换为响应式对象：\n\n```javascript\nimport { reactive } from 'vue'\nconst state = reactive({\n  count: 0,\n  name: ''''Vue3''''\n})\n```\n\n### ref\n\n用于处理基本类型，通过 getter/setter 包装：\n\n```javascript\nimport { ref } from 'vue'\nconst count = ref(0)\nconsole.log(count.value) // 0\n```\n\n## 依赖收集\n\n当组件渲染时，Vue 会追踪所访问的属性，这通过 Proxy 的 get 拦截实现。\n\n## 订阅与通知\n\n当属性变化时，通过 Proxy 的 set 拦截触发更新通知，驱动视图重新渲染。\n\n> 响应式是现代前端框架的核心，理解其原理能帮助你写出更高效的代码。\n\n## 总结\n\nVue3 的响应式系统利用了 Proxy 的强大能力，相比 Vue2 的 Object.defineProperty，它能够检测到更多操作类型，性能更优。', 'https://images.unsplash.com/photo-1555066931-4365d14bab8c?w=1200&q=80', 3420, 156, 1, 1, '2024-12-15 10:00:00'),

('Spring Boot 3 + GraalVM：AOT 编译实战与性能对比', '探索 Spring Boot 3 的原生镜像（AOT）支持，结合 GraalVM 实现极速启动。', '# Spring Boot 3 + GraalVM 原生镜像实战\n\n## 为什么需要 AOT？\n\n传统 JVM 启动慢、内存占用大一直是 Java 在 Serverless 场景的痛点。GraalVM Native Image 通过 AOT（Ahead-of-Time）编译解决这一问题。\n\n## 实战步骤\n\n### 1. 环境准备\n\n```bash\n# 安装 GraalVM\nbrew install graalvm/tap/graalvm-ce-java17\n\n# 设置环境\nexport GRAALVM_HOME=/path/to/graalvm\n```\n\n### 2. 项目配置\n\n在 pom.xml 中添加：\n\n```xml\n<plugin>\n    <groupId>org.graalvm.buildtools</groupId>\n    <artifactId>native-maven-plugin</artifactId>\n</plugin>\n```\n\n### 3. 构建原生镜像\n\n```bash\n./mvnw -Pnative native:compile\n```\n\n## 性能对比\n\n| 指标 | JVM | Native Image |\n|------|-----|-------------|\n| 启动时间 | 2.3s | 0.08s |\n| 内存占用 | 256MB | 64MB |\n\n## 结论\n\n在云原生场景下，Native Image 可将启动速度提升 30 倍以上，是 Java 未来的重要方向。', 'https://images.unsplash.com/photo-1518770660439-4636190af475?w=1200&q=80', 2180, 98, 1, 2, '2024-12-10 14:00:00'),

('用 GitHub Actions 打造全自动化 CI/CD 流水线', '手把手教你用 GitHub Actions 搭建从代码提交到生产部署的完整流水线。', '# GitHub Actions CI/CD 实战\n\n## 什么是 GitHub Actions\n\nGitHub Actions 是 GitHub 官方提供的 CI/CD 工具，免费额度充足，配置简单。\n\n## 快速开始\n\n在项目中创建 `.github/workflows/ci.yml`：\n\n```yaml\nname: CI/CD Pipeline\n\non:\n  push:\n    branches: [ main ]\n  pull_request:\n    branches: [ main ]\n\njobs:\n  build:\n    runs-on: ubuntu-latest\n    steps:\n      - uses: actions/checkout@v4\n      - name: Set up JDK 17\n        uses: actions/setup-java@v4\n        with:\n          java-version: '17'\n          distribution: 'temurin'\n      \n      - name: Build\n        run: ./mvnw clean package\n      \n      - name: Test\n        run: ./mvnw test\n      \n      - name: Docker Build\n        run: |\n          docker build -t myapp:${{ github.sha }} .\n          docker push myapp:${{ github.sha }}\n```\n\n## 多环境部署\n\n可以配置 staging 和 production 环境的不同触发条件，实现完整的 CI/CD 流程。\n\n## 总结\n\nGitHub Actions 让 CI/CD 不再是运维的专属，开发者也可以轻松实现自动化部署。', 'https://images.unsplash.com/photo-1618401471353-b98afee0b2eb?w=1200&q=80', 1560, 72, 1, 3, '2024-12-05 09:00:00');

-- ============================================= 文章-标签关联表
CREATE TABLE blog_article_tag (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    article_id BIGINT NOT NULL,
    tag_id BIGINT NOT NULL,
    UNIQUE KEY uk_article_tag (article_id, tag_id),
    FOREIGN KEY (article_id) REFERENCES blog_article(id) ON DELETE CASCADE,
    FOREIGN KEY (tag_id) REFERENCES blog_tag(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='文章标签关联表';

INSERT INTO blog_article_tag (article_id, tag_id) VALUES
(1, 1), (1, 2), (1, 7),
(2, 3), (2, 4),
(3, 5), (3, 6);

-- ============================================= 评论表（自关联树形）
CREATE TABLE blog_comment (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    article_id BIGINT NOT NULL COMMENT '文章ID',
    parent_id BIGINT DEFAULT NULL COMMENT '父评论ID(回复)',
    user_id BIGINT DEFAULT NULL COMMENT '用户ID(登录用户)',
    nickname VARCHAR(100) DEFAULT '' COMMENT '昵称',
    avatar VARCHAR(500) DEFAULT '' COMMENT '头像',
    email VARCHAR(100) DEFAULT '' COMMENT '邮箱(不公开)',
    content TEXT NOT NULL COMMENT '评论内容',
    `checked` TINYINT(1) DEFAULT 1 COMMENT '是否审核通过',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (article_id) REFERENCES blog_article(id) ON DELETE CASCADE,
    FOREIGN KEY (parent_id) REFERENCES blog_comment(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='评论表';

INSERT INTO blog_comment (article_id, nickname, content, `checked`, created_at) VALUES
(1, '张三', '非常详细的一篇文章，终于搞懂了 Proxy 的原理！', 1, '2024-12-16 10:00:00'),
(1, '李四', '写得真好，期待更多 Vue3 相关的内容。', 1, '2024-12-16 14:30:00');

-- ============================================= 友链表
CREATE TABLE blog_friend_link (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL COMMENT '网站名称',
    url VARCHAR(500) NOT NULL COMMENT '网站URL',
    avatar VARCHAR(500) DEFAULT '' COMMENT '网站Logo/头像',
    description VARCHAR(255) DEFAULT '' COMMENT '网站描述',
    sort INT DEFAULT 0 COMMENT '排序',
    `checked` TINYINT(1) DEFAULT 1 COMMENT '是否显示'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='友链表';

INSERT INTO blog_friend_link (name, url, avatar, description, sort) VALUES
('阮一峰的网络日志', 'https://ruanyifeng.com', '', '科技爱好者周刊', 1),
('张鑫旭的博客', 'https://www.zhangxinxu.com', '', '前端开发技术分享', 2),
('掘金', 'https://juejin.cn', '', '技术社区', 3);

-- ============================================= 访问日志表
CREATE TABLE blog_visit_log (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    ip VARCHAR(50) DEFAULT '' COMMENT 'IP地址',
    user_agent VARCHAR(500) DEFAULT '' COMMENT 'UserAgent',
    path VARCHAR(255) DEFAULT '' COMMENT '访问路径',
    visited_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_visited_at (visited_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='访问日志表';
