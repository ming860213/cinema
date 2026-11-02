package com.cinema.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class MovieDTO {
    private Long id;

    private String name;

    private Long categoryId;

    private String image;

    private String description;

    private BigDecimal price;

    private String publishNumber;

    private String publishCompany;

    private LocalDateTime releaseTime;

    private Integer status;

}
