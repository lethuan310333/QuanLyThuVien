/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quanlythuvien;

/**
 *
 * @author Admin
 */

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tenSach, String tacGia, String nhaXuatBan,
                        String ngayNhap, int namXuatBan, double donGia, int soLuong,
                        double thue) {
        super(maSach, tenSach, tacGia, nhaXuatBan, ngayNhap, namXuatBan, donGia, soLuong);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue < 0) {
            throw new IllegalArgumentException("Thue khong duoc am!");
        }
        this.thue = thue;
    }

    // Tinh thanh tien sach tham khao
    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() + thue;
    }

    // Han muon toi da cua sach tham khao
    @Override
    public int getSoNgayMuonToiDa() {
        return 7;
    }

    // Dinh dang chuoi de ghi ra file
    @Override
    public String toFileString() {
        return "STK;" + getMaSach() + ";" + getTenSach() + ";" + getTacGia() + ";"
                + getNhaXuatBan() + ";" + getNgayNhap() + ";" + getNamXuatBan() + ";"
                + getDonGia() + ";" + getSoLuong() + ";" + thue + ";"
                + getSoLuongDangMuon();
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Loai: STK"
                + " | Thue: " + String.format("%.0f", thue)
                + " | Han muon: " + getSoNgayMuonToiDa() + " ngay"
                + " | Thanh tien: " + String.format("%.0f", tinhThanhTien());
    }
}