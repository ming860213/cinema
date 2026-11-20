package com.cinema.mapper;

import com.cinema.annotation.AutoFill;
import com.cinema.dto.SeatPageQueryDTO;
import com.cinema.entity.Seat;
import com.cinema.enumeration.OperationType;
import com.cinema.vo.SeatVO;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SeatMapper {

    /**
     * 批量插入座位
     * @param seats
     */
    void insertBatch(@Param("seats") List<Seat> seats);

    /**
     * 根据影厅id删除座位
     * @param hallIds
     */
    void deleteByHallIds(List<Long>hallIds);

    /**
     * 获取座位id
     * @param hallIds
     * @return
     */
    List<Long> getIdsByHallIds(List<Long> hallIds);

    /**
     * 根据影厅id删除座位
     * @param hallId
     */
    void deleteByHallId(@Param("hallId") Long hallId);

    /**
     * 根据影厅id查询座位
     *
     * @param hallId
     * @return
     */
    @Select("select * from seat where hall_id=#{hallId}")
    List<Seat> getByHallId(Long hallId);

    /**
     * 移动座位
     * @param hallId
     * @param colNum
     * @param rowNum
     */
    void shiftSeat(Long hallId, Integer colNum, Integer rowNum);

    /**
     * 插入座位
     * @param seat
     */
    @AutoFill(OperationType.INSERT)
    void insert(Seat seat);

    /**
     * 重算座位名
     * @param hallId
     * @param rowNum
     */
    void refreshSeatName(Long hallId, Integer rowNum);

    /**
     * 分页查询
     * @param seatPageQueryDTO
     * @return
     */
    Page<SeatVO> pageQuery(SeatPageQueryDTO seatPageQueryDTO);

    /**
     * 通过影厅查询座位
     * @param hallId
     * @return
     */
    List<SeatVO> list(Long hallId);

    /**
     * 查询座位详情
     * @param id
     * @return
     */
    Seat getById(Long id);

    /**
     * 查询VO
     * @param id
     * @return
     */
    SeatVO getVOById(Long id);

    /**
     * 查找是否存在座位
     * @param seat
     */
    int ifExist(Seat seat);

    /**
     * 修改座位
     * @param seat
     */
    @AutoFill(OperationType.INSERT)
    void update(Seat seat);

    /**
     * 批量删除
     * @param ids
     */
    void deleteBatch(List<Long> ids);

    /**
     * 获取座位名
     * @param seatIds
     * @return
     */
    List<String> getSeatNamesByIds(List<Long> seatIds);
}
