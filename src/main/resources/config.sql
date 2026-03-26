-- ============================================= 配置表
CREATE TABLE blog_config (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    config_key VARCHAR(100) NOT NULL UNIQUE COMMENT '配置键',
    config_value TEXT COMMENT '配置值',
    description VARCHAR(255) DEFAULT '' COMMENT '配置描述',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='网站配置表';

-- 插入初始配置
INSERT INTO blog_config (config_key, config_value, description) VALUES
('site_title', 'MyBlog', '网站标题'),
('site_subtitle', '一个关于技术、设计与生活的博客', '网站副标题'),
('site_favicon', '/favicon.svg', '网站图标URL'),
('site_logo', '', '网站Logo图片URL'),
('icp_number', 'ICP备xxxxxxxx号', 'ICP备案号'),
('police_number', 'xxx公网安备xxxx号', '公安备案号'),
('start_date', '2024-12-01', '网站上线日期'),
('author_name', '小浩', '作者昵称'),
('author_bio', 'Java开发 / 全栈爱好者', '作者简介'),
('github_url', 'https://github.com', 'GitHub主页'),
('wechat_qr', '', '微信公众号二维码'),
('email', 'admin@myblog.com', '联系邮箱');
