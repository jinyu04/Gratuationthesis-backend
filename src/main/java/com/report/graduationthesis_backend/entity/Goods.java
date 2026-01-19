package com.report.graduationthesis_backend.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.util.Date;

//商品实体类

@Data
public class Goods {
        private Long id;            //商品id（主键，自增）
        private String goodsName;   //商品名称
        private String goodsDesc;   //商品详细描述
        private BigDecimal price;   //二手售价（保留两位小数）
        private BigDecimal originalPrice;//商品原价（可选）
        private String goodsImg;    //商品图片
        private String category;    //商品分类
        private Long userId;        //发布用户id
        private Integer status;     //商品状态（1：在售，2：售出，0：已下架）
        private Date createTime;    //发布时间（数据库自动填充）
        private Date updateTime;    //更新时间（数据同步商品状态更新时间）
}
