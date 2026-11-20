package com.cinema.controller.user;

import com.cinema.dto.OrderDTO;
import com.cinema.result.Result;
import com.cinema.service.OrderService;
import com.cinema.vo.OrderVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("userOrderController")
@RequestMapping("/user/order")
@Api("用户端订单接口")
@Slf4j
public class OrderController {
    @Autowired
    private OrderService orderService;

    /**
     * 创建订单
     * @param orderDTO
     * @return
     */
    @PostMapping
    @ApiOperation(value = "创建订单")
    public Result<OrderVO> createOrder(@RequestBody OrderDTO orderDTO){
        log.info("创建订单：{}",orderDTO);
        orderService.createOrder(orderDTO);
        return Result.success();
    }

}
