package com.guanxiang.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("planting_base")
public class PlantingBase {
    @TableId
    private Long id;
    private String baseName;
    private String location;
    private BigDecimal areaSize;
    private String managerName;
    private String managerPhone;
    private String soilType;
    private String remark;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
