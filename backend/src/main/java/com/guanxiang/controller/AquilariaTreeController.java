package com.guanxiang.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.guanxiang.common.ApiResponse;
import com.guanxiang.entity.AquilariaTree;
import com.guanxiang.service.AquilariaTreeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/aquilaria-tree")
public class AquilariaTreeController {
    private final AquilariaTreeService service;

    @GetMapping("/page")
    public ApiResponse<IPage<AquilariaTree>> page(@RequestParam(defaultValue = "1") long pageNum,
                                         @RequestParam(defaultValue = "10") long pageSize) {
        return ApiResponse.success(service.page(new Page<>(pageNum, pageSize)));
    }

    @GetMapping("/{id}")
    public ApiResponse<AquilariaTree> getById(@PathVariable Long id) {
        return ApiResponse.success(service.getById(id));
    }

    @PostMapping
    public ApiResponse<Void> create(@RequestBody AquilariaTree entity) {
        service.save(entity);
        return ApiResponse.success();
    }

    @PutMapping("/{id}")
    public ApiResponse<Void> update(@PathVariable Long id, @RequestBody AquilariaTree entity) {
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
