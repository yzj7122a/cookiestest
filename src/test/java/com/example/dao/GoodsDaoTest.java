package com.example.dao;

import com.example.model.Goods;
import com.example.service.GoodsService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.when;

class GoodsDaoTest {
    public static GoodsDao goodsDao = new GoodsDao();

    @Test
    void selectGoodsByTypeIDPage() throws SQLException { //查看货物id
        List<Goods> goods = goodsDao.selectGoodsByTypeID(1, 1, 3);
        System.out.println(goods);

    }

    @Test
    void selectSearchGoods() throws SQLException { //测试在搜索栏中输入商品
        List<Goods> goodsl = goodsDao.selectSearchGoods("草莓", 1, 4);
        System.out.println(goodsl);
    }

    @ParameterizedTest
    @ValueSource(ints = { 11, 12, 13 })
    void getGoodsByIdParam(int id) throws SQLException { //测试根据id查看货物详细信息
        System.out.println(goodsDao.getGoodsById(id));
    }


    @Test
    void selectGoodsByTypeID() throws SQLException { //测试根据id查看货物
        Goods goodsById = goodsDao.getGoodsById(9);
        System.out.println(goodsById);
    }

    GoodsDao goodsDao2 = spy(new GoodsDao());

    @InjectMocks
    GoodsService goodsService = new GoodsService();

    @Test
    void selectGoodsByTypeIDMDck() throws SQLException { //查看货物详细信息
        List mockResult  = new ArrayList<>();
        mockResult.add("1");
        when(goodsDao2.selectGoodsByTypeID(1,2,3));
        System.out.println(mockResult);
        System.out.println(goodsService.selectGoodsByTypeID(1,2,3));
        assertNotNull(goodsService);
    }

}