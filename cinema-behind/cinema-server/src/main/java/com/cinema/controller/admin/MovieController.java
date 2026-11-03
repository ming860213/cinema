package com.cinema.controller.admin;

import com.cinema.dto.MovieDTO;
import com.cinema.dto.MoviePageQueryDTO;
import com.cinema.entity.Movie;
import com.cinema.result.PageResult;
import com.cinema.result.Result;
import com.cinema.service.MovieService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController("adminMovieController")
@RequestMapping("/admin/movie")
@Api(tags = "电影相关接口")
@Slf4j
public class MovieController {

    @Autowired
    private MovieService movieService;

    /**
     * 新增电影
     * @param movieDTO
     * @return
     */
    @PostMapping
    @ApiOperation(value = "新增电影")
    public Result saveMovie(@RequestBody MovieDTO movieDTO) {
        movieService.save(movieDTO);
        return Result.success();
    }

    /**
     * 分页查询电影
     * @param moviePageQueryDTO
     * @return
     */
    @GetMapping("/page")
    @ApiOperation(value = "分页查询电影")
    public Result<PageResult>pageQuery(MoviePageQueryDTO moviePageQueryDTO) {
        PageResult pageResult =movieService.page(moviePageQueryDTO);
        return Result.success(pageResult);
    }
}
