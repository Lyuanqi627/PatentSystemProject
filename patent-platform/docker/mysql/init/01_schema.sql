-- =============================================================
-- 专利平台 - 基础库表结构
-- 注意：Nacos 会使用相同库（patent_platform），
-- 它自己的表由 Nacos 首次启动时自动创建
-- =============================================================

-- 用户表
CREATE TABLE IF NOT EXISTS patent_user (
    id BIGINT NOT NULL COMMENT '主键',
    username VARCHAR(64) NOT NULL COMMENT '用户名',
    password VARCHAR(256) NOT NULL COMMENT '密码（BCrypt）',
    nickname VARCHAR(64) DEFAULT NULL COMMENT '昵称',
    email VARCHAR(128) DEFAULT NULL COMMENT '邮箱',
    phone VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    avatar VARCHAR(512) DEFAULT NULL COMMENT '头像',
    sex TINYINT DEFAULT 0 COMMENT '性别 (0-未知,1-男,2-女)',
    status TINYINT DEFAULT 0 COMMENT '状态 (0-正常,1-停用)',
    remark VARCHAR(256) DEFAULT NULL COMMENT '备注',
    del_flag TINYINT DEFAULT 0 COMMENT '删除标记',
    create_by VARCHAR(64) DEFAULT 'system' COMMENT '创建人',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_by VARCHAR(64) DEFAULT NULL COMMENT '更新人',
    update_time DATETIME DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';

-- 角色表
CREATE TABLE IF NOT EXISTS patent_role (
    id BIGINT NOT NULL COMMENT '主键',
    name VARCHAR(64) NOT NULL COMMENT '角色名称',
    code VARCHAR(64) NOT NULL COMMENT '角色标识',
    description VARCHAR(256) DEFAULT NULL COMMENT '描述',
    status TINYINT DEFAULT 0 COMMENT '状态 (0-正常,1-停用)',
    sort INT DEFAULT 0 COMMENT '排序',
    del_flag TINYINT DEFAULT 0 COMMENT '删除标记',
    create_by VARCHAR(64) DEFAULT 'system',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_by VARCHAR(64) DEFAULT NULL,
    update_time DATETIME DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_code (code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='角色表';

-- 用户-角色关联表
CREATE TABLE IF NOT EXISTS patent_user_role (
    id BIGINT NOT NULL COMMENT '主键',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    role_id BIGINT NOT NULL COMMENT '角色ID',
    PRIMARY KEY (id),
    KEY idx_user_id (user_id),
    KEY idx_role_id (role_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户角色关联表';

-- 菜单表
CREATE TABLE IF NOT EXISTS patent_menu (
    id BIGINT NOT NULL COMMENT '主键',
    parent_id BIGINT DEFAULT 0 COMMENT '父菜单ID',
    name VARCHAR(64) NOT NULL COMMENT '菜单名称',
    permission VARCHAR(128) DEFAULT NULL COMMENT '权限标识',
    path VARCHAR(256) DEFAULT NULL COMMENT '路由路径',
    component VARCHAR(256) DEFAULT NULL COMMENT '组件路径',
    icon VARCHAR(64) DEFAULT NULL COMMENT '图标',
    type TINYINT DEFAULT 0 COMMENT '类型 (0-目录,1-菜单,2-按钮)',
    sort INT DEFAULT 0 COMMENT '排序',
    status TINYINT DEFAULT 0 COMMENT '状态 (0-正常,1-停用)',
    visible TINYINT DEFAULT 1 COMMENT '是否可见 (1-显示,0-隐藏)',
    del_flag TINYINT DEFAULT 0,
    create_by VARCHAR(64) DEFAULT 'system',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_by VARCHAR(64) DEFAULT NULL,
    update_time DATETIME DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_parent_id (parent_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='菜单表';

-- 角色-菜单关联表
CREATE TABLE IF NOT EXISTS patent_role_menu (
    id BIGINT NOT NULL COMMENT '主键',
    role_id BIGINT NOT NULL COMMENT '角色ID',
    menu_id BIGINT NOT NULL COMMENT '菜单ID',
    PRIMARY KEY (id),
    KEY idx_role_id (role_id),
    KEY idx_menu_id (menu_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='角色菜单关联表';

-- 专利表
CREATE TABLE IF NOT EXISTS patent_info (
    id BIGINT NOT NULL COMMENT '主键',
    patent_no VARCHAR(64) NOT NULL COMMENT '专利号',
    name VARCHAR(256) NOT NULL COMMENT '专利名称',
    type VARCHAR(32) DEFAULT NULL COMMENT '专利类型 (发明专利/实用新型/外观设计)',
    applicant VARCHAR(256) DEFAULT NULL COMMENT '申请人',
    inventor VARCHAR(512) DEFAULT NULL COMMENT '发明人',
    application_date DATE DEFAULT NULL COMMENT '申请日期',
    publication_date DATE DEFAULT NULL COMMENT '公开日期',
    authorization_date DATE DEFAULT NULL COMMENT '授权日期',
    status VARCHAR(32) DEFAULT NULL COMMENT '法律状态',
    abstract_text TEXT DEFAULT NULL COMMENT '摘要',
    category_id BIGINT DEFAULT NULL COMMENT '分类ID',
    file_url VARCHAR(512) DEFAULT NULL COMMENT '附件地址',
    del_flag TINYINT DEFAULT 0,
    create_by VARCHAR(64) DEFAULT 'system',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_by VARCHAR(64) DEFAULT NULL,
    update_time DATETIME DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_patent_no (patent_no),
    KEY idx_name (name),
    KEY idx_applicant (applicant),
    KEY idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='专利信息表';

-- =============================================================
-- 初始数据
-- =============================================================

-- 默认管理员 (密码: admin123, BCrypt)
INSERT IGNORE INTO patent_user (id, username, password, nickname, email, status, remark)
VALUES (1, 'admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5EH', '系统管理员', 'admin@patent.com', 0, '超级管理员');

-- 默认角色
INSERT IGNORE INTO patent_role (id, name, code, description, sort) VALUES
(1, '超级管理员', 'ROLE_SUPER_ADMIN', '系统超级管理员', 1),
(2, '企业用户', 'ROLE_ENTERPRISE', '企业用户', 2),
(3, '高校用户', 'ROLE_UNIVERSITY', '高校/科研院所用户', 3);

-- 分配角色
INSERT IGNORE INTO patent_user_role (id, user_id, role_id) VALUES (1, 1, 1);
