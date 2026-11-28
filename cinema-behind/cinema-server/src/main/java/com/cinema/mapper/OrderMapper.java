package com.cinema.mapper;

import com.cinema.annotation.AutoFill;
import com.cinema.dto.OrdersPageQueryDTO;
import com.cinema.entity.Orders;
import com.cinema.enumeration.OperationType;
import com.cinema.vo.OrderVO;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface OrderMapper {

    /**
     * 新增订单
     * @param orders
     */
    @AutoFill(OperationType.INSERT)
    void save(Orders orders);

    /**
     * 通过订单号搜索订单
     * @param orderNumber
     * @return
     */
    @Select("select * from orders where number=#{orderNumber}")
    Orders getByOrderNumber(String orderNumber);

    /**
     * 更新订单
     * @param orders
     */
    @AutoFill(OperationType.UPDATE)
    void update(Orders orders);

    /**
     * 通过id查询订单
     * @param id
     * @return
     */
    @Select("select * from orders where id=#{id}")
    Orders getById(Long id);

    /**
     * 查询订单
     * @param ordersPageQueryDTO
     * @return
     */
    Page<OrderVO> page(OrdersPageQueryDTO ordersPageQueryDTO);
}
