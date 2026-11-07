package com.cinema.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ScheduleListDTO {

    private Long movieId;

    private Long hallId;

    private LocalDate Date;
}
