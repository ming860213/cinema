package com.cinema.controller.user;

import com.cinema.dto.GoodsOrderDTO;
import com.cinema.dto.OrdersPaymentDTO;
import com.cinema.result.PageResult;
import com.cinema.result.Result;
import com.cinema.service.GoodsOrderService;
import com.cinema.vo.GoodsOrderVO;
import com.cinema.vo.OrderPaymentVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController("userGoodsOrderController")
@RequestMapping("/user/goodsOrder")
@Api(tags = "用户端商品订单接口")
@Slf4j
public class GoodsOrderController {

    @Autowired
    private GoodsOrderService goodsOrderService;

    /**
     * 创建商品订单
     * @param goodsOrderDTO
     * @return
     */
    @PostMapping
    @ApiOperation(value = "创建商品订单")
    public Result<GoodsOrderVO> create(@RequestBody GoodsOrderDTO goodsOrderDTO) {
        log.info("创建商品订单：{}", goodsOrderDTO);
        GoodsOrderVO goodsOrderVO = goodsOrderService.create(goodsOrderDTO);
        return Result.success(goodsOrderVO);
    }

    /**
     * 商品订单支付
     * @param ordersPaymentDTO
     * @return
     */
    @PutMapping("/payment")
    @ApiOperation(value = "商品订单支付")
    public Result<OrderPaymentVO> payment(@RequestBody OrdersPaymentDTO ordersPaymentDTO) {
        log.info("商品订单支付：{}", ordersPaymentDTO);
        OrderPaymentVO orderPaymentVO = goodsOrderService.payment(ordersPaymentDTO);
        goodsOrderService.paySuccess(ordersPaymentDTO.getOrderNumber());
        return Result.success(orderPaymentVO);
    }

    /**
     * 查看商品订单详情
     * @param id
     * @return
     */
    @GetMapping("/detail/{id}")
    @ApiOperation(value = "查看商品订单详情")
    public Result<GoodsOrderVO> getDetail(@PathVariable Long id) {
        return Result.success(goodsOrderService.getDetail(id));
    }

    /**
     * 用户取消商品订单
     * @param id
     * @return
     */
    @PutMapping("/cancel/{id}")
    @ApiOperation(value = "取消商品订单")
    public Result cancel(@PathVariable Long id) {
        goodsOrderService.cancel(id);
        return Result.success();
    }

    /**
     * 商品订单历史查询
     * @param page
     * @param pageSize
     * @param status
     * @return
     */
    @GetMapping("/historyOrders")
    @ApiOperation(value = "商品订单历史查询")
    public Result<PageResult> pageQuery(int page, int pageSize, Integer status) {
        log.info("商品订单历史查询：{}，{}，{}", page, pageSize, status);
        return Result.success(goodsOrderService.page(page, pageSize, status));
    }
}
