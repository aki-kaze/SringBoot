-- 寻侗三江后台管理系统数据库初始化脚本

CREATE DATABASE IF NOT EXISTS xundong_sanjiang DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE xundong_sanjiang;

-- 景点表
CREATE TABLE IF NOT EXISTS attraction (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL COMMENT '景点名称',
    price DECIMAL(10, 2) NOT NULL COMMENT '价格',
    image VARCHAR(500) COMMENT '图片URL',
    intro TEXT COMMENT '简介',
    opening_hours VARCHAR(100) COMMENT '开放时间',
    address VARCHAR(300) COMMENT '地址',
    category VARCHAR(50) COMMENT '分类：hot, holiday, niche',
    badge VARCHAR(50) COMMENT '标签',
    status INT DEFAULT 1 COMMENT '状态：0-下架，1-上架',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='景点表';

-- 用户表
CREATE TABLE IF NOT EXISTS user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    openid VARCHAR(100) UNIQUE COMMENT '微信openid',
    nickname VARCHAR(100) COMMENT '昵称',
    avatar VARCHAR(500) COMMENT '头像URL',
    phone VARCHAR(20) COMMENT '手机号',
    gender INT DEFAULT 0 COMMENT '性别：0-未知，1-男，2-女',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 订单表
CREATE TABLE IF NOT EXISTS `order` (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_no VARCHAR(50) UNIQUE NOT NULL COMMENT '订单号',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    attraction_id BIGINT NOT NULL COMMENT '景点ID',
    attraction_title VARCHAR(200) COMMENT '景点名称',
    quantity INT DEFAULT 1 COMMENT '数量',
    total_price DECIMAL(10, 2) NOT NULL COMMENT '总价',
    status INT DEFAULT 0 COMMENT '状态：0-待支付，1-已支付，2-已使用，3-已取消',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_user_id (user_id),
    INDEX idx_attraction_id (attraction_id),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- 游记表
CREATE TABLE IF NOT EXISTS moment (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL COMMENT '用户ID',
    nickname VARCHAR(100) COMMENT '用户昵称',
    avatar VARCHAR(500) COMMENT '用户头像',
    content TEXT COMMENT '内容',
    images TEXT COMMENT '图片列表（JSON格式）',
    like_count INT DEFAULT 0 COMMENT '点赞数',
    comment_count INT DEFAULT 0 COMMENT '评论数',
    status INT DEFAULT 1 COMMENT '状态：0-待审核，1-已发布，2-已删除',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_user_id (user_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='游记表';

-- 活动表
CREATE TABLE IF NOT EXISTS activity (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL COMMENT '活动标题',
    description TEXT COMMENT '活动描述',
    image VARCHAR(500) COMMENT '活动图片',
    start_time DATETIME COMMENT '开始时间',
    end_time DATETIME COMMENT '结束时间',
    location VARCHAR(300) COMMENT '活动地点',
    status INT DEFAULT 0 COMMENT '状态：0-未开始，1-进行中，2-已结束',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='活动表';

-- 插入测试数据
INSERT INTO attraction (title, price, image, intro, opening_hours, address, category, badge, status) VALUES
('程阳八寨景区门票(网络)', 80.00, '/static/icon/index.png', '程阳八寨由八个侗族自然村寨组成，这里保存着完好的侗族木构建筑、服饰、银饰、饮食等传统文化，还有标志性的程阳永济桥（风雨桥），是体验侗族风情的绝佳去处。', '8:00-20:00', '广西柳州市三江侗族自治县林溪镇', 'hot', NULL, 1),
('三江鼓楼参观票(网络)', 60.00, '/static/icon/order.png', '三江鼓楼是世界上最高的侗族鼓楼，高42.6米，共有27层，整座建筑不用一钉一铆，全靠木构件穿插咬合而成，展现了精湛的侗族木构建筑技艺。', '8:30-17:30', '广西柳州市三江侗族自治县古宜镇三江风雨桥旁', 'hot', NULL, 1),
('侗族大歌表演(贵宾席)', 120.00, '/static/icon/user.png', '侗族大歌是中国非物质文化遗产，无伴奏、无指挥的多声部合唱，表演内容涵盖自然、爱情、生活等，贵宾席可近距离感受侗族歌手的天籁之音，还可参与互动环节。', '19:30-21:00（每日一场）', '广西柳州市三江侗族自治县侗乡鸟巢', 'hot', '象宝推荐', 1);

