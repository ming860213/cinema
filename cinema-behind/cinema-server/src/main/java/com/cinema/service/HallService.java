package com.cinema.service;

import com.cinema.dto.HallDTO;
import com.cinema.dto.HallPageQueryDTO;
import com.cinema.result.PageResult;
import com.cinema.vo.HallVO;

import java.util.List;

public interface HallService {
    /**
     * 新增影厅
     * @param hallDTO
     */
    void insertHall(HallDTO hallDTO);

    /**
     * 影厅分页查询
     * @param hallPageQueryDTO
     * @return
     */
    PageResult pageQuery(HallPageQueryDTO hallPageQueryDTO);

    /**
     * 查询影厅详情
     * @param id
     * @return
     */
    HallVO getHallVO(Long id);

    /**
     * 修改影厅
     * @param hallDTO
     */
    void update(HallDTO hallDTO);

    /**
     * 批量删除影厅
     * @param ids
     */
    void deleteHalls(List<Long> ids);

    /**
     * 启用或停用影厅
     * @param status
     * @param id
     */
    void startOrStopHall(Integer status, Long id);

    /**
     * 查询启用影厅列表
     * @return
     */
    List<HallVO> list(Integer type);
}
