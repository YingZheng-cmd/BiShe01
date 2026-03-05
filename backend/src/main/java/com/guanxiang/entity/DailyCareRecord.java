package com.guanxiang.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("daily_care_record")
public class DailyCareRecord {
    @TableId
    private Long id;
    private Long batchId;
    private LocalDate careDate;
    private String careType;
    private String materialUsed;
    private Long operatorId;
    private String effectEvaluation;
    private String remark;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
