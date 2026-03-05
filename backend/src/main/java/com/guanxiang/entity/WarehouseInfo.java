package com.guanxiang.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("warehouse_info")
public class WarehouseInfo {
    @TableId
    private Long id;
    private String warehouseCode;
    private String productName;
    private String productType;
    private BigDecimal stockQuantity;
    private String unit;
    private LocalDate inboundDate;
    private String storageLocation;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
