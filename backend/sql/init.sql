-- ================================================
-- 学习推荐书籍平台 — 数据库初始化脚本
-- ================================================

CREATE DATABASE IF NOT EXISTS learning_recommend
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE learning_recommend;

-- ----------------------------
-- 用户表
-- ----------------------------
DROP TABLE IF EXISTS `t_user`;
CREATE TABLE `t_user` (
    `id`         BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    `username`   VARCHAR(50)  NOT NULL COMMENT '用户名',
    `password`   VARCHAR(255) NOT NULL COMMENT '加密密码',
    `email`      VARCHAR(100)          DEFAULT NULL COMMENT '邮箱',
    `avatar`     VARCHAR(255)          DEFAULT NULL COMMENT '头像 URL',
    `created_at` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `is_deleted` TINYINT      NOT NULL DEFAULT 0 COMMENT '逻辑删除 0/1',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- ----------------------------
-- 书籍表
-- ----------------------------
DROP TABLE IF EXISTS `t_book`;
CREATE TABLE `t_book` (
    `id`              BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
    `title`           VARCHAR(200)  NOT NULL COMMENT '书名',
    `author`          VARCHAR(100)           DEFAULT NULL COMMENT '作者',
    `isbn`            VARCHAR(20)            DEFAULT NULL COMMENT 'ISBN',
    `cover_url`       VARCHAR(500)           DEFAULT NULL COMMENT '封面图 URL',
    `description`     TEXT                   DEFAULT NULL COMMENT '简介',
    `category`        VARCHAR(50)            DEFAULT NULL COMMENT '分类',
    `difficulty`      TINYINT                DEFAULT 1 COMMENT '难度 1入门 2进阶 3高级',
    `rating`          DECIMAL(2,1)           DEFAULT 0.0 COMMENT '评分 0.0-5.0',
    `recommend_score` INT                    DEFAULT 0 COMMENT '推荐权重分',
    `tags`            VARCHAR(500)           DEFAULT NULL COMMENT '标签(JSON数组)',
    `created_at`      DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `is_deleted`      TINYINT       NOT NULL DEFAULT 0 COMMENT '逻辑删除',
    PRIMARY KEY (`id`),
    INDEX `idx_book_category` (`category`),
    INDEX `idx_book_rating` (`rating` DESC),
    INDEX `idx_book_recommend` (`recommend_score` DESC)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='书籍表';

-- ----------------------------
-- 网站资源表
-- ----------------------------
DROP TABLE IF EXISTS `t_website`;
CREATE TABLE `t_website` (
    `id`              BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
    `name`            VARCHAR(200)  NOT NULL COMMENT '网站名称',
    `url`             VARCHAR(500)  NOT NULL COMMENT '链接',
    `description`     TEXT                   DEFAULT NULL COMMENT '简介',
    `category`        VARCHAR(50)            DEFAULT NULL COMMENT '分类',
    `difficulty`      TINYINT                DEFAULT 1 COMMENT '难度',
    `rating`          DECIMAL(2,1)           DEFAULT 0.0 COMMENT '评分',
    `recommend_score` INT                    DEFAULT 0 COMMENT '推荐权重分',
    `tags`            VARCHAR(500)           DEFAULT NULL COMMENT '标签(JSON数组)',
    `created_at`      DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `is_deleted`      TINYINT       NOT NULL DEFAULT 0 COMMENT '逻辑删除',
    PRIMARY KEY (`id`),
    INDEX `idx_website_category` (`category`),
    INDEX `idx_website_recommend` (`recommend_score` DESC)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='网站资源表';

-- ----------------------------
-- 技术博客表
-- ----------------------------
DROP TABLE IF EXISTS `t_blog`;
CREATE TABLE `t_blog` (
    `id`              BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
    `title`           VARCHAR(200)  NOT NULL COMMENT '博客标题',
    `url`             VARCHAR(500)  NOT NULL COMMENT '链接',
    `author`          VARCHAR(100)           DEFAULT NULL COMMENT '作者',
    `platform`        VARCHAR(50)            DEFAULT NULL COMMENT '平台',
    `description`     TEXT                   DEFAULT NULL COMMENT '简介',
    `category`        VARCHAR(50)            DEFAULT NULL COMMENT '分类',
    `difficulty`      TINYINT                DEFAULT 1 COMMENT '难度',
    `rating`          DECIMAL(2,1)           DEFAULT 0.0 COMMENT '评分',
    `recommend_score` INT                    DEFAULT 0 COMMENT '推荐权重分',
    `tags`            VARCHAR(500)           DEFAULT NULL COMMENT '标签(JSON数组)',
    `created_at`      DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `is_deleted`      TINYINT       NOT NULL DEFAULT 0 COMMENT '逻辑删除',
    PRIMARY KEY (`id`),
    INDEX `idx_blog_category` (`category`),
    INDEX `idx_blog_recommend` (`recommend_score` DESC)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='技术博客表';

-- ----------------------------
-- 学习路线表
-- ----------------------------
DROP TABLE IF EXISTS `t_learning_path`;
CREATE TABLE `t_learning_path` (
    `id`          BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
    `name`        VARCHAR(200)  NOT NULL COMMENT '路线名称',
    `description` TEXT                   DEFAULT NULL COMMENT '路线描述',
    `category`    VARCHAR(50)            DEFAULT NULL COMMENT '所属方向',
    `steps`       JSON                   DEFAULT NULL COMMENT '学习步骤(JSON数组)',
    `created_at`  DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `is_deleted`  TINYINT       NOT NULL DEFAULT 0 COMMENT '逻辑删除',
    PRIMARY KEY (`id`),
    INDEX `idx_path_category` (`category`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='学习路线表';

-- ----------------------------
-- 用户收藏表
-- ----------------------------
DROP TABLE IF EXISTS `t_user_favorite`;
CREATE TABLE `t_user_favorite` (
    `id`            BIGINT      NOT NULL AUTO_INCREMENT COMMENT '主键',
    `user_id`       BIGINT      NOT NULL COMMENT '用户 ID',
    `resource_id`   BIGINT      NOT NULL COMMENT '资源 ID',
    `resource_type` VARCHAR(20) NOT NULL COMMENT '资源类型 BOOK/WEBSITE/BLOG',
    `created_at`    DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '收藏时间',
    PRIMARY KEY (`id`),
    INDEX `idx_favorite_user` (`user_id`, `resource_type`),
    UNIQUE KEY `uk_user_resource` (`user_id`, `resource_id`, `resource_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户收藏表';


-- ================================================
-- 初始种子数据
-- ================================================

-- 书籍
INSERT INTO `t_book` (`title`, `author`, `isbn`, `cover_url`, `description`, `category`, `difficulty`, `rating`, `recommend_score`, `tags`) VALUES
('Java 核心技术 卷I', 'Cay S. Horstmann', '978-0135166307', 'https://img1.doubanio.com/view/subject/l/public/s33803190.jpg', 'Java 领域经典入门教材，全面覆盖 Java 语言基础、面向对象、集合框架、并发编程等核心概念。适合零基础或有其他语言经验的开发者系统学习 Java。', '后端', 1, 4.8, 95, '["Java","基础","入门"]'),
('深入理解 Java 虚拟机', '周志明', '978-7111641247', 'https://img2.doubanio.com/view/subject/l/public/s33875726.jpg', '全面讲解 JVM 内存模型、垃圾回收、类加载机制、性能调优等，是理解 Java 底层原理的必读之作。', '后端', 3, 4.9, 92, '["Java","JVM","高级"]'),
('JavaScript 高级程序设计', 'Matt Frisbie', '978-7115545381', 'https://img1.doubanio.com/view/subject/l/public/s33703494.jpg', '前端开发者的红宝书，全面覆盖 JavaScript 语言机制、DOM、BOM、Ajax 以及 ES6+ 新特性。', '前端', 2, 4.7, 90, '["JavaScript","前端","进阶"]'),
('算法导论', 'Thomas H. Cormen', '978-7111407010', 'https://img9.doubanio.com/view/subject/l/public/s25648004.jpg', '算法领域的教科书级著作，覆盖排序、图论、动态规划、NP 完全性等核心算法与数据结构。', '算法', 3, 4.6, 88, '["算法","数据结构","高级"]'),
('Spring Boot 实战', 'Craig Walls', '978-7115453686', 'https://img1.doubanio.com/view/subject/l/public/s29369295.jpg', '从零开始学习 Spring Boot 框架，快速掌握自动配置、Web 开发、数据库集成、安全认证等核心功能。', '后端', 1, 4.5, 86, '["Spring Boot","Java","入门"]'),
('React 设计原理', '卡颂', '978-7121449277', 'https://img1.doubanio.com/view/subject/l/public/s34285820.jpg', '深入 React 源码层面，解析 Fiber 架构、Hooks 原理、Concurrent Mode 等核心设计，帮助前端开发者知其所以然。', '前端', 3, 4.7, 85, '["React","前端","高级"]'),
('Python 编程从入门到实践', 'Eric Matthes', '978-7115546081', 'https://img2.doubanio.com/view/subject/l/public/s34325020.jpg', 'Python 零基础入门经典，涵盖基本语法、数据结构、Web 开发、数据可视化和 Django 项目实战。', 'Python', 1, 4.6, 84, '["Python","入门","实战"]'),
('设计模式：可复用面向对象软件的基础', 'GoF', '978-7111618331', 'https://img1.doubanio.com/view/subject/l/public/s33477804.jpg', '软件工程经典中的经典，23 种设计模式的权威解读，提升代码设计与架构能力的必读书目。', '架构', 2, 4.5, 82, '["设计模式","架构","进阶"]');

-- 网站
INSERT INTO `t_website` (`name`, `url`, `description`, `category`, `difficulty`, `rating`, `recommend_score`, `tags`) VALUES
('MDN Web Docs', 'https://developer.mozilla.org/zh-CN/', 'Mozilla 维护的 Web 技术权威文档，覆盖 HTML、CSS、JavaScript、Web API 等全部前端技术标准。', '前端', 1, 4.9, 96, '["前端","文档","MDN"]'),
('LeetCode 力扣', 'https://leetcode.cn/', '全球最大的算法刷题平台，提供数千道编程题目，支持多种语言，是面试准备的核心工具。', '算法', 2, 4.8, 94, '["算法","刷题","面试"]'),
('Spring 官方文档', 'https://docs.spring.io/spring-boot/docs/current/reference/html/', 'Spring Boot 官方参考文档，最权威的配置与用法指南。', '后端', 2, 4.7, 88, '["Spring","后端","文档"]'),
('菜鸟教程', 'https://www.runoob.com/', '面向初学者的综合编程教程网站，提供多种编程语言的基础教程与在线运行环境。', '综合', 1, 4.3, 80, '["入门","教程","综合"]');

-- 博客
INSERT INTO `t_blog` (`title`, `url`, `author`, `platform`, `description`, `category`, `difficulty`, `rating`, `recommend_score`, `tags`) VALUES
('阮一峰的网络日志', 'https://www.ruanyifeng.com/blog/', '阮一峰', '个人博客', '涵盖 JavaScript、ES6、Node.js、网络协议、软件工程等前端及 Web 领域的深度技术文章。', '前端', 1, 4.8, 93, '["前端","JavaScript","ES6"]'),
('美团技术团队博客', 'https://tech.meituan.com/', '美团技术团队', '企业博客', '美团技术团队的官方技术博客，分享后端架构、数据库优化、分布式系统等大厂实战经验。', '后端', 2, 4.7, 91, '["后端","架构","大厂"]'),
('掘金 - 前端热门', 'https://juejin.cn/frontend', '社区', '掘金', '掘金社区前端频道，汇聚最新前端框架教程、工程化实践和职业成长分享。', '前端', 1, 4.5, 85, '["前端","社区","掘金"]'),
('JavaGuide', 'https://javaguide.cn/', 'Guide', 'GitHub', '一份涵盖 Java 基础、集合、并发、JVM、Spring、分布式的系统性学习指南，广受好评的 Java 面试资料。', '后端', 2, 4.8, 93, '["Java","面试","指南"]');

-- 学习路线
INSERT INTO `t_learning_path` (`name`, `description`, `category`, `steps`) VALUES
('Java 后端学习路线', '从 Java 基础到 Spring Boot 微服务的系统学习路线', '后端',
 '[{"order":1,"title":"Java 基础巩固","resourceIds":[1]},{"order":2,"title":"Spring Boot 入门","resourceIds":[5,11]},{"order":3,"title":"JVM 与性能调优","resourceIds":[2]},{"order":4,"title":"设计模式与架构","resourceIds":[8]}]'),
('前端开发学习路线', '从 JavaScript 基础到 React 进阶的前端学习路径', '前端',
 '[{"order":1,"title":"JavaScript 语言基础","resourceIds":[3,9]},{"order":2,"title":"前端框架入门","resourceIds":[6,15]},{"order":3,"title":"工程化与性能优化","resourceIds":[13]}]'),
('算法面试冲刺路线', '面向求职者的算法学习路线，从基础到进阶', '算法',
 '[{"order":1,"title":"数据结构基础","resourceIds":[4]},{"order":2,"title":"刷题实战","resourceIds":[10]},{"order":3,"title":"面试高频专题","resourceIds":[10,4]}]');
