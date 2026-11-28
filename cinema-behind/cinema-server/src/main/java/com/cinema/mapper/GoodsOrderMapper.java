package com.cinema.mapper;

import com.cinema.dto.GoodsOrderPageQueryDTO;
import com.cinema.entity.GoodsOrder;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface GoodsOrderMapper {

    /**
     * 新增商品订单（回填主键）
     * @param goodsOrder
     */
    void save(GoodsOrder goodsOrder);

    /**
     * 通过id查询订单
     * @param id
     * @return
     */
    @Select("select * from goods_order where id = #{id}")
    GoodsOrder getById(Long id);

    /**
     * 通过订单号查询订单
     * @param number
     * @return
     */
    @Select("select * from goods_order where number = #{number}")
    GoodsOrder getByNumber(String number);

    /**
     * 更新订单（状态、支付、取消信息）
     * @param goodsOrder
     */
    void update(GoodsOrder goodsOrder);

    /**
     * 分页查询订单
     * @param goodsOrderPageQueryDTO
     * @return
     */
    Page<GoodsOrder> pageQuery(GoodsOrderPageQueryDTO goodsOrderPageQueryDTO);
}
