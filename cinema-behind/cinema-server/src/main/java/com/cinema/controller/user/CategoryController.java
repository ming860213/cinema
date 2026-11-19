package com.cinema.controller.user;


import com.cinema.entity.Category;
import com.cinema.result.Result;
import com.cinema.service.CategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController("userCategoryController")
@RequestMapping("/user/category")
@Api(tags = "用户分类接口")
@Slf4j
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    /**
     * 根据类型条件查询
     * @param type
     * @return
     */
    @GetMapping("/list")
    @Cacheable(cacheNames = "categoryCache", key = "type")
    @ApiOperation(value = "分类条件查询")
    public Result<List<Category>> list(Integer type){
        log.info("进行分类条件查询：{}",type);
        List<Category> categoryList = categoryService.list(type);
        return Result.success(categoryList);
    }
}
