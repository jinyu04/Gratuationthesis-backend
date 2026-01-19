package com.report.graduationthesis_backend.controller;

import com.report.graduationthesis_backend.common.Result;
import com.report.graduationthesis_backend.mapper.GoodsMapper;
import com.report.graduationthesis_backend.service.GoodsService;
import com.report.graduationthesis_backend.entity.Goods;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

//商品控制层

@RestController
@RequestMapping("/goods")

public class GoodsController {
    @Autowired
    private GoodsService goodsService;

    //发布商品接口
    @PostMapping("/publish")
    public Result<?>publishGoods(@RequestBody Goods goods){
        return goodsService.publishGoods(goods);
    }
    //商品详情接口
    @GetMapping("detail/{id}")
    public Result<Goods> getGoodsDetails(@PathVariable Long id){
        return goodsService.getGoodsDetails(id);
    }

    //在售商品列表接口
    @GetMapping("onSale/list")
    public Result<List<Goods>> getOnSaleGoodsList(){
        return goodsService.getOnSaleGoodsList();
    }

    //修改商品状态接口
    @PutMapping("/update/status")
    public Result<?>updateGoodsStatus(@RequestBody Goods goods){
        return goodsService.updateGoodsStatus(goods);
    }

}
