package com.guanxiang.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.guanxiang.common.ApiResponse;
import com.guanxiang.entity.SystemUser;
import com.guanxiang.service.SystemUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/system-user")
public class SystemUserController {
    private final SystemUserService service;

    @GetMapping("/page")
    public ApiResponse<IPage<SystemUser>> page(@RequestParam(defaultValue = "1") long pageNum,
                                         @RequestParam(defaultValue = "10") long pageSize) {
        return ApiResponse.success(service.page(new Page<>(pageNum, pageSize)));
    }

    @GetMapping("/{id}")
    public ApiResponse<SystemUser> getById(@PathVariable Long id) {
        return ApiResponse.success(service.getById(id));
    }

    @PostMapping
    public ApiResponse<Void> create(@RequestBody SystemUser entity) {
        service.save(entity);
        return ApiResponse.success();
    }

    @PutMapping("/{id}")
    public ApiResponse<Void> update(@PathVariable Long id, @RequestBody SystemUser entity) {
        entity.setId(id);
        service.updateById(entity);
        return ApiResponse.success();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        service.removeById(id);
        return ApiResponse.success();
    }
}
