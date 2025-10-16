-- 创建数据库，如果不存在的话
-- utf8mb4 字符集支持完整的 Unicode，包括表情符号
-- COLLATE 指定排序规则，unicode_ci 表示不区分大小写
CREATE DATABASE IF NOT EXISTS daydreamer_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 切换到新创建的数据库
USE daydreamer_db;

-- 创建用户表
-- IF NOT EXISTS 避免表已存在时报错
CREATE TABLE IF NOT EXISTS user (
                                    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键ID，自增长',
                                    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名，唯一',
    email VARCHAR(100) COMMENT '邮箱地址',
    age INT COMMENT '年龄',
    -- DATETIME(6) 支持微秒精度，DEFAULT 设置默认值
    create_time DATETIME(6) DEFAULT CURRENT_TIMESTAMP(6) COMMENT '创建时间',
    update_time DATETIME(6) DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6) COMMENT '更新时间，自动更新'
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';