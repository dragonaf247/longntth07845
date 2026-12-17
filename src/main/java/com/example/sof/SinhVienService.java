package com.example.sof;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
private List<SinhVien> dsSinhVien = new ArrayList<>();
public void validate(SinhVien sv){
    if (sv == null){
       throw new IllegalArgumentException("khong duoc de trong");
    }
    if (sv.getMaSV() == null || sv.getMaSV().trim().isEmpty() ||
            sv.getTenSV() == null || sv.getTenSV().trim().isEmpty() ||
            sv.getChuyenNganh() == null || sv.getChuyenNganh().trim().isEmpty()
    ){
        throw new IllegalArgumentException("cac truong khong duoc de trong");
    }
    if (sv.getTuoi() < 1){
        throw new IllegalArgumentException("tuoi lon hon 0");
    }
    if (sv.getKyHoc() < 1){
        throw new IllegalArgumentException("Hoc ky lon hon 0");
    }

}
    public boolean themSV(SinhVien sv){
        validate(sv);
        for (SinhVien item : dsSinhVien){
            if (sv.getMaSV().equals(sv.getMaSV())){
                throw new IllegalArgumentException("Ma da ton tai");
            }
        }
        dsSinhVien.add(sv);
        return true;
    }
    public boolean suaSV(SinhVien svMoi) {
        validate(svMoi);
        for (SinhVien item : dsSinhVien) {
            if (item.getMaSV().equals(svMoi.getMaSV())) {
            item.setTenSV(svMoi.getTenSV());
            item.setTuoi(svMoi.getTuoi());
            item.setDiemTrungBinh(svMoi.getDiemTrungBinh());
            item.setKyHoc(svMoi.getKyHoc());
            item.setChuyenNganh(svMoi.getChuyenNganh());
            return true;
            }
        }
        throw new IllegalArgumentException("ko tim thay ma");
    }
}
