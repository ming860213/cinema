package com.cinema.controller.user;

import com.cinema.constant.MessageConstant;
import com.cinema.constant.StatusConstant;
import com.cinema.entity.Good;
import com.cinema.result.Result;
import com.cinema.service.GoodService;
import com.cinema.vo.GoodVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController("userGoodController")
@Api(tags = "商品相关接口")
@RequestMapping("/user/good")
@Slf4j
public class GoodController {
    @Autowired
    private GoodService goodService;
    @Autowired
    private RedisTemplate redisTemplate;


    @Cacheable(cacheNames ="goodCache",key ="#categoryId")
    @ApiOperation(value = "商品分类查询")
    @GetMapping("/list")
    public Result<List<GoodVO>>getGoodsBycategoryId(Long categoryId){
        List<GoodVO> goodVOList=goodService.listWithCategoryId(categoryId);
        return Result.success(goodVOList);
    }
}
