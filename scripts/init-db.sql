-- ============================================
-- AI 穿搭 Agent 系统 - 数据库初始化脚本
-- 数据库: outfit_agent
-- 字符集: utf8mb4
-- ============================================

CREATE DATABASE IF NOT EXISTS outfit_agent 
    DEFAULT CHARACTER SET utf8mb4 
    COLLATE utf8mb4_unicode_ci;

USE outfit_agent;

-- ============================================
-- 1. 用户表
-- ============================================
CREATE TABLE IF NOT EXISTS user (
    id BIGINT PRIMARY KEY COMMENT '用户ID',
    phone VARCHAR(20) COMMENT '手机号',
    nick_name VARCHAR(64) COMMENT '昵称',
    avatar_url VARCHAR(512) COMMENT '头像URL',
    open_id VARCHAR(64) COMMENT '微信OpenID',
    status TINYINT DEFAULT 1 COMMENT '状态: 1-正常 0-禁用',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除: 1-已删除',
    INDEX idx_phone (phone),
    INDEX idx_open_id (open_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ============================================
-- 2. 用户画像表
-- ============================================
CREATE TABLE IF NOT EXISTS user_profile (
    id BIGINT PRIMARY KEY COMMENT '主键ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    gender VARCHAR(16) COMMENT '性别: MALE/FEMALE/UNISEX',
    age INT COMMENT '年龄',
    height INT COMMENT '身高(cm)',
    weight INT COMMENT '体重(kg)',
    body_type VARCHAR(32) COMMENT '体型: SLIM/STANDARD/ATHLETIC/CURVY',
    city VARCHAR(64) COMMENT '所在城市',
    style_preference VARCHAR(128) COMMENT '风格偏好: CASUAL/BUSINESS/STREET/VINTAGE',
    budget_monthly INT COMMENT '月度预算(元)',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY uk_user_id (user_id),
    INDEX idx_city (city)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户画像表';

-- ============================================
-- 3. 衣柜单品表
-- ============================================
CREATE TABLE IF NOT EXISTS wardrobe_item (
    id BIGINT PRIMARY KEY COMMENT '单品ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    category VARCHAR(32) NOT NULL COMMENT '品类: TOP/BOTTOM/OUTER/SHOES/ACCESSORY',
    sub_category VARCHAR(64) COMMENT '子品类: TSHIRT/JEANS/JACKET/BOOTS',
    color VARCHAR(32) COMMENT '颜色',
    brand VARCHAR(64) COMMENT '品牌',
    season VARCHAR(64) COMMENT '适用季节: SPRING/SUMMER/AUTUMN/WINTER',
    style_tags VARCHAR(256) COMMENT '风格标签: JSON数组',
    image_url VARCHAR(512) COMMENT '图片URL',
    is_available TINYINT DEFAULT 1 COMMENT '是否可用: 1-可用 0-不可用',
    note VARCHAR(256) COMMENT '备注',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除',
    INDEX idx_user_id (user_id),
    INDEX idx_category (category),
    INDEX idx_is_available (is_available)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='衣柜单品表';

-- ============================================
-- 4. 商品池表
-- ============================================
CREATE TABLE IF NOT EXISTS product (
    id BIGINT PRIMARY KEY COMMENT '商品ID',
    category VARCHAR(32) NOT NULL COMMENT '品类',
    sub_category VARCHAR(64) COMMENT '子品类',
    name VARCHAR(128) COMMENT '商品名称',
    color VARCHAR(32) COMMENT '颜色',
    style_tags VARCHAR(256) COMMENT '风格标签: JSON数组',
    price DECIMAL(10,2) COMMENT '价格',
    image_url VARCHAR(512) COMMENT '图片URL',
    purchase_url VARCHAR(512) COMMENT '购买链接',
    source VARCHAR(32) COMMENT '来源: TMALL/JD/TAOBAO',
    season VARCHAR(64) COMMENT '适用季节',
    status TINYINT DEFAULT 1 COMMENT '状态: 1-上架 0-下架',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    INDEX idx_category (category),
    INDEX idx_price (price),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商品池表';

-- ============================================
-- 5. 穿搭请求表
-- ============================================
CREATE TABLE IF NOT EXISTS outfit_request (
    id BIGINT PRIMARY KEY COMMENT '请求ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    raw_input VARCHAR(512) NOT NULL COMMENT '用户原始输入',
    scene VARCHAR(32) COMMENT '场景: COMMUTE/DATE/TRAVEL',
    city VARCHAR(64) COMMENT '城市(用于天气)',
    weather_info VARCHAR(256) COMMENT '天气信息: JSON',
    constraints VARCHAR(512) COMMENT '约束条件: JSON',
    status VARCHAR(32) DEFAULT 'PENDING' COMMENT '状态: PENDING/PROCESSING/COMPLETED/FAILED',
    error_msg VARCHAR(512) COMMENT '错误信息',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    completed_at TIMESTAMP COMMENT '完成时间',
    INDEX idx_user_id (user_id),
    INDEX idx_status (status),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='穿搭请求表';

-- ============================================
-- 6. 穿搭推荐结果表
-- ============================================
CREATE TABLE IF NOT EXISTS outfit_recommendation (
    id BIGINT PRIMARY KEY COMMENT '推荐ID',
    request_id BIGINT NOT NULL COMMENT '请求ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    theme VARCHAR(128) COMMENT '穿搭主题',
    scene VARCHAR(32) COMMENT '场景',
    top_item VARCHAR(512) COMMENT '上装: JSON',
    bottom_item VARCHAR(512) COMMENT '下装: JSON',
    outer_item VARCHAR(512) COMMENT '外套: JSON',
    shoes_item VARCHAR(512) COMMENT '鞋子: JSON',
    accessories VARCHAR(1024) COMMENT '配饰: JSON数组',
    reasoning TEXT COMMENT '推荐理由',
    share_copy TEXT COMMENT '分享文案',
    recommended_products VARCHAR(2048) COMMENT '推荐商品: JSON数组',
    total_price DECIMAL(10,2) COMMENT '总价格',
    is_favorite TINYINT DEFAULT 0 COMMENT '是否收藏',
    feedback_score INT COMMENT '用户评分',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    UNIQUE KEY uk_request_id (request_id),
    INDEX idx_user_id (user_id),
    INDEX idx_created_at (created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='穿搭推荐结果表';

-- ============================================
-- 7. 初始化测试数据 - 商品池
-- ============================================
INSERT INTO product (id, category, sub_category, name, color, style_tags, price, image_url, season) VALUES
(1, 'TOP', 'TSHIRT', '基础款白T恤', '白色', '["CASUAL","BASIC"]', 99.00, 'https://example.com/t1.jpg', 'SPRING,SUMMER,AUTUMN'),
(2, 'TOP', 'SHIRT', '商务休闲衬衫', '蓝色', '["BUSINESS","CASUAL"]', 199.00, 'https://example.com/s1.jpg', 'ALL'),
(3, 'TOP', 'SWEATER', '羊毛针织衫', '灰色', '["CASUAL","WARM"]', 299.00, 'https://example.com/sw1.jpg', 'AUTUMN,WINTER'),
(4, 'BOTTOM', 'JEANS', '修身牛仔裤', '深蓝', '["CASUAL","STREET"]', 249.00, 'https://example.com/j1.jpg', 'ALL'),
(5, 'BOTTOM', 'TROUSERS', '休闲西裤', '黑色', '["BUSINESS","CASUAL"]', 299.00, 'https://example.com/tr1.jpg', 'ALL'),
(6, 'OUTER', 'JACKET', '飞行员夹克', '黑色', '["STREET","CASUAL"]', 499.00, 'https://example.com/ja1.jpg', 'SPRING,AUTUMN'),
(7, 'OUTER', 'COAT', '羊毛大衣', '驼色', '["BUSINESS","ELEGANT"]', 899.00, 'https://example.com/c1.jpg', 'WINTER'),
(8, 'SHOES', 'SNEAKERS', '白色运动鞋', '白色', '["CASUAL","SPORT"]', 399.00, 'https://example.com/sn1.jpg', 'ALL'),
(9, 'SHOES', 'LEATHER', '商务皮鞋', '黑色', '["BUSINESS","FORMAL"]', 599.00, 'https://example.com/l1.jpg', 'ALL'),
(10, 'ACCESSORY', 'BAG', '单肩包', '棕色', '["CASUAL","BUSINESS"]', 399.00, 'https://example.com/b1.jpg', 'ALL');

-- ============================================
-- 8. 初始化测试用户
-- ============================================
INSERT INTO user (id, phone, nick_name, status) VALUES
(1, '13800138000', '测试用户', 1);

INSERT INTO user_profile (id, user_id, gender, age, height, weight, body_type, city, style_preference, budget_monthly) VALUES
(1, 1, 'MALE', 28, 175, 70, 'STANDARD', '上海', 'CASUAL,BUSINESS', 2000);

INSERT INTO wardrobe_item (id, user_id, category, sub_category, color, brand, season, style_tags, is_available) VALUES
(1, 1, 'TOP', 'TSHIRT', '白色', 'UNIQLO', 'SUMMER', '["CASUAL","BASIC"]', 1),
(2, 1, 'TOP', 'SHIRT', '蓝色', 'ZARA', 'ALL', '["BUSINESS"]', 1),
(3, 1, 'BOTTOM', 'JEANS', '深蓝', 'Levis', 'ALL', '["CASUAL"]', 1),
(4, 1, 'SHOES', 'SNEAKERS', '白色', 'Nike', 'ALL', '["SPORT","CASUAL"]', 1);
