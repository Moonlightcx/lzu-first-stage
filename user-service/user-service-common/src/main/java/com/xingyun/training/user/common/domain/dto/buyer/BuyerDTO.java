package com.xingyun.training.user.common.domain.dto.buyer;

import lombok.Data;

/**
 * <p> @description 买家 DTO。
 *
 * @author : 训练项目组
 * @date : 2026-11-29
 **/
@Data
public class BuyerDTO {
    /** 买家 id */
    private Long buyerId;
    /** 关联账号 id */
    private Long accountId;
    /** 买家姓名 */
    private String name;
    /** 手机号（脱敏） */
    private String phone;
    /** 1 启用，0 禁用 */
    private Integer status;
    /** 1 合作中，2 终止合作 */
    private Integer cooperationStatus;
}
