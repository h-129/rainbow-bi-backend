package com.okcl.rainbowbibackend.utils;

import com.alibaba.excel.EasyExcel;
import com.okcl.rainbowbibackend.enums.ErrorCode;
import com.okcl.rainbowbibackend.exception.BusinessException;
import com.okcl.rainbowbibackend.listener.ExcelListener;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * excel工具类
 */
public class ExcelUtils {
    /**
     * excel转csv
     *
     * @param multipartFile excel文件
     * @return csv文件内容
     */
    public static String excelToCsv(MultipartFile multipartFile) {
        ExcelListener excelListener = new ExcelListener();
        try {
            EasyExcel.read(multipartFile.getInputStream(), excelListener).sheet().headRowNumber(0).doRead();
        } catch (IOException e) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "Excel文件读取错误");
        }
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
        return stringBuilder.toString();
    }
}
