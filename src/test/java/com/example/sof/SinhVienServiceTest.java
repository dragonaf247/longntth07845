package com.example.sof;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    private SinhVienService sinhVienService;
    @BeforeEach
    public void setUp() {
        sinhVienService = new SinhVienService();
        sinhVienService.themSV(new SinhVien("sv1", "Nguyen Van A", 20, 8.0f, 3, "CNTT"));
    }
    @Test
    public void HL_SuaDiem_BienDuoi_0() {
        SinhVien svMoi = new SinhVien("sv1", "Nguyen Van A", 20, 0.0f, 3, "CNTT");
        assertTrue(sinhVienService.suaSV(svMoi));
    }
    @Test
    public void HL_SuaDiem_CanBienDuoi_0_1() {
        SinhVien svMoi = new SinhVien("sv1", "Nguyen Van A", 20, 0.1f, 3, "CNTT");
        assertTrue(sinhVienService.suaSV(svMoi));
    }

    @Test
    public void HL_SuaDiem_PhanVungGiua_5_5() {
        SinhVien svMoi = new SinhVien("sv1", "Nguyen Van B", 21, 5.5f, 4, "KTPM");
        assertTrue(sinhVienService.suaSV(svMoi));
    }

    @Test
    public void HL_SuaDiem_CanBienTren_9_9() {
        SinhVien svMoi = new SinhVien("sv1", "Nguyen Van A", 20, 9.9f, 3, "CNTT");
        assertTrue(sinhVienService.suaSV(svMoi));
    }
    @Test
    public void HL_SuaDiem_BienTren_10() {
        SinhVien svMoi = new SinhVien("sv1", "Nguyen Van A", 20, 10.0f, 3, "CNTT");
        assertTrue(sinhVienService.suaSV(svMoi));
    }
    @Test
    public void KHL_Sua_MaSVDeTrong() {
        SinhVien svMoi = new SinhVien("", "Nguyen Van A", 20, 8.0f, 3, "CNTT");
        assertThrows(IllegalArgumentException.class, () -> sinhVienService.suaSV(svMoi));
    }
    @Test
    public void KHL_Sua_TenSVDeTrong() {
        SinhVien svMoi = new SinhVien("sv1", "   ", 20, 8.0f, 3, "CNTT");
        assertThrows(IllegalArgumentException.class, () -> sinhVienService.suaSV(svMoi));
    }
    @Test
    public void KHL_Sua_ChuyenNganhDeTrong() {
        SinhVien svMoi = new SinhVien("sv1", "Nguyen Van A", 20, 8.0f, 3, "");
        assertThrows(IllegalArgumentException.class, () -> sinhVienService.suaSV(svMoi));
    }
}