package com.cinema.controller.user;

import com.cinema.dto.ScheduleSeatDTO;
import com.cinema.result.Result;
import com.cinema.service.ScheduleSeatService;
import com.cinema.vo.ScheduleSeatVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController("userScheduleSeatController")
@RequestMapping("/user/schedule-seat")
@Api(tags = "用户端-场次座位接口")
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
     * 锁定座位（用户确认选座）
     * @param scheduleSeatDTO
     * @return 锁定超时时间
     */
    @PostMapping("/lock")
    @ApiOperation(value = "锁定座位")
    public Result<LocalDateTime> lock(@RequestBody ScheduleSeatDTO scheduleSeatDTO) {
        log.info("锁定座位：{}", scheduleSeatDTO);
        LocalDateTime lockExpireTime = scheduleSeatService.lock(scheduleSeatDTO);
        return Result.success(lockExpireTime);
    }

    /**
     * 释放座位（取消选座 / 取消订单）
     * @param scheduleSeatDTO
     * @return
     */
    @PostMapping("/release")
    @ApiOperation(value = "释放座位")
    public Result release(@RequestBody ScheduleSeatDTO scheduleSeatDTO) {
        log.info("释放座位：{}", scheduleSeatDTO);
        scheduleSeatService.release(scheduleSeatDTO);
        return Result.success();
    }
}
