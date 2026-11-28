package com.xingyun.training.user.infrastructure.db.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p> @description 数据库 PO。
 *
 * @author : 训练项目组
 * @date : 2026-11-28
 **/
@Data
@TableName("seller")
public class SellerPO {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long accountId;
    private String name;
    private String phone;
    private String shopName;
    private Integer status;
    private Long createdAt;
    private Long updatedAt;
    private Integer version;
}
