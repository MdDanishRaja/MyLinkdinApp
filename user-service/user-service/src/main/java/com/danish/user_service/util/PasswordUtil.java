package com.danish.user_service.util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtil {

    public static String hashPassword(String planTextPassword) {
        return BCrypt.hashpw(planTextPassword, BCrypt.gensalt());
    }

    public static boolean checkPassword(String planTextPassword, String hashPassword) {
        return BCrypt.checkpw(planTextPassword, hashPassword);
    }
}
