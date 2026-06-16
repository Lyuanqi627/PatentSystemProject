package com.patent.common.mybatis.handler;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.patent.common.mybatis.base.BaseEntity;
import org.apache.ibatis.reflection.MetaObject;

import java.time.LocalDateTime;

/**
 * MyBatis-Plus 自动填充处理器
 */
public class MyMetaObjectHandler implements MetaObjectHandler {

    @Override
    public void insertFill(MetaObject metaObject) {
        Object target = metaObject.getOriginalObject();
        if (target instanceof BaseEntity entity) {
            if (entity.getCreateTime() == null) {
                this.strictInsertFill(metaObject, "createTime", LocalDateTime::now, LocalDateTime.class);
            }
            if (entity.getCreateBy() == null) {
                this.strictInsertFill(metaObject, "createBy", this::getCurrentUser, String.class);
            }
            if (entity.getDelFlag() == null) {
                this.strictInsertFill(metaObject, "delFlag", () -> 0, Integer.class);
            }
        }
        fillUpdateFields(metaObject);
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        fillUpdateFields(metaObject);
    }

    private void fillUpdateFields(MetaObject metaObject) {
        Object target = metaObject.getOriginalObject();
        if (target instanceof BaseEntity entity) {
            if (entity.getUpdateTime() == null) {
                this.strictUpdateFill(metaObject, "updateTime", LocalDateTime::now, LocalDateTime.class);
            }
            if (entity.getUpdateBy() == null) {
                this.strictUpdateFill(metaObject, "updateBy", this::getCurrentUser, String.class);
            }
        }
    }

    /**
     * 从安全上下文获取当前用户名（可被子类覆盖）
     */
    protected String getCurrentUser() {
        try {
            Class<?> holderClass = Class.forName("com.patent.common.security.auth.SecurityHolder");
            Object loginUser = holderClass.getMethod("get").invoke(null);
            if (loginUser != null) {
                Object username = loginUser.getClass().getMethod("getUsername").invoke(loginUser);
                return username != null ? username.toString() : "system";
            }
        } catch (Exception ignored) {
        }
        return "system";
    }
}
