package com.cinema.controller.admin;

import com.cinema.dto.HallDTO;
import com.cinema.dto.HallPageQueryDTO;
import com.cinema.entity.Hall;
import com.cinema.entity.Movie;
import com.cinema.result.PageResult;
import com.cinema.result.Result;
import com.cinema.service.HallService;
import com.cinema.vo.HallVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("adminHallController")
@RequestMapping("/admin/hall")
@Api(tags = "影厅相关接口")
@Slf4j
public class HallController {
    @Autowired
    private HallService hallService;

    /**
     * 新增影厅
     * @param hallDTO
     * @return
     */
    @PostMapping
    @ApiOperation(value = "新增影厅")
    public Result insertHall(HallDTO hallDTO) {
        log.info("新增影厅:{}",hallDTO);
        hallService.insertHall(hallDTO);
        return Result.success();
    }

    /**
     * 影厅分页查询
     * @param hallPageQueryDTO
     * @return
     */
    @GetMapping("/page")
    @ApiOperation(value = "影厅分页查询")
    public Result<PageResult>pageQuery(@RequestBody HallPageQueryDTO hallPageQueryDTO){
        log.info("影厅分页查询：{}",hallPageQueryDTO);
        PageResult pageResult = hallService.pageQuery(hallPageQueryDTO);
        return Result.success(pageResult);
    }


    /**
     * 查询影厅详情
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @ApiOperation(value = "查询影厅详情")
    public Result<HallVO>getHallVO(@PathVariable Long id){
        HallVO hallVO=hallService.getHallVO(id);
        return Result.success(hallVO);
    }

    /**
     * 修改影厅
     * @param hallDTO
     * @return
     */
    @PutMapping
    @ApiOperation(value = "修改影厅")
    public Result updateHall(@RequestBody HallDTO hallDTO){
        hallService.update(hallDTO);
        return Result.success();
    }

    /**
     * 批量删除影厅
     * @param ids
     * @return
     */
    @DeleteMapping
    @ApiOperation(value = "批量删除影厅")
    public Result deleteHalls(@RequestParam List<Long> ids){
        hallService.deleteHalls(ids);
        return Result.success();
    }

    /**
     * 启用或停用影厅
     * @param status
     * @param id
     * @return
     */
    @PostMapping("/status/{status}")
    @ApiOperation(value = "启用或停用影厅")
    public Result startOrStopHall(@PathVariable Integer status,Long id){
        hallService.startOrStopHall(status,id);
        return Result.success();
    }

    /**
     * 查询启用影厅列表
     * @return
     */
    @GetMapping("/list")
    @ApiOperation(value = "查询启用影厅")
    public Result<List<HallVO>> list(Integer type) {
        List<HallVO> hallVOList = hallService.list(type);
        return Result.success(hallVOList);
    }
}
