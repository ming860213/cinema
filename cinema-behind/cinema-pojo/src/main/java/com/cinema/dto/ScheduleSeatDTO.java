package com.cinema.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 场次选座请求参数
 */
@Data
public class ScheduleSeatDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    //场次id
    private Long scheduleId;

    //选中的座位id集合
    private List<Long> seatIds;

    //订单id（释放座位、标记已售时传入；取消选座时不传）
    private String orderNum;
}
