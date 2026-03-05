package com.guanxiang.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("processing_record")
public class ProcessingRecord {
    @TableId
    private Long id;
    private Long harvestId;
    private LocalDate processDate;
    private String processType;
    private BigDecimal inputQuantity;
    private BigDecimal outputQuantity;
    private BigDecimal lossRate;
    private Long operatorId;
    private String remark;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
