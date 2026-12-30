/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quanlythuvien;

/**
 *
 * @author Admin
 */


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tenSach;
    private String tacGia;
    private String nhaXuatBan;
    private String ngayNhap;
    private int namXuatBan;
    private double donGia;
    private int soLuong;
    private int soLuongDangMuon;

    public Sach() {
        this.soLuongDangMuon = 0;
    }

    public Sach(String maSach, String tenSach, String tacGia, String nhaXuatBan,
                String ngayNhap, int namXuatBan, double donGia, int soLuong) {
        setMaSach(maSach);
        setTenSach(tenSach);
        setTacGia(tacGia);
        setNhaXuatBan(nhaXuatBan);
        setNgayNhap(ngayNhap);
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
        this.soLuongDangMuon = 0;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach khong duoc de trong!");
        }
        if (maSach.contains(";")) {
            throw new IllegalArgumentException("Ma sach khong duoc chua ky tu ';'!");
        }
        this.maSach = maSach.trim();
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        if (tenSach == null || tenSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten sach khong duoc de trong!");
        }
        if (tenSach.contains(";")) {
            throw new IllegalArgumentException("Ten sach khong duoc chua ky tu ';'!");
        }
        this.tenSach = tenSach.trim();
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        if (tacGia == null || tacGia.trim().isEmpty()) {
            throw new IllegalArgumentException("Tac gia khong duoc de trong!");
        }
        if (tacGia.contains(";")) {
            throw new IllegalArgumentException("Tac gia khong duoc chua ky tu ';'!");
        }
        this.tacGia = tacGia.trim();
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new IllegalArgumentException("Nha xuat ban khong duoc de trong!");
        }
        if (nhaXuatBan.contains(";")) {
            throw new IllegalArgumentException("Nha xuat ban khong duoc chua ky tu ';'!");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    public String getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(String ngayNhap) {
        if (ngayNhap == null || ngayNhap.trim().isEmpty()) {
            throw new IllegalArgumentException("Ngay nhap khong duoc de trong!");
        }
        String s = ngayNhap.trim();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        try {
            Date d = sdf.parse(s);
            this.ngayNhap = sdf.format(d);
        } catch (ParseException e) {
            throw new IllegalArgumentException("Ngay nhap khong hop le (dd/MM/yyyy)!");
        }
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        int namHienTai = Calendar.getInstance().get(Calendar.YEAR);
        if (namXuatBan < 1900 || namXuatBan > namHienTai) {
            throw new IllegalArgumentException("Nam xuat ban phai tu 1900 den " + namHienTai + "!");
        }
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia <= 0) {
            throw new IllegalArgumentException("Don gia phai lon hon 0!");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong < 0) {
            throw new IllegalArgumentException("So luong khong duoc am!");
        }
        if (soLuong < this.soLuongDangMuon) {
            throw new IllegalArgumentException(
                    "Tong so luong khong duoc nho hon so sach dang cho muon (" + this.soLuongDangMuon + ")!");
        }
        this.soLuong = soLuong;
    }

    public int getSoLuongDangMuon() {
        return soLuongDangMuon;
    }

    public void setSoLuongDangMuon(int soLuongDangMuon) {
        if (soLuongDangMuon < 0) {
            throw new IllegalArgumentException("So luong dang muon khong duoc am!");
        }
        if (soLuongDangMuon > this.soLuong) {
            throw new IllegalArgumentException(
                    "So luong dang muon khong duoc vuot qua tong so luong (" + this.soLuong + ")!");
        }
        this.soLuongDangMuon = soLuongDangMuon;
    }

    // Tinh so luong con lai tren ke
    public int getSoLuongConLai() {
        return this.soLuong - this.soLuongDangMuon;
    }

    // Muon sach
    public void muonSach(int soLuongMuon) {
        if (soLuongMuon <= 0) {
            throw new IllegalArgumentException("So luong muon phai lon hon 0!");
        }
        if (soLuongMuon > getSoLuongConLai()) {
            throw new IllegalArgumentException(
                    "Khong du sach tren ke! Hien chi con " + getSoLuongConLai() + " cuon.");
        }
        this.soLuongDangMuon += soLuongMuon;
    }

    // Tra sach
    public void traSach(int soLuongTra) {
        if (soLuongTra <= 0) {
            throw new IllegalArgumentException("So luong tra phai lon hon 0!");
        }
        if (soLuongTra > this.soLuongDangMuon) {
            throw new IllegalArgumentException(
                    "So luong tra vuot qua so sach dang cho muon (" + this.soLuongDangMuon + " cuon)!");
        }
        this.soLuongDangMuon -= soLuongTra;
    }

    // Trang thai sach tren ke
    public String getTrangThaiKe() {
        int conLai = getSoLuongConLai();
        if (conLai == 0) {
            return "Het tren ke";
        } else if (conLai <= 5) {
            return "Sap het";
        } else if (conLai <= 20) {
            return "Con it";
        } else {
            return "Con nhieu";
        }
    }

    // Cac phuong thuc truu tuong
    @Override
    public abstract double tinhThanhTien();

    public abstract int getSoNgayMuonToiDa();

    public abstract String toFileString();

    @Override
    public String toString() {
        return maSach + " | " + tenSach
                + " | TG: " + tacGia
                + " | NXB: " + nhaXuatBan
                + " | Ngay nhap: " + ngayNhap
                + " | Nam XB: " + namXuatBan
                + " | Don gia: " + String.format("%.0f", donGia)
                + " | Tong SL: " + soLuong
                + " | Dang muon: " + soLuongDangMuon
                + " | Con lai: " + getSoLuongConLai()
                + " (" + getTrangThaiKe() + ")";
    }
}