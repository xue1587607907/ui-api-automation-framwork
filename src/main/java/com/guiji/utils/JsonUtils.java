package com.guiji.utils;

import com.alibaba.fastjson.JSON;

import java.util.Map;

/**
 * @description:
 * @author: Jodie
 * @time: 2025/1/5
 */
public class JsonUtils {

    public static Map<String,Object> jsonToMap(String json){
        return JSON.parseObject(json, Map.class);
    }

    public static String mapToJson(Map<String,Object> map){
        return JSON.toJSONString(map);
    }
}
