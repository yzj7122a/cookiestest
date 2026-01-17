package com.example.dao;

import com.example.model.Goods;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GoodsDaoTest2 {
    public static GoodsDao goodsDao = new GoodsDao();

    @Test
    void getGoodsList() {
    }

    @Test
    void getScrollGood() {
    }

    @Test
    void selectGoodsByTypeID() throws SQLException {
        List<Goods> goods = goodsDao.selectGoodsByTypeID(1, 1, 3);
        System.out.println(goods);
    }

    @Test
    void getCountOfGoodsByTypeID() {
    }

    @Test
    void selectGoodsbyRecommend() {
    }

    @Test
    void getRecommendCountOfGoodsByTypeID() {
    }

    @Test
    void getGoodsById() throws SQLException {
        Goods goodsById = goodsDao.getGoodsById(9);
        System.out.println(goodsById);
    }

    @Test
    void getSearchCount() {
    }

    @Test
    void selectSearchGoods() throws SQLException {
        List<Goods> goodsl = goodsDao.selectSearchGoods("草莓", 1, 4);
        System.out.println(goodsl);
    }

    @Test
    void isScroll() {
    }

    @Test
    void isHot() {
    }

    @Test
    void isNew() {
    }

    @Test
    void addRecommend() {
    }

    @Test
    void removeRecommend() {
    }

    @Test
    void insert() {
    }

    @Test
    void update() {
    }

    @Test
    void delete() {
    }
}