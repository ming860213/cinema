package com.cinema.vo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class MovieVO implements Serializable {
    private Long id;

    private String name;

    private Long categoryId;

    private String categoryName;

    private String image;

    private String description;

    private BigDecimal price;

    private Integer status;

    private LocalDateTime updateTime;
}
