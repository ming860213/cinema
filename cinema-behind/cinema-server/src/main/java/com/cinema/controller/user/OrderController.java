package com.cinema.controller.user;

import com.cinema.dto.OrderDTO;
import com.cinema.dto.OrdersPaymentDTO;
import com.cinema.result.PageResult;
import com.cinema.result.Result;
import com.cinema.service.OrderService;
import com.cinema.vo.OrderPaymentVO;
import com.cinema.vo.OrderVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    /**
     * 订单支付
     * @param ordersPaymentDTO
     * @return
     * @throws Exception
     */
    @PutMapping("/payment")
    @ApiOperation(value = "订单支付")
    public Result<OrderPaymentVO> payment(@RequestBody OrdersPaymentDTO ordersPaymentDTO) throws Exception {
        log.info("订单支付：{}", ordersPaymentDTO);
        OrderPaymentVO orderPaymentVO = orderService.payment(ordersPaymentDTO);
        log.info("生成预支付交易单：{}", orderPaymentVO);
        orderService.paySuccess(ordersPaymentDTO.getOrderNumber());
        return Result.success(orderPaymentVO);
    }

    /**
     * 查看订单详情
     * @param id
     * @return
     */
    @GetMapping("/orderdetail/{id}")
    @ApiOperation(value = "查看订单详情")
    public Result<OrderVO> getOrderDetail(@PathVariable Long id) {
        OrderVO orderVO=orderService.getOrderDetail(id);
        return Result.success(orderVO);
    }

    /**
     * 用户取消订单
     * @param id
     * @return
     */
    @PutMapping("/cancel/{id}")
    @ApiOperation("取消订单")
    public Result cancelOrder(@PathVariable Long id){
        orderService.userCancelOrder(id);
        return Result.success();
    }

    /**
     * 历史订单查询
     * @param page
     * @return
     */
    @GetMapping("/historyOrders")
    @ApiOperation(value = "历史订单查询")
    public Result<PageResult> PageQuery(int page,int pageSize,Integer status) {
        log.info("历史订单查询：{}",page,pageSize,status);
        PageResult pageResult=orderService.page(page,pageSize,status);
        return Result.success(pageResult);
    }

}
