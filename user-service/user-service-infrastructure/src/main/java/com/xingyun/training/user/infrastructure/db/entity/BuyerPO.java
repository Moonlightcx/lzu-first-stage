package com.xingyun.training.user.infrastructure.db.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p> @description 买家持久化对象，对应表 buyer。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
@TableName("buyer")
public class BuyerPO {
    /** 主键，自增 */
    @TableId(type = IdType.AUTO)
    private Long id;
    /** 关联账号 id，唯一 */
    private Long accountId;
    /** 买家姓名 */
    private String name;
    /** 手机号 */
    private String phone;
    /** 1 启用，0 禁用 */
    private Integer status;
    /** 1 合作中，2 终止合作 */
    private Integer cooperationStatus;
    /** 创建时间（毫秒） */
    private Long createdAt;
    /** 更新时间（毫秒） */
    private Long updatedAt;
    /** 版本号 */
    private Integer version;
}
