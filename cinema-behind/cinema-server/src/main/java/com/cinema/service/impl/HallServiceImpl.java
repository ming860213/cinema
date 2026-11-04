package com.cinema.service.impl;

import com.cinema.dto.HallDTO;
import com.cinema.entity.Hall;
import com.cinema.mapper.HallMapper;
import com.cinema.service.HallService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HallServiceImpl implements HallService {
    @Autowired
    private HallMapper hallMapper;
    /**
     * 新增影厅
     * @param hallDTO
     */
    public void insertHall(HallDTO hallDTO) {
        Hall hall = new Hall();
        BeanUtils.copyProperties(hallDTO, hall);
        HallMapper.insert(hall);
        //TODO座位表生成
    }
}
