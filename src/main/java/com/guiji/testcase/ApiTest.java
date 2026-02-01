package com.guiji.testcase;

import com.guiji.base.ApiBaseTest;
import com.guiji.constants.Constant;
import com.guiji.entity.CaseInfo;
import com.guiji.utils.ApiUtils;
import com.guiji.utils.ExcelUtils;
import com.guiji.utils.JsonUtils;
import io.restassured.response.Response;
import lombok.extern.slf4j.Slf4j;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * @description:
 * @author: Jodie
 * @time: 2025/1/6
 */

@Slf4j
public class ApiTest extends ApiBaseTest {

    @DataProvider
    public Object[] getTestData(){
        return ExcelUtils.readAllData(Constant.DATA_PATH, 1).stream()
                .filter(caseInfo -> caseInfo.getRun().equalsIgnoreCase("Y")).toArray();
    }

    @Test(dataProvider = "getTestData")
    public void testApi(CaseInfo caseInfo){
        try {
            caseInfo = paramsReplace(caseInfo);
            Response response = ApiUtils.sendRequest(caseInfo.getUrl(), caseInfo.getReqMethod(),
                    JsonUtils.jsonToMap(caseInfo.getReqHeader()), JsonUtils.jsonToMap(caseInfo.getParams()));
            assertResult(caseInfo, response);
            extractResValueToGlobalMap(response, caseInfo);
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            writeTestResultToExcel(caseInfo, testResultOutputPath);
            log.info("Case [  " + caseInfo.getCaseId() + "  ] is  " + caseInfo.getTestResult()+"....");
        }
    }


}
