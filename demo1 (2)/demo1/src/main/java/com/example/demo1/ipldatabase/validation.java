package com.example.demo1.ipldatabase;
public class validation {
    public static boolean isAllDigits(String str) {
        return str != null && !str.isEmpty() && str.chars().allMatch(Character::isDigit);
    }
    
}
