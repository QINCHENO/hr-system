package com.hrm.util;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.*;

/**
 * Excel操作工具类
 */
public class ExcelUtil {
    
    /**
     * 导出数据到Excel
     */
    public static <T> byte[] exportToExcel(List<T> dataList, String sheetName, 
                                         Map<String, String> columnMap) throws IOException {
        if (dataList == null || dataList.isEmpty()) {
            return new byte[0];
        }
        
        try (Workbook workbook = new XSSFWorkbook();
             ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            
            Sheet sheet = workbook.createSheet(sheetName);
            
            // 创建标题行
            Row headerRow = sheet.createRow(0);
            int colIndex = 0;
            List<String> fieldNames = new ArrayList<>();
            
            for (Map.Entry<String, String> entry : columnMap.entrySet()) {
                Cell cell = headerRow.createCell(colIndex++);
                cell.setCellValue(entry.getValue());
                fieldNames.add(entry.getKey());
            }
            
            // 创建数据行
            for (int i = 0; i < dataList.size(); i++) {
                Row row = sheet.createRow(i + 1);
                T item = dataList.get(i);
                
                for (int j = 0; j < fieldNames.size(); j++) {
                    Cell cell = row.createCell(j);
                    Object value = getFieldValue(item, fieldNames.get(j));
                    if (value != null) {
                        cell.setCellValue(value.toString());
                    }
                }
            }
            
            // 自动调整列宽
            for (int i = 0; i < fieldNames.size(); i++) {
                sheet.autoSizeColumn(i);
            }
            
            workbook.write(outputStream);
            return outputStream.toByteArray();
        }
    }
    
    /**
     * 从Excel导入数据
     */
    public static <T> List<T> importFromExcel(MultipartFile file, Class<T> clazz,
                                            Map<String, String> columnMap) throws Exception {
        List<T> resultList = new ArrayList<>();
        
        try (InputStream inputStream = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(inputStream)) {
            
            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rowIterator = sheet.iterator();
            
            // 跳过标题行
            if (rowIterator.hasNext()) {
                rowIterator.next();
            }
            
            while (rowIterator.hasNext()) {
                Row row = rowIterator.next();
                T item = clazz.newInstance();
                
                for (Map.Entry<String, String> entry : columnMap.entrySet()) {
                    String fieldName = entry.getKey();
                    int columnIndex = getColumnIndex(sheet, entry.getValue());
                    
                    if (columnIndex >= 0) {
                        Cell cell = row.getCell(columnIndex);
                        Object value = getCellValue(cell);
                        setFieldValue(item, fieldName, value);
                    }
                }
                
                resultList.add(item);
            }
        }
        
        return resultList;
    }
    
    /**
     * 导出员工档案到Excel
     */
    public static byte[] exportArchives(List<?> archives) throws IOException {
        Map<String, String> columnMap = new LinkedHashMap<>();
        columnMap.put("archiveId", "档案编号");
        columnMap.put("empName", "员工姓名");
        columnMap.put("gender", "性别");
        columnMap.put("idCard", "身份证号");
        columnMap.put("orgName", "所属机构");
        columnMap.put("postName", "职位");
        columnMap.put("titleName", "职称");
        columnMap.put("mobile", "手机号");
        columnMap.put("email", "邮箱");
        columnMap.put("education", "学历");
        columnMap.put("registTime", "登记时间");
        
        return exportToExcel(archives, "员工档案", columnMap);
    }
    
    /**
     * 导出薪酬发放单到Excel
     */
    public static byte[] exportSalaryPay(List<?> payDetails) throws IOException {
        Map<String, String> columnMap = new LinkedHashMap<>();
        columnMap.put("empName", "员工姓名");
        columnMap.put("idCard", "身份证号");
        columnMap.put("baseSalary", "基本工资");
        columnMap.put("performanceBonus", "绩效奖金");
        columnMap.put("trafficSubsidy", "交通补贴");
        columnMap.put("mealSubsidy", "餐费补贴");
        columnMap.put("pensionInsurance", "养老保险");
        columnMap.put("medicalInsurance", "医疗保险");
        columnMap.put("unemploymentInsurance", "失业保险");
        columnMap.put("housingFund", "住房公积金");
        columnMap.put("rewardAmount", "奖励金额");
        columnMap.put("deductAmount", "应扣金额");
        columnMap.put("attendanceDeduct", "考勤扣款");
        columnMap.put("actualPay", "实发金额");
        
        return exportToExcel(payDetails, "薪酬发放明细", columnMap);
    }
    
    private static Object getFieldValue(Object obj, String fieldName) {
        try {
            Field field = obj.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            return field.get(obj);
        } catch (Exception e) {
            return null;
        }
    }
    
    private static void setFieldValue(Object obj, String fieldName, Object value) {
        try {
            Field field = obj.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            
            // 类型转换
            if (value != null) {
                Class<?> fieldType = field.getType();
                if (fieldType == String.class) {
                    field.set(obj, value.toString());
                } else if (fieldType == Integer.class || fieldType == int.class) {
                    field.set(obj, Integer.parseInt(value.toString()));
                } else if (fieldType == Double.class || fieldType == double.class) {
                    field.set(obj, Double.parseDouble(value.toString()));
                } else if (fieldType == Date.class) {
                    field.set(obj, DateUtil.parseDateTime(value.toString()));
                }
            }
        } catch (Exception e) {
            // 忽略字段设置错误
        }
    }
    
    private static int getColumnIndex(Sheet sheet, String columnName) {
        Row headerRow = sheet.getRow(0);
        if (headerRow != null) {
            for (int i = 0; i < headerRow.getLastCellNum(); i++) {
                Cell cell = headerRow.getCell(i);
                if (cell != null && columnName.equals(cell.getStringCellValue())) {
                    return i;
                }
            }
        }
        return -1;
    }
    
    private static Object getCellValue(Cell cell) {
        if (cell == null) {
            return null;
        }
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue();
                }
                return cell.getNumericCellValue();
            case BOOLEAN:
                return cell.getBooleanCellValue();
            case FORMULA:
                return cell.getCellFormula();
            case BLANK:
                return "";
            default:
                return "";
        }
    }
}