package com.cinema.controller.admin;

import com.cinema.dto.HallDTO;
import com.cinema.dto.SeatDTO;
import com.cinema.dto.SeatPageQueryDTO;
import com.cinema.result.PageResult;
import com.cinema.result.Result;
import com.cinema.service.SeatService;
import com.cinema.vo.SeatVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("adminSeatController")
@RequestMapping("/admin/seat")
@Api(tags = "座位相关接口")
@Slf4j
public class SeatController {
    @Autowired
    private SeatService seatService;

    /**
     * 新增座位
     * @param seatDTO
     * @return
     */
    @PostMapping
    @ApiOperation(value = "新增座位")
    public Result save(@RequestBody SeatDTO seatDTO) {
        log.info("新增座位：{}",seatDTO);
        seatService.save(seatDTO);
        return Result.success();
    }

    /**
     * 座位分页查询
     * @param seatPageQueryDTO
     * @return
     */
    @GetMapping("/page")
    @ApiOperation(value = "座位分页查询")
    public Result<PageResult>pageQuery(@RequestBody SeatPageQueryDTO seatPageQueryDTO) {
        log.info("座位分页查询：{}",seatPageQueryDTO);
        PageResult pageResult = seatService.pageQuery(seatPageQueryDTO);
        return Result.success(pageResult);
    }

    /**
     * 按影厅查询座位
     * @param hallId
     * @return
     */
    @GetMapping("/list")
    @ApiOperation(value = "按影厅查询座位")
    public Result<List<SeatVO>>list(Long hallId){
        List<SeatVO>seatVOList=seatService.list(hallId);
        return Result.success();
    }

    /**
     * 查询座位详情
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @ApiOperation(value = "查询座位详情")
    public Result<SeatVO>getSeatById(@PathVariable Long id){
        SeatVO seatVO=seatService.getSeatById(id);
        return Result.success();
    }

    /**
     * 修改座位
     * @param seatDTO
     * @return
     */
    @PutMapping
    @ApiOperation(value = "修改座位")
    public Result update(@RequestBody SeatDTO seatDTO){
        seatService.update(seatDTO);
        return Result.success();
    }

    /**
     * 批量生成座位
     * @param hallDTO
     * @return
     */
    @PutMapping("/generate")
    @ApiOperation(value = "批量生成座位")
    public Result generateBatch(@RequestBody HallDTO hallDTO){
       seatService.generateBatch(hallDTO);
       return Result.success();
    }

    /**
     * 批量删除座位
     * @param ids
     * @return
     */
    @DeleteMapping
    @ApiOperation(value = "批量删除座位")
    public Result deleteBatch( List<Long> ids){
        seatService.deleteBatch(ids);
        return Result.success();
    }

    /**
     * 启用/停用座位
     * @param status
     * @param id
     * @return
     */
    @PostMapping("/status/{status}")
    @ApiOperation(value = "启用/停用座位")
    public Result startOrStop(@PathVariable Integer status, Long id){
        log.info("座位修改状态为：{}",status==1? "启用":"停用");
        seatService.startOrStop(status,id);
        return Result.success();
    }
}
