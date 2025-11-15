package com.geewaza.prototype.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.geewaza.prototype.architecture.auth.UserContextHelper;
import java.time.LocalDateTime;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

/**
 * @author wangheng
 */
@Component
@Slf4j
public class UserMetaObjectHandler implements MetaObjectHandler {

    private final static String CREATE_TIME = "createTime";

    private final static String UPDATE_TIME = "updateTime";

    private final static String OPERATE_TIME = "operateTime";

    private final static String CREATE_USER = "createUser";

    private final static String UPDATE_USER = "updateUser";

    private final static String CREATE_USER_ID = "createUserId";

    private final static String UPDATE_USER_ID = "updateUserId";

    private final static String CREATE_BY = "createBy";

    private final static String UPDATE_BY = "updateBy";

    private final static String CREATOR = "creator";

    private final static String MODIFIER = "modifier";

    @Override
    public void insertFill(MetaObject metaObject) {
        String userId = getUserId();
        LocalDateTime localDateTime = LocalDateTime.now();
        this.setFieldValByName(CREATE_TIME, localDateTime, metaObject);
        this.setFieldValByName(UPDATE_TIME, localDateTime, metaObject);
        this.setFieldValByName(OPERATE_TIME, localDateTime, metaObject);
        this.setFieldValByName(CREATE_USER, userId, metaObject);
        this.setFieldValByName(UPDATE_USER, userId, metaObject);
        this.setFieldValByName(CREATE_USER_ID, userId, metaObject);
        this.setFieldValByName(UPDATE_USER_ID, userId, metaObject);
        this.setFieldValByName(CREATE_BY, userId, metaObject);
        this.setFieldValByName(UPDATE_BY, userId, metaObject);
        this.setFieldValByName(CREATOR, userId, metaObject);
        this.setFieldValByName(MODIFIER, userId, metaObject);
    }

    @Override
    public void updateFill(MetaObject metaObject) {
        String userId = getUserId();
        this.setFieldValByName(UPDATE_TIME, LocalDateTime.now(), metaObject);
        this.setFieldValByName(OPERATE_TIME, LocalDateTime.now(), metaObject);
        this.setFieldValByName(UPDATE_USER, userId, metaObject);
        this.setFieldValByName(UPDATE_USER_ID, userId, metaObject);
        this.setFieldValByName(UPDATE_BY, userId, metaObject);
        this.setFieldValByName(MODIFIER, userId, metaObject);
    }

    private String getUserId() {
        try {
            return UserContextHelper.currentUserId();
        } catch (Exception e) {
            log.error("转换登录信息有误", e);
            return null;
        }
    }
}
