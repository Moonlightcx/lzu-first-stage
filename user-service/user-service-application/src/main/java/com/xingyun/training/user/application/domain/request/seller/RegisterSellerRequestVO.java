package com.xingyun.training.user.application.domain.request.seller;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * <p> @description 注册卖家请求 VO。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class RegisterSellerRequestVO {
    /** 登录账号 */
    @NotBlank(message = "账号不能为空")
    private String account;

    /** 明文密码 */
    @NotBlank(message = "密码不能为空")
    private String password;

    /** 名称 */
    @NotBlank(message = "姓名不能为空")
    private String name;

    /** 手机号 */
    @NotBlank(message = "手机号不能为空")
    private String phone;

    /** 店铺名 */
    @NotBlank(message = "店铺名不能为空")
    private String shopName;
}
