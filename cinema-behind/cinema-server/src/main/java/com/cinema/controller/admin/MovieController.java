package com.cinema.controller.admin;

import com.cinema.constant.StatusConstant;
import com.cinema.dto.MovieDTO;
import com.cinema.dto.MoviePageQueryDTO;
import com.cinema.entity.Movie;
import com.cinema.result.PageResult;
import com.cinema.result.Result;
import com.cinema.service.MovieService;
import com.cinema.vo.MovieVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
        log.info("新增电影：{}",movieDTO);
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
        log.info("分页查询：{}",moviePageQueryDTO);
        PageResult pageResult =movieService.page(moviePageQueryDTO);
        return Result.success(pageResult);
    }

    /**
     * 查询电影详情
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @ApiOperation(value = "查询电影详情")
    public Result<MovieVO> getMovieVO(@PathVariable Long id) {
        log.info("查询电影详情：{}",id);
        MovieVO movieVO=movieService.getMovieVO(id);
        return Result.success(movieVO);
    }

    /**
     * 修改电影
     * @param movieDTO
     * @return
     */
    @PutMapping
    @ApiOperation(value = "修改电影")
    public Result updateMovie(@RequestBody MovieDTO movieDTO) {
        log.info("修改电影:{}",movieDTO);
        movieService.update(movieDTO);
        return Result.success();
    }

    /**
     * 删除电影
     * @param ids
     * @return
     */
    @DeleteMapping
    @ApiOperation(value = "删除电影")
    public Result deleteMovie(List<Long> ids) {
        log.info("删除电影ids:{}",ids);
        movieService.deleteMovie(ids);
        return Result.success();
    }

    /**
     * 上映或下映电影
     * @param status
     * @param id
     * @return
     */
    @PostMapping("/status/{status}")
    @ApiOperation(value = "上映/下映电影")
    public Result startOrStop(@PathVariable Integer status,Long id) {
        log.info("上映或下映电影：{}",status);
        movieService.startOrStop(status,id);
        return Result.success();
    }

    /**
     * 查询上映中的影片
     * @param movieDTO
     * @return
     */
    @GetMapping("/list")
    @ApiOperation(value = "查询上映中的影片")
    public Result<List<MovieVO>> getMovieOnStatus(@RequestBody MovieDTO movieDTO) {
        log.info("查询上映中的电影：{}",movieDTO);
        List<MovieVO>movieVOList=movieService.getMovieList(movieDTO);
        return Result.success(movieVOList);
    }

    /**
     * 查询所有电影
     * @param movieDTO
     * @return
     */
    @GetMapping("/listAll")
    @ApiOperation(value = "查询所有电影")
    public Result<List<MovieVO>> getAllMovieOnStatus(@RequestBody MovieDTO movieDTO) {
        log.info("查询所有电影");
        List<MovieVO>movieVOList=movieService.getAllMovie(movieDTO);
        return Result.success(movieVOList);
    }
}
