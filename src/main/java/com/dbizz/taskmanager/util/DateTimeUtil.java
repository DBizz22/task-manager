package com.dbizz.taskmanager.util;

import com.dbizz.taskmanager.exception.ValidationException;

import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class DateTimeUtil {

    public final static String DateTimeRegex="^(?:19|20)\\d{2}-(?:0[1-9]|1[0-2])-(?:0[1-9]|[12]\\d|3[01]) (?:[01]\\d|2[0-3]):[0-5]\\d:[0-5]\\d$";

    public final static DateTimeFormatter FORMAT=DateTimeFormatter
            .ofPattern("yyyy-MM-dd HH:mm:ss")
            .withResolverStyle(ResolverStyle.STRICT);

    public static LocalDateTime convert(String datetime) throws Exception {
        if(datetime==null)
            return null;
        try {
            return LocalDateTime.parse(datetime,FORMAT);
        } catch (DateTimeParseException e) {
            throw new RuntimeException("Invalid DateTime - DateTime : "+datetime);
        }
    }

    public static String convert(LocalDateTime datetime) {
        if(datetime==null)
            return null;
        try {
            return datetime.format(FORMAT);
        }catch (DateTimeException e) {
            throw new RuntimeException("DateTime Parse Error - DateTime : "+datetime.toString());
        }
    }
}
