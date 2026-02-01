package com.guiji.entity;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @description:
 * @author: Jodie
 * @time: 2025/1/3
 */
@Component
@ConfigurationProperties(prefix = "prop")
public class PropParams {

    public static String uat;
    public static String sit;
    public static String username;
    public static String password;
    public static String runEnv;

    public void setUat(String uat) {
        PropParams.uat = uat;
    }

    public void setSit(String sit) {
        PropParams.sit = sit;
    }

    public void setUsername(String username) {
        PropParams.username = username;
    }

    public void setPassword(String password) {
        PropParams.password = password;
    }

    public void setRunEnv(String env) {
        PropParams.runEnv = env;
    }
}
