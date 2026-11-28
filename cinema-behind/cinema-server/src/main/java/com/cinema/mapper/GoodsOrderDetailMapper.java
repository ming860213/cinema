package com.cinema.mapper;

import com.cinema.entity.GoodsOrderDetail;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface GoodsOrderDetailMapper {

    /**
     * 批量插入订单明细
     * @param details
     */
    void insertBatch(@Param("details") List<GoodsOrderDetail> details);

    /**
     * 通过订单id查询明细
     * @param orderId
     * @return
     */
    List<GoodsOrderDetail> getByOrderId(Long orderId);

    /**
     * 通过订单id集合批量查询明细（列表页用）
     * @param orderIds
     * @return
     */
    List<GoodsOrderDetail> getByOrderIds(@Param("orderIds") List<Long> orderIds);
}
