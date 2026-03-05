package com.guanxiang.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.guanxiang.entity.PestControlRecord;
import com.guanxiang.mapper.PestControlRecordMapper;
import com.guanxiang.service.PestControlRecordService;
import org.springframework.stereotype.Service;

@Service
public class PestControlRecordServiceImpl extends ServiceImpl<PestControlRecordMapper, PestControlRecord> implements PestControlRecordService {
}
