// Create two packages: com.example.math and com.example.app.
// In math, create a class Calculator with add() and subtract() methods.
// Use these methods in app package.

package com.example.math;

public class Calculator{
    public int add(int n1, int n2){
        return n1 + n2;
    }
    public int subtract(int a, int b){
        return a - b;
    }
}