package com.quanlyks;

import com.quanlyks.model.User;
import java.util.ArrayList;
import java.util.List;

public class UserManager {
    private static List<User> users = new ArrayList<>();
    private static User currentUser = null;

    static {
        // User mặc định để test
        users.add(new User(1, "admin", "admin"));
    }

    // Đăng nhập
    public static boolean login(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                currentUser = u;
                return true;
            }
        }
        return false;
    }

    // Đăng ký
    public static String register(String username, String password) {
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            return "Vui lòng điền đầy đủ tên đăng nhập và mật khẩu!";
        }
        for (User u : users) {
            if (u.getUsername().equals(username)) {
                return "Tên đăng nhập đã tồn tại!";
            }
        }
        users.add(new User(users.size() + 1, username, password));
        return "OK";
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static void setCurrentUser(User user) {
        currentUser = user;
    }
}
