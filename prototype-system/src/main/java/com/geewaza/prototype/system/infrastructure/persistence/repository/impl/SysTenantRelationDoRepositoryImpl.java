package com.geewaza.prototype.system.infrastructure.persistence.repository.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.geewaza.prototype.system.infrastructure.persistence.entity.SysTenantRelationDO;
import com.geewaza.prototype.system.infrastructure.persistence.mapper.SysTenantRelationMapper;
import com.geewaza.prototype.system.infrastructure.persistence.repository.SysTenantRelationDoRepository;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 租户关联关系表 服务实现类
 * </p>
 *
 * @author mybatis-plus generator
 * @since 2025-05-01 03:12:41
 */
@Service
public class SysTenantRelationDoRepositoryImpl extends
    ServiceImpl<SysTenantRelationMapper, SysTenantRelationDO> implements
    SysTenantRelationDoRepository {

}
