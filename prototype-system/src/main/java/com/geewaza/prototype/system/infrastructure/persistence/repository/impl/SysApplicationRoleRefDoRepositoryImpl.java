package com.geewaza.prototype.system.infrastructure.persistence.repository.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.geewaza.prototype.system.infrastructure.persistence.entity.SysApplicationRoleRefDO;
import com.geewaza.prototype.system.infrastructure.persistence.mapper.SysApplicationRoleRefMapper;
import com.geewaza.prototype.system.infrastructure.persistence.repository.SysApplicationRoleRefDoRepository;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 应用角色与用户关联表 服务实现类
 * </p>
 *
 * @author mybatis-plus generator
 * @since 2025-05-01 03:12:41
 */
@Service
public class SysApplicationRoleRefDoRepositoryImpl extends
    ServiceImpl<SysApplicationRoleRefMapper, SysApplicationRoleRefDO> implements
    SysApplicationRoleRefDoRepository {

}
