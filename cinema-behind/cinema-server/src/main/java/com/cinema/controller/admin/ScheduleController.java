package com.cinema.controller.admin;

import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController("adminScheduleController")
@RequestMapping("/admin/schedule")
@Slf4j
@Api("排片相关接口")
public class ScheduleController {
}
