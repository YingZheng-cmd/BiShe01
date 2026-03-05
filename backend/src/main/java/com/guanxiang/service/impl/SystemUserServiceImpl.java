package com.guanxiang.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.guanxiang.entity.SystemUser;
import com.guanxiang.mapper.SystemUserMapper;
import com.guanxiang.service.SystemUserService;
import org.springframework.stereotype.Service;

@Service
public class SystemUserServiceImpl extends ServiceImpl<SystemUserMapper, SystemUser> implements SystemUserService {
}
