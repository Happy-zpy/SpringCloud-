package com.atguigu.cloud;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
*author zpy
*2026/1/23
*/
@Data
public class TPay {

    /**
     *
     */
//    @NotNull(message="[]不能为空")
    private Integer id;
    /**
     * 支付流水号
     */
//    @NotBlank(message="[支付流水号]不能为空")
//    @Size(max= 50,message="编码长度不能超过50")
//    @ApiModelProperty("支付流水号")
//    @Length(max= 50,message="编码长度不能超过50")
    private String payNo;
    /**
     * 订单流水号
     */
//    @NotBlank(message="[订单流水号]不能为空")
//    @Size(max= 50,message="编码长度不能超过50")
//    @ApiModelProperty("订单流水号")
//    @Length(max= 50,message="编码长度不能超过50")
    private String orderNo;
    /**
     * 用户账号ID（修正：数值类型默认值用数值，补充UNSIGNED）
     */
//    @NotNull(message="[用户账号ID（修正：数值类型默认值用数值，补充UNSIGNED）]不能为空")
//    @ApiModelProperty("用户账号ID（修正：数值类型默认值用数值，补充UNSIGNED）")
    private Integer userId;
    /**
     * 交易金额（修正：数值类型默认值用数值，保留两位小数更规范）
     */
//    @NotNull(message="[交易金额（修正：数值类型默认值用数值，保留两位小数更规范）]不能为空")
//    @ApiModelProperty("交易金额（修正：数值类型默认值用数值，保留两位小数更规范）")
    private BigDecimal amount;
    /**
     * 删除标志，默认0不删除，1删除（修正：贴合0/1场景，使用TINYINT(1)）
     */
//    @NotNull(message="[删除标志，默认0不删除，1删除（修正：贴合0/1场景，使用TINYINT(1)）]不能为空")
//    @ApiModelProperty("删除标志，默认0不删除，1删除（修正：贴合0/1场景，使用TINYINT(1)）")
    private Integer deleted;
    /**
     * 创建时间
     */
//    @NotNull(message="[创建时间]不能为空")
//    @ApiModelProperty("创建时间")
    private Date createTime;
    /**
     * 更新时间
     */
//    @NotNull(message="[更新时间]不能为空")
//    @ApiModelProperty("更新时间")
    private Date updateTime;

}
