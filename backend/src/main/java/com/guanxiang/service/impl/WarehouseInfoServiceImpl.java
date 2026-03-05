package com.guanxiang.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.guanxiang.entity.WarehouseInfo;
import com.guanxiang.mapper.WarehouseInfoMapper;
import com.guanxiang.service.WarehouseInfoService;
import org.springframework.stereotype.Service;

@Service
public class WarehouseInfoServiceImpl extends ServiceImpl<WarehouseInfoMapper, WarehouseInfo> implements WarehouseInfoService {
}
