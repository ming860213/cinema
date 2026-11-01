package com.cinema.controller.user;

import com.cinema.result.Result;
import com.cinema.service.SetmealService;
import com.cinema.vo.SetmealVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController("userSetmealController")
@RequestMapping("/user/setmeal")
@Api(tags = "套餐相关接口")
@Slf4j
public class SetmealController {
    @Autowired
    private SetmealService setmealService;

    @GetMapping("/list")
    @ApiOperation(value = "根据分类查询套餐")
    @Cacheable(cacheNames = "setmealCache",key="categoryId")
    public Result<List<SetmealVO>>getSetmealByCategoryId(Long categoryId){

        List<SetmealVO>setmealVOList=setmealService.listWithGoods(categoryId);
        return Result.success(setmealVOList);
    }
}
