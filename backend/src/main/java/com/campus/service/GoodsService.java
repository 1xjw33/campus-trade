package com.campus.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.campus.entity.Goods;
import com.campus.mapper.GoodsMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class GoodsService {

    private final GoodsMapper goodsMapper;
    private final RedisTemplate<String, Object> redisTemplate;

    public Page<Goods> search(String keyword, int current, int size) {
        String cacheKey = "search:" + keyword + ":" + current;
        Page<Goods> page = (Page<Goods>) redisTemplate.opsForValue().get(cacheKey);
        if (page == null) {
            page = goodsMapper.selectPage(new Page<>(current, size),
                    new QueryWrapper<Goods>().like("title", keyword)
                            .orderByDesc("create_time"));
            redisTemplate.opsForValue().set(cacheKey, page, 10, TimeUnit.MINUTES);
        }
        return page;
    }

    public void publish(Goods goods) {
        goods.setStatus(1);
        goods.setCreateTime(LocalDateTime.now());
        goodsMapper.insert(goods);
    }
}