/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quanlydoituongdacbiet.action;

import com.mycompany.quanlydoituongdacbiet.entity.User;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;

/**
 * Kiểm tra đăng nhập. Mật khẩu không còn so sánh dạng chuỗi thô, mà được
 * băm (SHA-256) trước khi so sánh — kể cả mật khẩu người dùng nhập vào
 * lẫn mật khẩu "admin" hard-code sẵn.
 *
 * @author PC
 */
public class CheckLogin
{
    private static final String ADMIN_USERNAME = "admin";

    // SHA-256("admin") — không lưu mật khẩu gốc trong code
    private static final String ADMIN_PASSWORD_HASH =
            "8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918";

    public boolean checkUser(User user)
    {
        if (user != null && user.getUserName() != null && user.getPassword() != null)
        {
            String hashedInput = hashPassword(user.getPassword());
            if (ADMIN_USERNAME.equals(user.getUserName()) && ADMIN_PASSWORD_HASH.equalsIgnoreCase(hashedInput))
            {
                return true;
            }
        }
        return false;
    }

    /**
     * Băm mật khẩu bằng SHA-256, trả về chuỗi hex thường (64 ký tự).
     */
    public static String hashPassword(String password)
    {
        try
        {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes)
            {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        }
        catch (NoSuchAlgorithmException e)
        {
            // SHA-256 luôn có sẵn trong JDK chuẩn, nhánh này gần như không xảy ra
            throw new RuntimeException("Không thể băm mật khẩu: thuật toán SHA-256 không khả dụng", e);
        }
    }
}
