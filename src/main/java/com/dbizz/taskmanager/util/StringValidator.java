package com.dbizz.taskmanager.util;

import com.dbizz.taskmanager.exception.ValidationException;
import org.apache.commons.validator.routines.EmailValidator;
import org.apache.commons.validator.routines.TimeValidator;

public class StringValidator {

    public final static String TitleRegex="^(?=(?:[^a-zA-Z0-9]*[a-zA-Z0-9]){5})\n" +
            "\n";

    public final static String UsernameRegex="^[a-zA-Z0-9._-]{5,50}$";

    public final static String StatusRegex="^(?i)(?:TODO|IN_PROGRESS|COMPLETED|CANCELLED)$";

    public final static String PriorityRegex ="^(?i)(?:LOW|MEDIUM|HIGH|URGENT)$";

    public static boolean validateTitle(String title) {
        if(title==null)
            return false;
        if(title.length()<5||!title.matches(TitleRegex))
           return false;
        return true;
    }

    public static boolean validateEmail(String email){
        if(email==null)
            return false;
        if(!EmailValidator.getInstance().isValid(email))
            return false;
        return true;
    }

    public static boolean validateUsername(String username){
        if(username==null)
            return false;
        if(!username.matches(UsernameRegex))
            return false;
        return true;
    }
}
