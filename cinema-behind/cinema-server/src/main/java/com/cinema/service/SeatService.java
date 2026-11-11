package com.cinema.service;

import com.cinema.dto.HallDTO;
import com.cinema.dto.SeatDTO;
import com.cinema.dto.SeatPageQueryDTO;
import com.cinema.result.PageResult;
import com.cinema.vo.SeatVO;

import java.util.List;

public interface SeatService {

    /**
     * 新增座位
     * @param seatDTO
     */
    void save(SeatDTO seatDTO);

    /**
     * 座位分页查询
     * @param seatPageQueryDTO
     * @return
     */
    PageResult pageQuery(SeatPageQueryDTO seatPageQueryDTO);

    /**
     * 按影厅查询座位
     * @param hallId
     * @return
     */
    List<SeatVO> list(Long hallId);

    /**
     * 查询座位详情
     * @param id
     * @return
     */
    SeatVO getSeatById(Long id);

    /**
     * 修改座位
     * @param seatDTO
     */
    void update(SeatDTO seatDTO);

    /**
     * 批量生成座位
     * @param seatDTO
     */
    void generateBatch(HallDTO seatDTO);

    /**
     * 批量删除座位
     * @param ids
     */
    void deleteBatch(List<Long> ids);

    /**
     * 启用/停用座位
     * @param status
     * @param id
     */
    void startOrStop(Integer status, Long id);
}
