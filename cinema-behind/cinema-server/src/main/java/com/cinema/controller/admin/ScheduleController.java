package com.cinema.controller.admin;

import com.cinema.dto.ScheduleDTO;
import com.cinema.dto.SchedulePageQueryDTO;
import com.cinema.entity.Schedule;
import com.cinema.result.PageResult;
import com.cinema.result.Result;
import com.cinema.service.ScheduleService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController("adminScheduleController")
@RequestMapping("/admin/schedule")
@Slf4j
@Api("排片相关接口")
public class ScheduleController {
    @Autowired
    private ScheduleService scheduleService;

    /**
     * 新增排片
     * @param scheduleDTO
     * @return
     */
    @PostMapping
    @ApiOperation(value = "新增排片")
    public Result insertSchedule(@RequestBody ScheduleDTO scheduleDTO){
        scheduleService.insert(scheduleDTO);
        return Result.success();
    }

    /**
     * 排片分页查询
     * @param schedulePageQueryDTO
     * @return
     */
    @GetMapping("/page")
    @ApiOperation(value = "排片分页查询")
    public Result<PageResult>pageQuery(@RequestBody SchedulePageQueryDTO schedulePageQueryDTO){
        PageResult pageResult =scheduleService.pageQuery(schedulePageQueryDTO);
        return Result.success(pageResult);
    }
}
