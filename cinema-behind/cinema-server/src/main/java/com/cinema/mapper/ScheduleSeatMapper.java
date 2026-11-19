package com.cinema.mapper;

import com.cinema.entity.Schedule;
import com.cinema.entity.Seat;
import com.cinema.vo.ScheduleSeatVO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface ScheduleSeatMapper {

    /**
     * 按影厅生成场次座位库存（排片创建时调用）
     * @param scheduleId 场次id
     * @param hallId 影厅id
     */
    void insertByHallId(@Param("scheduleId") Long scheduleId, @Param("hallId") Long hallId);

    /**
     * 查询场次座位图
     * @param scheduleId 场次id
     * @return 场次座位列表
     */
    List<ScheduleSeatVO> listByScheduleId(Long scheduleId);

    /**
     * 锁定单个座位（仅空闲可锁，影响行数为 1 表示锁定成功）
     * @param scheduleId 场次id
     * @param seatId 座位id
     * @param orderId 订单id
     * @param lockExpireTime 锁定超时时间
     * @return 影响行数
     */
    int lockSeat(@Param("scheduleId") Long scheduleId,
                 @Param("seatId") Long seatId,
                 @Param("orderId") Long orderId,
                 @Param("lockExpireTime") LocalDateTime lockExpireTime);

    /**
     * 按订单释放锁定的座位（取消订单或支付超时）
     * @param orderId 订单id
     * @return 影响行数
     */
    int releaseByOrderId(Long orderId);

    /**
     * 取消选座：释放未关联订单的预锁定座位
     * @param scheduleId 场次id
     * @param seatIds 座位id集合
     * @return 影响行数
     */
    int releaseByScheduleAndSeats(@Param("scheduleId") Long scheduleId, @Param("seatIds") List<Long> seatIds);

    /**
     * 按订单将锁定座位标记为已售（支付成功）
     * @param orderId 订单id
     * @return 影响行数
     */
    int markSoldByOrderId(Long orderId);

    /**
     * 释放所有已超时未支付的锁定座位
     * @return 影响行数
     */
    int releaseExpired();

    /**
     * 计算所有已售出的场次
     * @param schedule
     * @return
     */
    int countSold(Schedule schedule);

    /**
     * 删除排片座位
     * @param scheduleId
     */
    @Delete("delete from schedule_seat where schedule_id=#{scheduleId}")
    void delete(Long scheduleId);

    /**
     * 查询是否产生有效订单
     * @param scheduleIds
     * @return
     */
    int ifSold(List<Long> scheduleIds);

    /**
     * 批量删除
     * @param ids
     */
    void deleteBatch( List<Long> ids);

    /**
     * 批量删除
     * @param seatIds
     */
    void deleteBatchBySeatIds(List<Long> seatIds);

    /**
     * 查询未来场次是否已售出
     * @param hallId
     * @return
     */
    int countSoldByHallFuture(Long hallId);

    /**
     * 释放所有未来场次座位
     * @param hallId
     */
    void releaseByHallFuture(Long hallId);

    /**
     * 查找后来排片座位是否售出
     * @param seatId
     * @return
     */
    int countBySeatIdFuture(Long seatId);

    /**
     * 为未来排片增加座位
     * @param id
     * @param insertList
     */
    void insertFutureBySeats(Long id, List<Seat> insertList,Long userId);

    /**
     * 查询座位ids是否在未来场次卖出
     * @param ids
     * @return
     */
    int countBySeatIdsFuture(List<Long> ids);

    /**
     * 通过座位id和场次id查询是否售出
     * @param seatIds
     * @param scheduleId
     * @return
     */
    Integer countIfNotSoldBySeatIds(List<Long> seatIds, Long scheduleId);
}
