package com.cinema.service.impl;

import com.cinema.constant.MessageConstant;
import com.cinema.constant.StatusConstant;
import com.cinema.context.BaseContext;
import com.cinema.dto.GoodsOrderDTO;
import com.cinema.dto.GoodsOrderPageQueryDTO;
import com.cinema.dto.OrdersPaymentDTO;
import com.cinema.entity.Good;
import com.cinema.entity.GoodsOrder;
import com.cinema.entity.GoodsOrderDetail;
import com.cinema.entity.Setmeal;
import com.cinema.exception.BaseException;
import com.cinema.exception.OrderBusinessException;
import com.cinema.mapper.GoodMapper;
import com.cinema.mapper.GoodsOrderDetailMapper;
import com.cinema.mapper.GoodsOrderMapper;
import com.cinema.mapper.SetmealMapper;
import com.cinema.result.PageResult;
import com.cinema.service.GoodsOrderService;
import com.cinema.utils.WeChatPayUtil;
import com.cinema.vo.GoodsOrderVO;
import com.cinema.vo.OrderPaymentVO;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

@Service
public class GoodsOrderServiceImpl implements GoodsOrderService {

    @Autowired
    private GoodsOrderMapper goodsOrderMapper;
    @Autowired
    private GoodsOrderDetailMapper goodsOrderDetailMapper;
    @Autowired
    private GoodMapper goodMapper;
    @Autowired
    private SetmealMapper setmealMapper;
    @Autowired
    private WeChatPayUtil weChatPayUtil;

    /**
     * 创建商品订单
     * 价格全部以数据库为准，避免前端篡改
     * @param goodsOrderDTO
     */
    @Transactional
    public GoodsOrderVO create(GoodsOrderDTO goodsOrderDTO) {
        Long userId = getCurrentUserId();
        List<GoodsOrderDetail> items = goodsOrderDTO.getItems();
        if (items == null || items.isEmpty()) {
            throw new BaseException(MessageConstant.GOODS_ORDER_ITEMS_EMPTY);
        }

        BigDecimal total = BigDecimal.ZERO;
        for (GoodsOrderDetail item : items) {
            if (item.getNumber() == null || item.getNumber() <= 0) {
                throw new BaseException(MessageConstant.GOODS_ORDER_NUMBER_ERROR);
            }
            if (item.getGoodId() != null) {
                // 商品
                Good good = goodMapper.getGoodById(item.getGoodId());
                if (good == null) {
                    throw new BaseException(MessageConstant.GOODS_NOT_FOUND);
                }
                if (!StatusConstant.ENABLE.equals(good.getStatus())) {
                    throw new BaseException(MessageConstant.GOODS_OFF_SALE);
                }
                item.setSetmealId(null);
                item.setName(good.getName());
                item.setImage(good.getImage());
                item.setPrice(good.getPrice());
            } else if (item.getSetmealId() != null) {
                // 套餐
                Setmeal setmeal = setmealMapper.getById(item.getSetmealId());
                if (setmeal == null) {
                    throw new BaseException(MessageConstant.SETMEAL_NOT_FOUND);
                }
                if (!StatusConstant.ENABLE.equals(setmeal.getStatus())) {
                    throw new BaseException(MessageConstant.SETMEAL_OFF_SALE);
                }
                item.setGoodId(null);
                item.setName(setmeal.getName());
                item.setImage(setmeal.getImage());
                item.setPrice(setmeal.getPrice());
            } else {
                throw new BaseException(MessageConstant.GOODS_ORDER_ITEM_INVALID);
            }
            BigDecimal lineAmount = item.getPrice().multiply(BigDecimal.valueOf(item.getNumber()));
            item.setAmount(lineAmount);
            total = total.add(lineAmount);
        }

        GoodsOrder goodsOrder = GoodsOrder.builder()
                .number(geneOrderNumber())
                .status(GoodsOrder.PENDING_PAYMENT)
                .userId(userId)
                .orderTime(LocalDateTime.now())
                .payMethod(goodsOrderDTO.getPayMethod())
                .payStatus(GoodsOrder.UN_PAID)
                .amount(total)
                .remark(goodsOrderDTO.getRemark())
                .build();
        goodsOrderMapper.save(goodsOrder);

        for (GoodsOrderDetail item : items) {
            item.setOrderId(goodsOrder.getId());
        }
        goodsOrderDetailMapper.insertBatch(items);

        return buildVO(goodsOrder, items);
    }

