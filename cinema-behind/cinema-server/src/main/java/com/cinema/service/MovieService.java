package com.cinema.service;

import com.cinema.dto.MovieDTO;

public interface MovieService {

    /**
     * 新增电影
     * @param movieDTO
     */
    void save(MovieDTO movieDTO);
}
