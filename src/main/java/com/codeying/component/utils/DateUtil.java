package com.codeying.component.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtil {

    /**
     * 字符串转日期
     */
    public static Date strToDate(String str) {
        if (str == null) {
            return null;
        }
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = null;
        try {
            date = format.parse(str);
        } catch (ParseException e) {
        }

        format = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        try {
            date = format.parse(str);
            return date;
        } catch (Exception e) {
        }
        return date;
    }

}