    /**
     * 订单支付
     * 与电影票订单保持一致：暂无商户资质，跳过微信预支付
     * @param ordersPaymentDTO
     */
    public OrderPaymentVO payment(OrdersPaymentDTO ordersPaymentDTO) {
        GoodsOrder goodsOrder = goodsOrderMapper.getByNumber(ordersPaymentDTO.getOrderNumber());
        if (goodsOrder == null) {
            throw new OrderBusinessException(MessageConstant.GOODS_ORDER_NOT_FOUND);
        }
        if (GoodsOrder.PAID.equals(goodsOrder.getStatus()) || GoodsOrder.PAY_SUCCESS.equals(goodsOrder.getPayStatus())) {
            throw new OrderBusinessException(MessageConstant.ORDER_PAYED);
        }
        return new OrderPaymentVO();
    }

    /**
     * 支付成功
     * @param orderNumber
     */
    public void paySuccess(String orderNumber) {
        GoodsOrder goodsOrder = goodsOrderMapper.getByNumber(orderNumber);
        if (goodsOrder == null) {
            throw new OrderBusinessException(MessageConstant.GOODS_ORDER_NOT_FOUND);
        }
        if (GoodsOrder.PAID.equals(goodsOrder.getStatus())) {
            return;
        }
        GoodsOrder update = GoodsOrder.builder()
                .id(goodsOrder.getId())
                .status(GoodsOrder.PAID)
                .payStatus(GoodsOrder.PAY_SUCCESS)
                .checkoutTime(LocalDateTime.now())
                .build();
        goodsOrderMapper.update(update);
    }

    /**
     * 查询订单详情
     * @param id
     * @return
     */
    public GoodsOrderVO getDetail(Long id) {
        GoodsOrder goodsOrder = goodsOrderMapper.getById(id);
        if (goodsOrder == null) {
            throw new OrderBusinessException(MessageConstant.GOODS_ORDER_NOT_FOUND);
        }
        if (!goodsOrder.getUserId().equals(getCurrentUserId())) {
            throw new OrderBusinessException(MessageConstant.GOODS_ORDER_NO_PERMISSION);
        }
        return buildVO(goodsOrder, goodsOrderDetailMapper.getByOrderId(id));
    }

