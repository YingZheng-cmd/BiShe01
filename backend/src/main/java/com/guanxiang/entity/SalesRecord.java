package com.guanxiang.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("sales_record")
public class SalesRecord {
    @TableId
    private Long id;
    private String salesNo;
    private Long warehouseId;
    private String customerName;
    private LocalDate salesDate;
    private BigDecimal salesQuantity;
    private BigDecimal unitPrice;
    private BigDecimal totalAmount;
    private Long salesPersonId;
    private String remark;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
