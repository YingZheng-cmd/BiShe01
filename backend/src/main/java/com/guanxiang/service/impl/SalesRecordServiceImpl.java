package com.guanxiang.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.guanxiang.entity.SalesRecord;
import com.guanxiang.mapper.SalesRecordMapper;
import com.guanxiang.service.SalesRecordService;
import org.springframework.stereotype.Service;

@Service
public class SalesRecordServiceImpl extends ServiceImpl<SalesRecordMapper, SalesRecord> implements SalesRecordService {
}
