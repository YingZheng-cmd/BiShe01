package com.guanxiang.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.guanxiang.entity.DailyCareRecord;
import com.guanxiang.mapper.DailyCareRecordMapper;
import com.guanxiang.service.DailyCareRecordService;
import org.springframework.stereotype.Service;

@Service
public class DailyCareRecordServiceImpl extends ServiceImpl<DailyCareRecordMapper, DailyCareRecord> implements DailyCareRecordService {
}
