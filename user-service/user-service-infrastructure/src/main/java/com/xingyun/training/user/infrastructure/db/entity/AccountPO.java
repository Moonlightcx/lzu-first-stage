package com.xingyun.training.user.infrastructure.db.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p> @description 账号持久化对象，对应表 account。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
@TableName("account")
public class AccountPO {
    /** 主键，自增 */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 登录账号，唯一 */
    private String account;
    /** BCrypt hash */
    private String passwordHash;
    /** 账号名称 */
    private String name;
    /** 手机号，唯一 */
    private String phone;
    /** 1 启用，0 禁用 */
    private Integer status;
    /** BUYER / SELLER */
    private String role;
    /** 创建时间（毫秒） */
    private Long createdAt;
    /** 更新时间（毫秒） */
    private Long updatedAt;
    /** 版本号 */
    private Integer version;
}
