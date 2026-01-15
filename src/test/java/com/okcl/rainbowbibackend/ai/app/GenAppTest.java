package com.okcl.rainbowbibackend.ai.app;

import com.alibaba.excel.EasyExcel;
import com.okcl.rainbowbibackend.listener.ExcelListener;
import com.okcl.rainbowbibackend.model.entity.Chart;
import com.okcl.rainbowbibackend.model.response.GenResult;
import com.okcl.rainbowbibackend.service.ChartService;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.ResourceUtils;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@SpringBootTest
class GenAppTest {
    @Resource
    private GenApp genApp;
    @Resource
    private ChartService chartService;

    @Test
    void doChat() {
        String uuid = UUID.randomUUID().toString();
        String chat = genApp.doChat("请写一个关于机器学习的代码", uuid);
        System.out.println(chat);
    }

    @Test
    void genResult() {
        String uuid = UUID.randomUUID().toString();
        File file = null;
        try {
            file = ResourceUtils.getFile("classpath:user_center_cs.xlsx");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        ExcelListener excelListener = new ExcelListener();
        EasyExcel.read(file, excelListener).sheet().headRowNumber(0).doRead();
        List<Map<Integer, String>> list = excelListener.getAllData();//获取内存所有数据
        StringBuilder stringBuilder = new StringBuilder();
        //获取表头
        LinkedHashMap<Integer, String> headerMap = (LinkedHashMap<Integer, String>) list.get(0);
        stringBuilder.append(StringUtils.join(headerMap.values(), ",")).append("\n");
        //读取数据
        for (int i = 1; i < list.size(); i++) {
            LinkedHashMap<Integer, String> dataMap = (LinkedHashMap<Integer, String>) list.get(i);
            stringBuilder.append(StringUtils.join(dataMap.values(), ",")).append("\n");
        }
        GenResult genResult = genApp.genResult(stringBuilder.toString(), uuid);
        System.out.println(genResult);
    }

    @Test
    void test1() {
        Chart chart = chartService.getById(3);
        Map<String, Object> genChart = chart.getGenChart();
        System.out.println(genChart);
    }
}