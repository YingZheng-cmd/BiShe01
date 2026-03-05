package com.guanxiang.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.guanxiang.common.ApiResponse;
import com.guanxiang.entity.SalesRecord;
import com.guanxiang.service.SalesRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/sales-record")
public class SalesRecordController {
    private final SalesRecordService service;

    @GetMapping("/page")
    public ApiResponse<IPage<SalesRecord>> page(@RequestParam(defaultValue = "1") long pageNum,
                                         @RequestParam(defaultValue = "10") long pageSize) {
        return ApiResponse.success(service.page(new Page<>(pageNum, pageSize)));
    }

    @GetMapping("/{id}")
    public ApiResponse<SalesRecord> getById(@PathVariable Long id) {
        return ApiResponse.success(service.getById(id));
    }

    @PostMapping
    public ApiResponse<Void> create(@RequestBody SalesRecord entity) {
        service.save(entity);
        return ApiResponse.success();
    }

    @PutMapping("/{id}")
    public ApiResponse<Void> update(@PathVariable Long id, @RequestBody SalesRecord entity) {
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
