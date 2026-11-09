package com.cinema.controller.admin;

import com.cinema.dto.SeatDTO;
import com.cinema.result.Result;
import com.cinema.service.SeatService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    public Result save(SeatDTO seatDTO) {
        seatService.save(seatDTO);
        return Result.success();
    }
}
