package com.cinema.controller.admin;

import com.cinema.dto.ScheduleSeatDTO;
import com.cinema.result.Result;
import com.cinema.service.ScheduleSeatService;
import com.cinema.vo.ScheduleSeatVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("adminScheduleSeatController")
@RequestMapping("/admin/schedule-seat")
@Api(tags = "管理端-场次座位接口")
@Slf4j
public class ScheduleSeatController {

    @Autowired
    private ScheduleSeatService scheduleSeatService;

    /**
     * 查询场次座位图
     * @param scheduleId 场次id
     * @return
     */
    @GetMapping("/list/{scheduleId}")
    @ApiOperation(value = "查询场次座位图")
    public Result<List<ScheduleSeatVO>> list(@PathVariable Long scheduleId) {
        log.info("查询场次座位图：{}", scheduleId);
        List<ScheduleSeatVO> seats = scheduleSeatService.listByScheduleId(scheduleId);
        return Result.success(seats);
    }

    /**
     * 按订单标记座位已售（支付成功 / 后台手动修复）
     * @param scheduleSeatDTO 只需传 orderId
     * @return
     */
    @PostMapping("/sold")
    @ApiOperation(value = "标记已售")
    public Result markSold(@RequestBody ScheduleSeatDTO scheduleSeatDTO) {
        log.info("标记已售：{}", scheduleSeatDTO.getOrderId());
        scheduleSeatService.markSold(scheduleSeatDTO.getOrderId());
        return Result.success();
    }
}
