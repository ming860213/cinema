package com.cinema.controller.admin;

import com.cinema.dto.HallDTO;
import com.cinema.entity.Movie;
import com.cinema.result.Result;
import com.cinema.service.HallService;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("adminHallController")
@RequestMapping("/admin/hall")
@Api(tags = "影厅相关接口")
@Slf4j
public class HallController {
    @Autowired
    private HallService hallService;

    public Result insertHall(HallDTO hallDTO) {
        hallService.insertHall(hallDTO);
        return Result.success();
    }
}
