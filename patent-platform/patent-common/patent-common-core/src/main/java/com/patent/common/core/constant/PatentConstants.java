package com.patent.common.core.constant;

/**
 * 系统级常量
 */
public interface PatentConstants {

    String UTF8 = "UTF-8";
    String CONTENT_TYPE_JSON = "application/json;charset=utf-8";
    String TOKEN_HEADER = "Authorization";
    String TOKEN_PREFIX = "Bearer ";

    /** 超级管理员角色 */
    String SUPER_ADMIN = "ROLE_SUPER_ADMIN";

    /** 正常/启用状态 */
    Integer STATUS_NORMAL = 0;
    /** 停用状态 */
    Integer STATUS_DISABLE = 1;

    /** 删除标记 */
    Integer DEL_FLAG_NORMAL = 0;
    Integer DEL_FLAG_DELETED = 1;

    /** 根节点 ID */
    Long ROOT_NODE_ID = 0L;
}
