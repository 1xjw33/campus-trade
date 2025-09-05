package com.campus.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.campus.entity.Goods;
import com.campus.service.GoodsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/goods")
@RequiredArgsConstructor
public class GoodsController {

    private final GoodsService goodsService;

    @GetMapping("/search")
    public Page<Goods> search(@RequestParam String keyword,
                              @RequestParam(defaultValue = "1") int current,
                              @RequestParam(defaultValue = "10") int size) {
        return goodsService.search(keyword, current, size);
    }

    @PostMapping("/publish")
    public void publish(@RequestBody Goods goods) {
        goodsService.publish(goods);
    }
}