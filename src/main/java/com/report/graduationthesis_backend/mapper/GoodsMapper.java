package com.report.graduationthesis_backend.mapper;

import com.report.graduationthesis_backend.entity.Goods;
import org.springframework.stereotype.Repository;

import java.util.List;

//商品Mapper接口

@Repository
public interface GoodsMapper {
    //上架商品
    int insertGoods(Goods goods);

    //查询商品详情
    Goods selectGoodsById(long id);

    //在售商品列表
    List<Goods> selectAllOnSaleGoods();

    //修改商品状态
    int updateGoodsStatus(Goods goods);
}
