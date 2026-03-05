package com.guanxiang.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("planting_batch")
public class PlantingBatch {
    @TableId
    private Long id;
    private String batchNo;
    private Long baseId;
    private Long treeId;
    private LocalDate plantingDate;
    private Integer quantity;
    private BigDecimal survivalRate;
    private String status;
    private String remark;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
