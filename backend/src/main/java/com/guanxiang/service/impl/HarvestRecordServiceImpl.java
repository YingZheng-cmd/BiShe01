package com.guanxiang.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.guanxiang.entity.HarvestRecord;
import com.guanxiang.mapper.HarvestRecordMapper;
import com.guanxiang.service.HarvestRecordService;
import org.springframework.stereotype.Service;

@Service
public class HarvestRecordServiceImpl extends ServiceImpl<HarvestRecordMapper, HarvestRecord> implements HarvestRecordService {
}
