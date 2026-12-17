package com.example.sof;

public class SoNguyenDuong {
    public boolean soND(int n){
        if (n < 1 || n > 50)
            throw new IllegalArgumentException("So phai trong khoang tu 1 den 50");
            return true;
    }
}
