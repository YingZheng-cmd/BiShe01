package com.guanxiang.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;
import lombok.Data;

@Data
@TableName("aquilaria_tree")
public class AquilariaTree {
    @TableId
    private Long id;
    private String treeCode;
    private String treeName;
    private String variety;
    private Integer growthCycleMonth;
    private String suitableEnvironment;
    private String remark;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
