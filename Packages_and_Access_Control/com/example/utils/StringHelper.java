package com.example.utils;
public class StringHelper {
    public String ReverseString(String name){
        String rev = "";
        for (int i = name.length() - 1; i > 0 ; i--) {
            rev += name.charAt(i);
        }
        return rev;
    }
}
