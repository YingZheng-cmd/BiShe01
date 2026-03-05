package com.guanxiang.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("harvest_record")
public class HarvestRecord {
    @TableId
    private Long id;
    private Long batchId;
    private LocalDate harvestDate;
    private BigDecimal harvestQuantity;
    private String qualityGrade;
    private Long operatorId;
    private String remark;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
