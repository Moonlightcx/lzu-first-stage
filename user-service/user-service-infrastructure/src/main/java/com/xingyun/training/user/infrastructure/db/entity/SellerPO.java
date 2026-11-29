package com.xingyun.training.user.infrastructure.db.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p> @description 卖家持久化对象，对应表 seller。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
@TableName("seller")
public class SellerPO {
    /** 主键，自增 */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 关联账号 id，唯一 */
    private Long accountId;
    /** 卖家姓名 */
    private String name;
    /** 手机号 */
    private String phone;
    /** 店铺名 */
    private String shopName;
    /** 1 启用，0 禁用 */
    private Integer status;
    /** 创建时间（毫秒） */
    private Long createdAt;
    /** 更新时间（毫秒） */
    private Long updatedAt;
    /** 版本号 */
    private Integer version;
}
