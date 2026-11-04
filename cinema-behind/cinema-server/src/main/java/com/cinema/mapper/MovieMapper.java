package com.cinema.mapper;

import com.cinema.annotation.AutoFill;
import com.cinema.dto.MoviePageQueryDTO;
import com.cinema.entity.Movie;
import com.cinema.enumeration.OperationType;
import com.cinema.vo.MovieVO;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface MovieMapper {
    /**
     * 新增电影
     * @param movie
     */
    @AutoFill(OperationType.INSERT)
    void save(Movie movie);

    /**
     * 电影分类查询
     * @param moviePageQueryDTO
     * @return
     */
    Page<MovieVO> pageQuery(MoviePageQueryDTO moviePageQueryDTO);

    /**
     * 查询电影详情
     * @param id
     * @return
     */
    MovieVO getMovieVOById(Long id);

    /**
     * 修改电影
     * @param movie
     */
    @AutoFill(OperationType.UPDATE)
    void update(Movie movie);

    /**
     * 删除电影
     * @param ids
     */
    void deleteBatch(List<Long> ids);

    /**
     * 通过id查询电影
     * @param id
     * @return
     */
    @Select("select * from movie where id=#{id}")
    Movie getMovieById(Long id);

    /**
     * 查询上映中电影
     * @param movie
     * @return
     */
    List<MovieVO> getMovieVOList(Movie movie);

    /**
     * 搜索所有电影
     * @return
     */
    //索引注解
    @MapKey("id")
    @Select("select * from movie")
    List<MovieVO> getAllMovieVO();
}
