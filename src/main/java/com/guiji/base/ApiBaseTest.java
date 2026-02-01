package com.guiji.base;

import com.guiji.constants.Constant;
import com.guiji.entity.CaseInfo;
import com.guiji.utils.DateUtils;
import com.guiji.utils.JsonUtils;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.xssf.usermodel.*;
import org.testng.Assert;
import org.testng.annotations.BeforeSuite;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @description:
 * @author: Jodie
 * @time: 2025/1/5
 */

@Slf4j
public class ApiBaseTest {

    public static Map<String, Object> globalEnv = new HashMap<>();

    public String testResultOutputPath;

    @BeforeSuite
    public void before() {
        RestAssured.baseURI = Constant.BASE_URL;
        testResultOutputPath = copyFileToDirectory(Constant.DATA_PATH);
    }

    @SneakyThrows
    public String copyFileToDirectory(String srcPath) {
        File srcFile = new File(srcPath);
        String descPath = Constant.BASE_PATH + File.separator + "TestResult/"
                + DateUtils.getCurrentDataTime() + ".xlsx";
        File descFile = new File(descPath);
        FileUtils.copyFile(srcFile, descFile);
        return descPath;
    }

    public String regexReplace(String orgStr) {
        if (orgStr != null) {
            Pattern pattern = Pattern.compile("\\{\\{(.*?)\\}\\}");
            Matcher matcher = pattern.matcher(orgStr);
            while (matcher.find()) {
                String allFindStr = matcher.group(0);
                String innerStr = matcher.group(1);
                Object replaceStr = globalEnv.get(innerStr);
                orgStr = orgStr.replace(allFindStr, replaceStr.toString());
            }
        }
        return orgStr;
    }

    public CaseInfo paramsReplace(CaseInfo caseInfo) {
        String reqHeader = caseInfo.getReqHeader();
        caseInfo.setReqHeader(regexReplace(reqHeader));
        String url = caseInfo.getUrl();
        caseInfo.setUrl(regexReplace(url));
        String params = caseInfo.getParams();
        caseInfo.setParams(regexReplace(params));
        String expectedResult = caseInfo.getExpectedResult();
        caseInfo.setExpectedResult(regexReplace(expectedResult));
        return caseInfo;
    }

    public void extractResValueToGlobalMap(Response res , CaseInfo caseInfo){
        try {
            String extractExpression = caseInfo.getExtractExpress();
            if (extractExpression!=null){
                Map<String, Object> map = JsonUtils.jsonToMap(extractExpression);
                for (String key : map.keySet()) {
                    Object value = map.get(key);
                    Object actualValue = res.jsonPath().get(value.toString());
                    globalEnv.put(key, actualValue);
                }
            }
        } catch (Exception e) {
            log.error("extract result failed...");
            throw e;
        }
    }

    public void assertResult(CaseInfo caseInfo, Response res){
        try {
            Map<String, Object> map = JsonUtils.jsonToMap(caseInfo.getExpectedResult());
            for (String key : map.keySet()) {
                Object actualValue = res.jsonPath().get(key);
                log.info("Actual Value: "+ actualValue);
                Object expectValue = map.get(key);
                log.info("Expect Value: "+ expectValue);
                Assert.assertEquals(actualValue, expectValue);
            }
            caseInfo.setTestResult("Pass");
        } catch (AssertionError e) {
            log.error("assert failed.....");
            caseInfo.setTestResult("Fail");
            throw e;
        }
    }

    public void writeTestResultToExcel(CaseInfo caseInfo, String testResultOutputPath) {
        XSSFWorkbook excel = null;
        XSSFSheet sheet;
        XSSFRow titleRow;
        try{
            excel = new XSSFWorkbook(new FileInputStream(testResultOutputPath));
            sheet = excel.getSheetAt(0);
            int rowNum = Integer.parseInt(caseInfo.getCaseId());
            titleRow = sheet.getRow(0);
            int lastCellNum = titleRow.getLastCellNum();
            XSSFCell cell;
            XSSFRow fillRow = sheet.getRow(rowNum);
            cell= fillRow.getCell(lastCellNum-1);
            cell.setCellValue(caseInfo.getTestResult());
            XSSFCellStyle style = excel.createCellStyle();
            style.setAlignment(HorizontalAlignment.CENTER);
            style.setVerticalAlignment(VerticalAlignment.CENTER);
            style.setBorderTop(BorderStyle.THIN);
            style.setBorderBottom(BorderStyle.THIN);
            style.setBorderLeft(BorderStyle.THIN);
            style.setBorderRight(BorderStyle.THIN);
            cell.setCellStyle(style);
            FileOutputStream fos = new FileOutputStream(testResultOutputPath);
            excel.write(fos);
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            if (excel!=null){
                try {
                    excel.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
