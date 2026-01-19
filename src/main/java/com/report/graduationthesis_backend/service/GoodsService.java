package com.report.graduationthesis_backend.service;

import com.report.graduationthesis_backend.entity.Goods;
import com.report.graduationthesis_backend.common.Result;
import java.util.List;

//商品服务层接口

public interface GoodsService {
    //发布商品
    Result<?> publishGoods(Goods goods);
    //查询商品详情
    Result<Goods> getGoodsDetails(Long id);
    //查询在售商品列表
    Result<List<Goods>> getOnSaleGoodsList();
    //修改商品状态
    Result<?> updateGoodsStatus(Goods goods);
}
