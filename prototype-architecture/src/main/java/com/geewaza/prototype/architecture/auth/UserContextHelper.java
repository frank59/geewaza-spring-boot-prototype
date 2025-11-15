package com.geewaza.prototype.architecture.auth;

import com.geewaza.prototype.architecture.error.UnauthorizedException;
import java.util.Optional;

/**
 * Provide parse User Context Object feature.
 */
public class UserContextHelper {
    public static UserContext currentUser() {
        return Optional.ofNullable(UserContextHolder.getContext()).orElseThrow(
            UnauthorizedException::new);
    }

    public static String currentUserId() {
        return currentUser().getUserId();
    }
}
