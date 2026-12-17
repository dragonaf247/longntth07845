package com.example.sof;

public class TinhTuoi {
    public String traTuoi(int tuoi){
        if (tuoi < 18 || tuoi > 100){
            throw new IllegalArgumentException("tuoi ko hop le");

        }
        if (tuoi >= 50){
            return "nghi huu";
        }else if (tuoi >= 18){
            return "di lam";
        }else {
            return "di hoc";
        }
    }
}
