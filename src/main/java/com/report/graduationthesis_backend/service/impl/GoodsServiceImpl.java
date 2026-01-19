package com.report.graduationthesis_backend.service.impl;

import com.report.graduationthesis_backend.common.Result;
import com.report.graduationthesis_backend.entity.Goods;
import com.report.graduationthesis_backend.mapper.GoodsMapper;
import com.report.graduationthesis_backend.service.GoodsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

//商品服务层实现层

@Service
public class GoodsServiceImpl implements GoodsService {
    //注入GoodsMapper操作数据库
    @Autowired
    private GoodsMapper goodsMapper;

    @Override
    public Result<?> publishGoods(Goods goods){
        //后续完善：参数校验、调用Mapper.insertGoods
        try{
            int result = goodsMapper.insertGoods(goods);
            return result>0?Result.success():Result.fail("商品发布失败");
        }catch (Exception e){
            return Result.fail("商品发布异常："+e.getMessage());
        }
    }
    @Override
    public Result<Goods> getGoodsDetails(Long id){
        //后续完善：参数校验
        Goods goods=goodsMapper.selectGoodsById(id);
        return goods!=null?Result.success(goods):Result.fail("商品不存在");
    }
    @Override
    public Result<List<Goods>> getOnSaleGoodsList(){
        List<Goods> goodsList=goodsMapper.selectAllOnSaleGoods();
        return Result.success(goodsList);
    }
    @Override
    public Result<?>updateGoodsStatus(Goods goods){
        //后续完善：参数校验
        try{
            int result=goodsMapper.updateGoodsStatus(goods);
            return result>0?Result.success():Result.fail("商品状态修改失败");
        }catch (Exception e){
            return Result.fail("商品状态修改异常");
        }
    }
}
