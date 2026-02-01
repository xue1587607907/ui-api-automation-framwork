package com.guiji.utils;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import com.guiji.constants.Constant;
import com.guiji.entity.CaseInfo;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

/**
 * @description:
 * @author: Jodie
 * @time: 2025/1/5
 */

@Slf4j
public class ExcelUtils {

    public static List<CaseInfo> readAllData(String filePath, int sheetNum){
        File file = new File(filePath);
        ImportParams importParams = new ImportParams();
        importParams.setStartRows(sheetNum-1);
        return ExcelImportUtil.importExcel(file,CaseInfo.class, importParams);

    }

    public static List<CaseInfo> readSpecialData(String filePath, int sheetNum, int startRow, int readRows){
        File file = new File(filePath);
        ImportParams importParams = new ImportParams();
        importParams.setStartRows(sheetNum-1);
        importParams.setStartRows(startRow-1);
        importParams.setReadRows(readRows);
        return ExcelImportUtil.importExcel(file,CaseInfo.class, importParams);
    }

    public static void writeListToExcel(List<CaseInfo>list ,String excelTitle, String sheetName, String outputFilePath){
        Workbook workbook = null;
        FileOutputStream fos = null;

        try {
            ExportParams exportParams = new ExportParams(excelTitle, sheetName);
            workbook = ExcelExportUtil.exportExcel(exportParams, CaseInfo.class, list);
            fos = new FileOutputStream(outputFilePath);
            workbook.write(fos);
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                assert fos != null;
                fos.close();
            } catch (IOException e) {
                e.printStackTrace();
            }try{
                workbook.close();
            }catch (IOException e){
                e.printStackTrace();
            }
        }
    }
}
