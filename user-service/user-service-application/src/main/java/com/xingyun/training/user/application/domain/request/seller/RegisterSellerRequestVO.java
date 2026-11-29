package com.xingyun.training.user.application.domain.request.seller;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/** 注册卖家请求 VO。 */
@Data
public class RegisterSellerRequestVO {
    @NotBlank(message = "账号不能为空")
    /** 登录账号 */
    private String account;
    @NotBlank(message = "密码不能为空")
    /** 明文密码 */
    private String password;
    @NotBlank(message = "姓名不能为空")
    /** 名称 */
    private String name;
    @NotBlank(message = "手机号不能为空")
    /** 手机号 */
    private String phone;
    @NotBlank(message = "店铺名不能为空")
    /** 店铺名 */
    private String shopName;
}
