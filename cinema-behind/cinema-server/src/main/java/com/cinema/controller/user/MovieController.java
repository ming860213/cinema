package com.cinema.controller.user;


import com.cinema.dto.MovieDTO;
import com.cinema.result.Result;
import com.cinema.service.MovieService;
import com.cinema.vo.MovieVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("userMovieController")
@Api(tags = "用户端电影接口")
@Slf4j
@RequestMapping("/user/movie")
public class MovieController {
    @Autowired
    private MovieService movieService;


    /**
     * 查询上映中的电影
     * @return
     */
    @GetMapping("/list")
    @Cacheable(cacheNames = "movieCache",key = "movieDTO")
    @ApiOperation(value = "查询上映中的电影")
    public Result<List<MovieVO>>getMovieOnStatus(@RequestBody MovieDTO movieDTO){
        log.info("查询上映中的电影：{}",movieDTO);
        List<MovieVO> movieList = movieService.getMovieList(movieDTO);
        return Result.success(movieList);
    }

    /**
     * 查询电影详情
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @Cacheable(cacheNames = "movieCache",key = "id")
    @ApiOperation(value = "查询电影详情")
    public Result<MovieVO> getMovieVO(@PathVariable Long id) {
        log.info("查询电影详情：{}",id);
        MovieVO movieVO=movieService.getMovieVO(id);
        return Result.success(movieVO);
    }

}
