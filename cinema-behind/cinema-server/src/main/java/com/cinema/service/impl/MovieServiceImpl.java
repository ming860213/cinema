package com.cinema.service.impl;

import com.cinema.constant.MessageConstant;
import com.cinema.constant.StatusConstant;
import com.cinema.dto.MovieDTO;
import com.cinema.dto.MoviePageQueryDTO;
import com.cinema.entity.Movie;
import com.cinema.exception.BaseException;
import com.cinema.exception.MovieNotFoundException;
import com.cinema.mapper.MovieMapper;
import com.cinema.mapper.ScheduleMapper;
import com.cinema.result.PageResult;
import com.cinema.service.MovieService;
import com.cinema.service.ScheduleService;
import com.cinema.vo.MovieVO;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class MovieServiceImpl implements MovieService {
    @Autowired
    private MovieMapper movieMapper;
    @Autowired
    private ScheduleMapper scheduleMapper;

    /**
     * 新增电影
     * @param movieDTO
     */

    public void save(MovieDTO movieDTO) {
        Movie movie = new Movie();
        BeanUtils.copyProperties(movieDTO, movie);
        movieMapper.save(movie);
    }

    /**
     * 电影分页查询
     * @param moviePageQueryDTO
     * @return
     */
    public PageResult page(MoviePageQueryDTO moviePageQueryDTO) {
        PageHelper.startPage(moviePageQueryDTO.getPage(),moviePageQueryDTO.getPageSize());
        Page<MovieVO>page=movieMapper.pageQuery(moviePageQueryDTO);
        return new PageResult(page.getTotal(),page.getResult());
    }

    /**
     * 查询电影详情
     * @param id
     * @return
     */
    public MovieVO getMovieVO(Long id) {
        MovieVO movieVO=movieMapper.getMovieVOById(id);
        if(movieVO==null){
            throw new MovieNotFoundException(MessageConstant.MOVIE_NOT_FOUND);
        }
        return movieVO;
    }

    /**
     * 修改电影
     * @param movieDTO
     */
    @Transactional
    public void update(MovieDTO movieDTO) {
        Movie movie = new Movie();
        BeanUtils.copyProperties(movieDTO, movie);
        if(movieDTO.getStatus().equals(StatusConstant.DISABLE)){
            scheduleMapper.setStatusDisable(movie);
        }
        movieMapper.update(movie);
    }

    /**
     * 删除电影
     * @param ids
     */
    public void deleteMovie(List<Long> ids) {
         //scheduleMaooer搜索，有则抛异常，无就删
        int count=scheduleMapper.countMovie(ids);
        if(count>0){
            throw new BaseException(MessageConstant.MOVIE_ON_SCHEDULE);
        }
        movieMapper.deleteBatch(ids);
    }

    /**
     * 上映或下映电影
     * @param status
     * @param id
     */
    @Transactional
    public void startOrStop(Integer status, Long id) {
        Movie beforeMovie=movieMapper.getMovieById(id);
        Movie movie=Movie.builder()
                .status(status)
                .id(id)
                .build();
        if(beforeMovie==null){
            throw new MovieNotFoundException(MessageConstant.MOVIE_NOT_FOUND);
        }
        movieMapper.update(movie);
        if(movie.getStatus()==StatusConstant.DISABLE){
            // schedule表中后面排片的场次全部取消
            scheduleMapper.setStatusDisable(movie);
        }
    }

    /**
     * 查询上映中的电影
     * @param movieDTO
     * @return
     */
    public List<MovieVO> getMovieList(MovieDTO movieDTO) {
        Movie movie = Movie.builder()
                .status(StatusConstant.ENABLE)
                .build();
        if(movieDTO.getCategoryId()!=null){
            movie.setCategoryId(movieDTO.getCategoryId());
        }
        //传movie对象查数据库
        List<MovieVO>movieVOList=movieMapper.getMovieVOList(movie);
        if(movieVOList==null){
            throw new MovieNotFoundException(MessageConstant.MOVIE_NOT_ON_REALSE);
        }
        return movieVOList;
    }

    /**
     * 查询所有电影
     * @param movieDTO
     * @return
     */
    public List<MovieVO> getAllMovie(MovieDTO movieDTO) {
        List<MovieVO>movieVOList=movieMapper.getAllMovieVO();
        if(movieVOList==null){
            throw new MovieNotFoundException(MessageConstant.MOVIE_NOT_FOUND);
        }
        return movieVOList;
    }


}
