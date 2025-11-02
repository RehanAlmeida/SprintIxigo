package com.parameter;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * ExcelReader - Utility class for reading Excel files
 * Supports XLSX format using Apache POI
 */
public class ExcelReader {
    
    private static Workbook workbook;
    private static Sheet sheet;
    
    /**
     * Load Excel file
     */
    public static void loadExcel(String filePath) {
        try {
            FileInputStream fis = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fis);
            System.out.println("✓ Excel file loaded: " + filePath);
        } catch (IOException e) {
            System.err.println("✗ Failed to load Excel file: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Select sheet by name
     */
    public static void selectSheet(String sheetName) {
        sheet = workbook.getSheet(sheetName);
        if (sheet == null) {
            throw new IllegalArgumentException("Sheet '" + sheetName + "' not found");
        }
        System.out.println("✓ Sheet selected: " + sheetName);
    }
    
    /**
     * Select sheet by index
     */
    public static void selectSheet(int sheetIndex) {
        sheet = workbook.getSheetAt(sheetIndex);
        System.out.println("✓ Sheet selected at index: " + sheetIndex);
    }
    
    /**
     * Read all data from sheet (for TestNG DataProvider)
     */
    public static Object[][] getSheetData() {
        if (sheet == null) {
            throw new IllegalStateException("No sheet selected");
        }
        
        int rowCount = sheet.getLastRowNum();
        int colCount = sheet.getRow(0).getLastCellNum();
        
        Object[][] data = new Object[rowCount][colCount];
        
        System.out.println("→ Reading data from sheet: " + rowCount + " rows, " + colCount + " columns");
        
        for (int i = 1; i <= rowCount; i++) {
            Row row = sheet.getRow(i);
            for (int j = 0; j < colCount; j++) {
                Cell cell = row.getCell(j);
                data[i-1][j] = getCellValue(cell);
            }
        }
        
        System.out.println("✓ Data read successfully");
        return data;
    }
    
    /**
     * Read data with headers
     */
    public static List<Object[]> getSheetDataWithHeaders() {
        List<Object[]> data = new ArrayList<>();
        
        Iterator<Row> rowIterator = sheet.iterator();
        
        // Skip header row
        if (rowIterator.hasNext()) {
            rowIterator.next();
        }
        
        while (rowIterator.hasNext()) {
            Row row = rowIterator.next();
            int colCount = row.getLastCellNum();
            Object[] rowData = new Object[colCount];
            
            for (int i = 0; i < colCount; i++) {
                Cell cell = row.getCell(i);
                rowData[i] = getCellValue(cell);
            }
            data.add(rowData);
        }
        
        return data;
    }
    
    /**
     * Get cell value based on cell type
     */
    private static Object getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue();
                } else {
                    // Return as string to avoid decimal issues
                    double numValue = cell.getNumericCellValue();
                    if (numValue == (long) numValue) {
                        return String.valueOf((long) numValue);
                    } else {
                        return String.valueOf(numValue);
                    }
                }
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
    
    /**
     * Get data by column name
     */
    public static String getCellDataByColumnName(int rowNum, String columnName) {
        Row headerRow = sheet.getRow(0);
        int colNum = -1;
        
        for (Cell cell : headerRow) {
            if (cell.getStringCellValue().trim().equalsIgnoreCase(columnName)) {
                colNum = cell.getColumnIndex();
                break;
            }
        }
        
        if (colNum == -1) {
            throw new IllegalArgumentException("Column '" + columnName + "' not found");
        }
        
        Row dataRow = sheet.getRow(rowNum);
        Cell cell = dataRow.getCell(colNum);
        return getCellValue(cell).toString();
    }
    
    /**
     * Get row count
     */
    public static int getRowCount() {
        return sheet.getLastRowNum();
    }
    
    /**
     * Get column count
     */
    public static int getColumnCount() {
        return sheet.getRow(0).getLastCellNum();
    }
    
    /**
     * Get specific row data
     */
    public static Object[] getRowData(int rowNum) {
        Row row = sheet.getRow(rowNum);
        int colCount = row.getLastCellNum();
        Object[] data = new Object[colCount];
        
        for (int i = 0; i < colCount; i++) {
            Cell cell = row.getCell(i);
            data[i] = getCellValue(cell);
        }
        
        return data;
    }
    
    /**
     * Close workbook
     */
    public static void closeExcel() {
        try {
            if (workbook != null) {
                workbook.close();
                System.out.println("✓ Excel file closed");
            }
        } catch (IOException e) {
            System.err.println("✗ Failed to close Excel file: " + e.getMessage());
        }
    }
}