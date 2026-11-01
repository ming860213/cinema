package com.cinema.service;

import com.cinema.dto.SetmealDTO;
import com.cinema.dto.SetmealPageQueryDTO;
import com.cinema.result.PageResult;
import com.cinema.vo.GoodItemVO;
import com.cinema.vo.SetmealVO;

import java.util.List;

public interface SetmealService {

    /**
     * 新增套餐
     * @param setmealDTO
     */
    void save(SetmealDTO setmealDTO);


    /**
     * 套餐分页查询
     * @param setmealPageQueryDTO
     * @return
     */
    PageResult page(SetmealPageQueryDTO setmealPageQueryDTO);

    /**
     * 根据id查询套餐
     * @param id
     */
    SetmealVO getByIdWithGood(Long id);

    /**
     * 批量删除套餐
     * @param ids
     */
    void delete(List<Long> ids);

    /**
     * 套餐起售或停售
     * @param status
     * @param id
     */
    void startOrStop(Integer status, Long id);

    /**
     * 修改套餐
     * @param setmealDTO
     */
    void update(SetmealDTO setmealDTO);

    /**
     * 条件查询套餐和商品
     * @param categoryId
     * @return
     */
    List<SetmealVO> listWithGoods(Long categoryId);

    /**
     * 根据套餐id查询包含的菜品
     *
     * @param id
     * @return
     */
    List<GoodItemVO> checkGood(Long id);
}
