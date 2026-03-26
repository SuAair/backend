-- 一键重置数据库（先删后建）
DROP DATABASE IF EXISTS my_blog;
CREATE DATABASE my_blog DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE my_blog;

-- 用户表
CREATE TABLE blog_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    nickname VARCHAR(100) DEFAULT '',
    avatar VARCHAR(500) DEFAULT '/avatar/default.png',
    email VARCHAR(100) DEFAULT '',
    role VARCHAR(20) DEFAULT 'USER',
    bio TEXT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO blog_user (username, password, nickname, avatar, email, role, bio) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVKIUi', '小浩', '/avatar/default.png', 'admin@myblog.com', 'ADMIN', 'Java开发');

-- 分类表
CREATE TABLE blog_category (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    slug VARCHAR(50) NOT NULL,
    sort INT DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO blog_category (name, slug, sort) VALUES
('前端', 'frontend', 1),
('后端', 'backend', 2),
('工具', 'tools', 3),
('随笔', 'essay', 4);

-- 标签表
CREATE TABLE blog_tag (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    slug VARCHAR(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO blog_tag (name, slug) VALUES
('Vue', 'vue'),
('JavaScript', 'javascript'),
('Spring Boot', 'spring-boot'),
('MySQL', 'mysql'),
('Docker', 'docker'),
('Git', 'git'),
('TypeScript', 'typescript'),
('Redis', 'redis');

-- 文章表
CREATE TABLE blog_article (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    summary TEXT,
    content LONGTEXT,
    cover_image VARCHAR(500) DEFAULT '',
    views INT DEFAULT 0,
    likes INT DEFAULT 0,
    published TINYINT(1) DEFAULT 0,
    category_id BIGINT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_published (published),
    INDEX idx_category (category_id),
    FOREIGN KEY (category_id) REFERENCES blog_category(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 文章-标签关联表
CREATE TABLE blog_article_tag (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    article_id BIGINT NOT NULL,
    tag_id BIGINT NOT NULL,
    UNIQUE KEY uk_article_tag (article_id, tag_id),
    FOREIGN KEY (article_id) REFERENCES blog_article(id) ON DELETE CASCADE,
    FOREIGN KEY (tag_id) REFERENCES blog_tag(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 评论表
CREATE TABLE blog_comment (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    article_id BIGINT NOT NULL,
    parent_id BIGINT DEFAULT NULL,
    user_id BIGINT DEFAULT NULL,
    nickname VARCHAR(100) DEFAULT '',
    avatar VARCHAR(500) DEFAULT '',
    email VARCHAR(100) DEFAULT '',
    content TEXT NOT NULL,
    `checked` TINYINT(1) DEFAULT 1,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (article_id) REFERENCES blog_article(id) ON DELETE CASCADE,
    FOREIGN KEY (parent_id) REFERENCES blog_comment(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 友链表
CREATE TABLE blog_friend_link (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    url VARCHAR(500) NOT NULL,
    avatar VARCHAR(500) DEFAULT '',
    description VARCHAR(255) DEFAULT '',
    sort INT DEFAULT 0,
    `checked` TINYINT(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT INTO blog_friend_link (name, url, description, sort) VALUES
('阮一峰的网络日志', 'https://ruanyifeng.com', '科技爱好者周刊', 1),
('掘金', 'https://juejin.cn', '技术社区', 2);
