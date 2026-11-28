package com.cinema.controller.admin;

import com.cinema.dto.GoodsOrderPageQueryDTO;
import com.cinema.result.PageResult;
import com.cinema.result.Result;
import com.cinema.service.GoodsOrderService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController("adminGoodsOrderController")
@RequestMapping("/admin/goodsOrder")
@Api(tags = "管理端商品订单接口")
@Slf4j
public class GoodsOrderController {

    @Autowired
    private GoodsOrderService goodsOrderService;

    /**
     * 商品订单分页查询
     * @param goodsOrderPageQueryDTO
     * @return
     */
    @GetMapping("/page")
    @ApiOperation(value = "商品订单分页查询")
    public Result<PageResult> page(GoodsOrderPageQueryDTO goodsOrderPageQueryDTO) {
        log.info("商品订单分页查询：{}", goodsOrderPageQueryDTO);
        return Result.success(goodsOrderService.adminPage(goodsOrderPageQueryDTO));
    }

    /**
     * 更新商品订单状态：3 已完成 / 6 已取消
     * @param status
     * @param id
     * @return
     */
    @PutMapping("/status/{status}")
    @ApiOperation(value = "更新商品订单状态")
    public Result updateStatus(@PathVariable Integer status, Long id) {
        log.info("更新商品订单状态：id={}，status={}", id, status);
        goodsOrderService.updateStatus(id, status);
        return Result.success();
    }
}
