package com.guiji.utils;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @description:
 * @author: Jodie
 * @time: 2025/1/3
 */
public class DateUtils {

    public static String getCurrentDataTime(){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy_MM_dd_hh_mm_ss");
        return sdf.format(new Date());
    }
}
