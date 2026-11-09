package com.cinema.mapper;

import com.cinema.annotation.AutoFill;
import com.cinema.dto.HallPageQueryDTO;
import com.cinema.entity.Hall;
import com.cinema.enumeration.OperationType;
import com.cinema.vo.HallVO;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface HallMapper {
    /**
     * 插入影厅
     * @param hall
     */
    @AutoFill(value = OperationType.INSERT)
    void insert(Hall hall);

    /**
     * 影厅分页查询
     * @param hallPageQueryDTO
     * @return
     */
    Page<HallVO> pageQuery(HallPageQueryDTO hallPageQueryDTO);

    /**
     * 获取影厅
     * @param id
     * @return
     */
    Hall getById(Long id);

    /**
     * 修改影厅
     * @param hall
     */
    @AutoFill(value = OperationType.UPDATE)
    void update(Hall hall);

    /**
     * 批量删除影厅
     * @param ids
     */
    void deleteBatch(List<Long> ids);

    /**
     * 查询启用影厅
     * @param hall
     * @return
     */
    List<HallVO> getAllHall(Hall hall);

    /**
     * 将传入的请求上锁
     *
     * @param hallId
     * @return
     */
    Hall lockById(Long hallId);

    /**
     * 根据id查询信息
     *
     * @param Id
     * @return
     */
    @Select("select * from hall where id=#{id}")
    Hall getByHallId(Long Id);

    /**
     * 列数加1
     * @param hallId
     */
    void increaseCol(Long hallId);
}