    /**
     * 用户取消订单
     * @param id
     */
    @Transactional
    public void cancel(Long id) {
        GoodsOrder goodsOrder = goodsOrderMapper.getById(id);
        if (goodsOrder == null) {
            throw new OrderBusinessException(MessageConstant.GOODS_ORDER_NOT_FOUND);
        }
        if (!goodsOrder.getUserId().equals(getCurrentUserId())) {
            throw new OrderBusinessException(MessageConstant.GOODS_ORDER_NO_PERMISSION);
        }
        if (!GoodsOrder.PENDING_PAYMENT.equals(goodsOrder.getStatus())
                && !GoodsOrder.PAID.equals(goodsOrder.getStatus())) {
            throw new OrderBusinessException(MessageConstant.GOODS_ORDER_STATUS_ERROR);
        }

        Integer newStatus = GoodsOrder.CANCELLED;
        Integer newPayStatus = GoodsOrder.UN_PAID;
        if (GoodsOrder.PAID.equals(goodsOrder.getStatus())) {
            try {
                //微信退款
                weChatPayUtil.refund(
                        goodsOrder.getNumber(),
                        goodsOrder.getNumber(),
                        goodsOrder.getAmount(),
                        goodsOrder.getAmount()
                );
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            newStatus = GoodsOrder.REFUNDED;
            newPayStatus = GoodsOrder.PAY_REFUND;
        }

        GoodsOrder update = GoodsOrder.builder()
                .id(id)
                .status(newStatus)
                .payStatus(newPayStatus)
                .cancelReason("用户取消")
                .cancelTime(LocalDateTime.now())
                .build();
        goodsOrderMapper.update(update);
    }

    /**
     * 用户订单分页查询
     * @param page
     * @param pageSize
     * @param status
     * @return
     */
    public PageResult page(int page, int pageSize, Integer status) {
        GoodsOrderPageQueryDTO queryDTO = new GoodsOrderPageQueryDTO();
        queryDTO.setPage(page);
        queryDTO.setPageSize(pageSize);
        queryDTO.setStatus(status);
        queryDTO.setUserId(getCurrentUserId());
        return doPage(queryDTO);
    }

    /**
     * 管理端订单分页查询
     * @param goodsOrderPageQueryDTO
     * @return
     */
    public PageResult adminPage(GoodsOrderPageQueryDTO goodsOrderPageQueryDTO) {
        return doPage(goodsOrderPageQueryDTO);
    }

    /**
     * 管理端更新订单状态：3 已完成 / 6 已取消
     * @param id
     * @param status
     */
    public void updateStatus(Long id, Integer status) {
        GoodsOrder goodsOrder = goodsOrderMapper.getById(id);
        if (goodsOrder == null) {
            throw new OrderBusinessException(MessageConstant.GOODS_ORDER_NOT_FOUND);
        }
        if (!GoodsOrder.FINISHED.equals(status) && !GoodsOrder.CANCELLED.equals(status)) {
            throw new OrderBusinessException(MessageConstant.GOODS_ORDER_STATUS_ERROR);
        }
        GoodsOrder update = GoodsOrder.builder()
                .id(id)
                .status(status)
                .build();
        if (GoodsOrder.CANCELLED.equals(status)) {
            update.setCancelReason("管理端取消");
            update.setCancelTime(LocalDateTime.now());
        }
        goodsOrderMapper.update(update);
    }

    /**
     * 分页查询并组装明细
     * @param queryDTO
     * @return
     */
    private PageResult doPage(GoodsOrderPageQueryDTO queryDTO) {
        PageHelper.startPage(queryDTO.getPage(), queryDTO.getPageSize());
        Page<GoodsOrder> page = goodsOrderMapper.pageQuery(queryDTO);

        List<GoodsOrder> orders = page.getResult();
        List<Long> orderIds = new ArrayList<>();
        for (GoodsOrder order : orders) {
            orderIds.add(order.getId());
        }

        //一次查出当前页所有明细，避免逐单查询
        Map<Long, List<GoodsOrderDetail>> detailMap = new HashMap<>();
        if (!orderIds.isEmpty()) {
            List<GoodsOrderDetail> details = goodsOrderDetailMapper.getByOrderIds(orderIds);
            for (GoodsOrderDetail detail : details) {
                List<GoodsOrderDetail> list = detailMap.get(detail.getOrderId());
                if (list == null) {
                    list = new ArrayList<>();
                    detailMap.put(detail.getOrderId(), list);
                }
                list.add(detail);
            }
        }

        List<GoodsOrderVO> records = new ArrayList<>();
        for (GoodsOrder order : orders) {
            GoodsOrderVO vo = new GoodsOrderVO();
            BeanUtils.copyProperties(order, vo);
            List<GoodsOrderDetail> details = detailMap.get(order.getId());
            vo.setDetails(details == null ? new ArrayList<>() : details);
            records.add(vo);
        }
        return new PageResult(page.getTotal(), records);
    }

    /**
     * 订单实体转 VO
     * @param goodsOrder
     * @param details
     * @return
     */
    private GoodsOrderVO buildVO(GoodsOrder goodsOrder, List<GoodsOrderDetail> details) {
        GoodsOrderVO vo = new GoodsOrderVO();
        BeanUtils.copyProperties(goodsOrder, vo);
        vo.setDetails(details);
        return vo;
    }

    /**
     * 获取当前登录用户id
     * @return
     */
    private Long getCurrentUserId() {
        Long userId = BaseContext.getCurrentId();
        if (userId == null) {
            throw new BaseException(MessageConstant.USER_NOT_LOGIN);
        }
        return userId;
    }

    //时间戳生成订单号
    private String geneOrderNumber() {
        return "G" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
                + String.format("%04d", new Random().nextInt(10000));
    }
}
