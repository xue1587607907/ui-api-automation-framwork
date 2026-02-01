package com.guiji.utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

/**
 * @description:
 * @author: Jodie
 * @time: 2025/1/5
 */
@Slf4j
public class ApiUtils {

    public static RequestSpecification requestSpecification;

    public static Response sendRequest(String url, String methodType, Map<String, Object> headers, Map<String, Object> params) {

        methodType = methodType.toUpperCase();

        requestSpecification = RestAssured.given().log().all().headers(headers);

        Response response;

        switch (methodType) {
            case "GET":
                response = requestSpecification.when().get(url);
                break;
            case "POST":
                response = requestSpecification.body(params).post(url);
                break;
            case "PUT":
                response = requestSpecification.body(params).put(url);
                break;
            default:
                response = requestSpecification.body(params).delete(url);
                break;
        }
        response.then().log().all().extract().response();
        return response;

    }
}
