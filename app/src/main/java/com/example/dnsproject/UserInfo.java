package com.example.dnsproject;

public class UserInfo {
    public static String getLogin() {
        return Login;
    }

    public static void setLogin(String login) {
        Login = login;
    }

    public static String Login = "client@mail.ru";

    public static String getPassword() {
        return Password;
    }

    public static void setPassword(String password) {
        Password = password;
    }

    public static String Password = "123456";
}
