package com.guanxiang.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("pest_control_record")
public class PestControlRecord {
    @TableId
    private Long id;
    private Long batchId;
    private LocalDate recordDate;
    private String pestName;
    private String symptomDesc;
    private String controlMethod;
    private String drugUsed;
    private Long operatorId;
    private String resultDesc;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
