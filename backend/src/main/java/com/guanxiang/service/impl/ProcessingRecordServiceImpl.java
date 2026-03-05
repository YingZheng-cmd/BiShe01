package com.guanxiang.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.guanxiang.entity.ProcessingRecord;
import com.guanxiang.mapper.ProcessingRecordMapper;
import com.guanxiang.service.ProcessingRecordService;
import org.springframework.stereotype.Service;

@Service
public class ProcessingRecordServiceImpl extends ServiceImpl<ProcessingRecordMapper, ProcessingRecord> implements ProcessingRecordService {
}
