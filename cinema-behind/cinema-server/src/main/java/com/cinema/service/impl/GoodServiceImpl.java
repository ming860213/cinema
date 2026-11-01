package com.cinema.service.impl;

import com.cinema.constant.MessageConstant;
import com.cinema.constant.StatusConstant;
import com.cinema.dto.GoodDTO;
import com.cinema.dto.GoodPageQueryDTO;
import com.cinema.entity.Good;
import com.cinema.entity.GoodFlavor;
import com.cinema.exception.DeletionNotAllowedException;
import com.cinema.mapper.GoodFlavorMapper;
import com.cinema.mapper.GoodMapper;
import com.cinema.mapper.SetmealMapper;
import com.cinema.result.PageResult;
import com.cinema.service.GoodService;
import com.cinema.vo.GoodVO;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class GoodServiceImpl implements GoodService {

    @Autowired
    private GoodMapper goodMapper;
    @Autowired
    private GoodFlavorMapper goodFlavorMapper;
    @Autowired
    private SetmealMapper setmealMapper;
    /**
     * 新增商品
     * @param goodDTO
     */
    @Transactional
    public void saveWithFlavors(GoodDTO goodDTO) {
        Good good = new Good();
        BeanUtils.copyProperties(goodDTO, good);
        goodMapper.save(good);//现在商品进入数据库拥有id
        Long goodId = good.getId();
        List<GoodFlavor> goodFlavors = goodDTO.getFlavors();
        if(goodFlavors!=null&&goodFlavors.size()>0){
            for(GoodFlavor flavor:goodFlavors){
                flavor.setGoodId(goodId);
            }
        }
        goodFlavorMapper.saveFlavors(goodFlavors);

    }

    /**
     * 通过id查询商品
     *
     * @param id
     * @return
     */
    public GoodVO getGoodByIdWithFlavors(Long id) {
        Good good=goodMapper.getGoodById(id);
        List<GoodFlavor> flavors =goodFlavorMapper.getByGoodId(id);
        GoodVO goodVO=new GoodVO();
        BeanUtils.copyProperties(good,goodVO);
        goodVO.setFlavors(flavors);
        return goodVO;
    }

    /**
     * 商品分页查询
     * @param goodPageQueryDTO
     * @return
     */
    public PageResult pageQuery(GoodPageQueryDTO goodPageQueryDTO) {
        PageHelper.startPage(goodPageQueryDTO.getPage(),goodPageQueryDTO.getPageSize());

        Page<GoodVO>page =goodMapper.pageQuery(goodPageQueryDTO);
        return new PageResult(page.getTotal(),page.getResult());
    }

    /**
     * 根据分类id查询商品
     * @param categoryId
     * @return
     */
    public List<Good> getByCategoryId(Long categoryId) {
        Good good=Good.builder()
                .categoryId(categoryId)
                .status(StatusConstant.ENABLE)
                .build();
        return goodMapper.getGoodByCategoryId(good);
    }

    /**
     * 修改商品
     * @param goodDTO
     */
    @Transactional
    public void updateWithFlavors(GoodDTO goodDTO) {
        Good good = new Good();
        BeanUtils.copyProperties(goodDTO, good);
        goodMapper.update(good);

        //口味修改
        List<Long>ids=new ArrayList<>();
        ids.add(good.getId());
        goodFlavorMapper.deleteBatchByGoodIds(ids);
        List<GoodFlavor> goodFlavors = goodDTO.getFlavors();
        if(goodFlavors!=null&&goodFlavors.size()>0){
          for(GoodFlavor flavor:goodFlavors){
              flavor.setGoodId(good.getId());
          }
            goodFlavorMapper.saveFlavors(goodFlavors);
        }

    }

    /**
     * 商品删除
     * @param goodIds
     */
    @Transactional
    public void deleteBatch(List<Long> goodIds) {
        //判断商品是否起售
        for(Long goodId:goodIds){
            if(goodMapper.getGoodById(goodId).getStatus()==StatusConstant.ENABLE){
                throw new DeletionNotAllowedException(MessageConstant.DELETE_ON_SALE);
            }
        }
        //判断商品是否与套餐关联
       List<Long>setmealIds=setmealMapper.getSetmealIdsByGoodIds(goodIds);
        if(setmealIds!=null&&setmealIds.size()>0){
            throw new DeletionNotAllowedException(MessageConstant.RELATE_SETMEAL);
        }
        goodMapper.deleteBatch(goodIds);
        goodFlavorMapper.deleteBatchByGoodIds(goodIds);
    }

    /**
     * 商品的起售或禁售
     * @param id
     */
    public void updateStatusByGoodId(Integer status, Long id) {
        Good good = Good.builder()
                .id(id)
                .status(status)
                .build();
        goodMapper.update(good);
    }

    /**
     * 条件查询商品和口味
     * @param categoryId
     * @return
     */
    public List<GoodVO> listWithCategoryId(Long categoryId) {
        Good good = Good.builder()
                .categoryId(categoryId)
                .build();
        List<Good>goodList=goodMapper.getGoodByCategoryId(good);
        List<GoodVO>goodVOList=new ArrayList<>();

        for(Good gd:goodList){
            GoodVO goodVO=new GoodVO();
            BeanUtils.copyProperties(gd,goodVO);
            List<GoodFlavor>flavors=goodFlavorMapper.getByGoodId(gd.getId());
            if(flavors!=null&&flavors.size()>0){
                goodVO.setFlavors(flavors);
            }
            goodVOList.add(goodVO);
        }
        return goodVOList;
    }

}
