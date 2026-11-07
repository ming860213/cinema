package com.cinema.controller.admin;

import com.cinema.dto.ScheduleDTO;
import com.cinema.dto.ScheduleListDTO;
import com.cinema.dto.SchedulePageQueryDTO;
import com.cinema.entity.Schedule;
import com.cinema.mapper.ScheduleMapper;
import com.cinema.result.PageResult;
import com.cinema.result.Result;
import com.cinema.service.ScheduleService;
import com.cinema.vo.ScheduleVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController("adminScheduleController")
@RequestMapping("/admin/schedule")
@Slf4j
@Api("排片相关接口")
public class ScheduleController {
    @Autowired
    private ScheduleService scheduleService;
    @Autowired
    private ScheduleMapper scheduleMapper;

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

    /**
     * 查询排片详情
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @ApiOperation(value = "查询排片详情")
    public Result<ScheduleVO> scheduleDetail(@PathVariable Long id){
        ScheduleVO scheduleVO=scheduleService.scheduleDetail(id);
        return Result.success(scheduleVO);
    }

    /**
     * 修改排片
     * @param scheduleDTO
     * @return
     */
    @PutMapping
    @ApiOperation(value = "修改排片")
    public Result updateSchedule(@RequestBody ScheduleDTO scheduleDTO){
        scheduleService.update(scheduleDTO);
        return Result.success();
    }

    /**
     * 删除排片
     * @param ids
     * @return
     */
    @DeleteMapping
    @ApiOperation(value = "删除排片")
    public Result deleteSchedule(List<Long> ids){
        scheduleService.delete(ids);
        return Result.success();
    }

    /**
     * 取消或恢复排片
     * @param status
     * @param id
     * @return
     */
    @ApiOperation(value = "取消或恢复排片")
    @PostMapping("/status/{status}")
    public Result startOrStopSchedule(@PathVariable Integer status,Long id){
        scheduleService.startOrStop(status,id);
        return Result.success();
    }

    /**
     * 按条件查询排片
     * @param scheduleListDTO
     * @return
     */
    @GetMapping("/list")
    @ApiOperation(value = "按条件查询排片")
    public Result<List<ScheduleVO>> listSchedule(@RequestBody ScheduleListDTO scheduleListDTO){
        List<ScheduleVO>scheduleVOList=scheduleService.list(scheduleListDTO);
        return Result.success(scheduleVOList);
    }
}
