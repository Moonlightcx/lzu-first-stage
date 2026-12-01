package com.xingyun.training.user.common.domain.constants;

/**
 * <p> @description 认证相关常量。
 *
 * @author : 训练项目组
 * @date : 2026-11-30
 **/
public final class AuthConstants {

    /** Authorization 请求头 */
    public static final String TOKEN_HEADER = "Authorization";
    /** Bearer 前缀 */
    public static final String BEARER_PREFIX = "Bearer ";
    /** Bearer 前缀长度 */
    public static final int BEARER_PREFIX_LENGTH = BEARER_PREFIX.length();
    /** OPTIONS 预检请求 */
    public static final String HTTP_METHOD_OPTIONS = "OPTIONS";
    /** JSON 响应类型 */
    public static final String CONTENT_TYPE_JSON_UTF8 = "application/json;charset=UTF-8";
    /** JWT claim：用户 id */
    public static final String CLAIM_USER_ID = "userId";
    /** JWT claim：角色 */
    public static final String CLAIM_ROLE = "role";
    /** JWT claim：名称 */
    public static final String CLAIM_NAME = "name";
    /** token 默认有效期（分钟） */
    public static final int DEFAULT_EXPIRE_MINUTES = 120;

    private AuthConstants() {
    }
}
