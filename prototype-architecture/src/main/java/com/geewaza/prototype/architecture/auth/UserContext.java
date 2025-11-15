package com.geewaza.prototype.architecture.auth;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class UserContext {

    private String userId;
    private String userName;
    private ContextUserIdentity currentIdentity;

    public interface ContextUserIdentity {

        /**
         * 权限信息
         *
         * @return 权限信息
         */
        List<String> getPermissions();

        /**
         * 角色信息
         *
         * @return 角色信息
         */
        List<UserIdentityRole> getRoles();
    }
}
