package com.cinema.controller.admin;

import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("adminSeatController")
@RequestMapping("/admin/seat")
@Api(tags = "座位相关接口")
@Slf4j
public class SeatController {

}
