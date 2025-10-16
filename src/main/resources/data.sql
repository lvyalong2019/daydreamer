-- 切换到目标数据库
USE daydreamer_db;

-- 插入初始测试数据
-- 如果表中已有数据，这些语句可能会因为唯一约束失败，但不会影响应用启动
INSERT IGNORE INTO user (username, email, age) VALUES
('alice', 'alice@example.com', 25),    -- 用户 Alice，25岁
('bob', 'bob@example.com', 30),        -- 用户 Bob，30岁
('charlie', 'charlie@example.com', 28); -- 用户 Charlie，28岁