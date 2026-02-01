package com.guiji.entity;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

/**
 * @description:
 * @author: Jodie
 * @time: 2025/1/5
 */

@Data
public class CaseInfo {

    @Excel(name = "Run")
    private String run;

    @Excel(name = "CaseId")
    private String caseId;

    @Excel(name = "Module")
    private String module;

    @Excel(name = "Title")
    private String title;

    @Excel(name = "ReqHeader")
    private String reqHeader;

    @Excel(name = "ReqMethod")
    private String reqMethod;

    @Excel(name = "Url")
    private String url;

    @Excel(name = "Params")
    private String params;

    @Excel(name = "ExpectedResult")
    private String expectedResult;

    @Excel(name = "ExtractExpress")
    private String extractExpress;

    private String testResult;

}
