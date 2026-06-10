-- =====================================================
-- Artwork Platform - Database Initialization Script
-- Database: MySQL 8.0+
-- =====================================================

CREATE DATABASE IF NOT EXISTS artwork
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE artwork;

-- ---------------------------------------------------
-- 1. 用户表
-- ---------------------------------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
    `user_id`     BIGINT       NOT NULL AUTO_INCREMENT COMMENT '用户唯一标识',
    `username`    VARCHAR(50)  NOT NULL COMMENT '用户名',
    `password`    VARCHAR(255) NOT NULL COMMENT '密码（加密存储）',
    `created_at`  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
    `updated_at`  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`user_id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- ---------------------------------------------------
-- 2. 作品表
-- ---------------------------------------------------
DROP TABLE IF EXISTS `work`;
CREATE TABLE `work` (
    `work_id`       BIGINT       NOT NULL AUTO_INCREMENT COMMENT '作品唯一标识',
    `user_id`       BIGINT       NOT NULL COMMENT '作者ID',
    `title`         VARCHAR(100) NOT NULL COMMENT '作品标题',
    `description`   VARCHAR(200) NULL     COMMENT '作品说明',
    `content`       LONGTEXT     NULL     COMMENT '作品数据（画布JSON数据）',
    `publish_scope` VARCHAR(20)  NOT NULL DEFAULT 'public' COMMENT '发布范围：public-公开，private-仅自己可见',
    `created_at`    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `updated_at`    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`work_id`),
    KEY `idx_user_id` (`user_id`),
    KEY `idx_title` (`title`),
    CONSTRAINT `fk_work_user` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='作品表';

-- ---------------------------------------------------
-- 3. 评价表（评星）
-- ---------------------------------------------------
DROP TABLE IF EXISTS `rating`;
CREATE TABLE `rating` (
    `rating_id`  BIGINT   NOT NULL AUTO_INCREMENT COMMENT '评价唯一标识',
    `work_id`    BIGINT   NOT NULL COMMENT '作品ID',
    `user_id`    BIGINT   NOT NULL COMMENT '评价用户ID',
    `score`      TINYINT  NOT NULL COMMENT '评星（1-5）',
    `created_at` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '评价时间',
    PRIMARY KEY (`rating_id`),
    UNIQUE KEY `uk_work_user` (`work_id`, `user_id`),
    KEY `idx_work_id` (`work_id`),
    KEY `idx_user_id` (`user_id`),
    CONSTRAINT `fk_rating_work` FOREIGN KEY (`work_id`) REFERENCES `work` (`work_id`) ON DELETE CASCADE,
    CONSTRAINT `fk_rating_user` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='评价表';
