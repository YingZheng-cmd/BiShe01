package com.guanxiang.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.guanxiang.entity.PlantingBatch;
import com.guanxiang.mapper.PlantingBatchMapper;
import com.guanxiang.service.PlantingBatchService;
import org.springframework.stereotype.Service;

@Service
public class PlantingBatchServiceImpl extends ServiceImpl<PlantingBatchMapper, PlantingBatch> implements PlantingBatchService {
}
