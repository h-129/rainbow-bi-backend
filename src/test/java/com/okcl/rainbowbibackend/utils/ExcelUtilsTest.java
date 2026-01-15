package com.okcl.rainbowbibackend.utils;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.okcl.rainbowbibackend.listener.ExcelListener;
import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Test;
import org.springframework.util.ResourceUtils;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

class ExcelUtilsTest {

    @Test
    void excelToCsv1() {
        File file = null;
        try {
            file = ResourceUtils.getFile("classpath:user_center_cs.xlsx");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        List<Map<Integer, String>> listMap = EasyExcel.read(file).
                excelType(ExcelTypeEnum.XLSX)
                .sheet()
                .headRowNumber(0)
                .doReadSync();
        System.out.println(listMap);
        ExcelListener excelListener = new ExcelListener();
        EasyExcel.read(file, excelListener).sheet().headRowNumber(0).doRead();
        System.out.println(excelListener.getAllData());
    }

    @Test
    void excelToCsv2() {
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
        System.out.println(stringBuilder);
    }
}