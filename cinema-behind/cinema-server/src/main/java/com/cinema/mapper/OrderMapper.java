package com.cinema.mapper;

import com.cinema.annotation.AutoFill;
import com.cinema.entity.Orders;
import com.cinema.enumeration.OperationType;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrderMapper {

    /**
     * 新增订单
     * @param orders
     */
    @AutoFill(OperationType.INSERT)
    void save(Orders orders);
}
