/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quanlythuvien;

/**
 *
 * @author Admin
 */




public class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoac "cu"

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tenSach, String tacGia, String nhaXuatBan,
                        String ngayNhap, int namXuatBan, double donGia, int soLuong,
                        String tinhTrang) {
        super(maSach, tenSach, tacGia, nhaXuatBan, ngayNhap, namXuatBan, donGia, soLuong);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null
                || (!tinhTrang.trim().equalsIgnoreCase("moi")
                && !tinhTrang.trim().equalsIgnoreCase("cu"))) {
            throw new IllegalArgumentException("Tinh trang chi duoc la 'moi' hoac 'cu'!");
        }
        this.tinhTrang = tinhTrang.trim().toLowerCase();
    }

    // Tinh thanh tien sach giao khoa
    @Override
    public double tinhThanhTien() {
        if ("moi".equalsIgnoreCase(tinhTrang)) {
            return getSoLuong() * getDonGia();
        } else {
            return getSoLuong() * getDonGia() * 0.5;
        }
    }

    // Han muon toi da cua sach giao khoa
    @Override
    public int getSoNgayMuonToiDa() {
        return 30;
    }

    // Dinh dang chuoi de ghi ra file
    @Override
    public String toFileString() {
        return "SGK;" + getMaSach() + ";" + getTenSach() + ";" + getTacGia() + ";"
                + getNhaXuatBan() + ";" + getNgayNhap() + ";" + getNamXuatBan() + ";"
                + getDonGia() + ";" + getSoLuong() + ";" + tinhTrang + ";"
                + getSoLuongDangMuon();
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Loai: SGK"
                + " | Tinh trang: " + tinhTrang
                + " | Han muon: " + getSoNgayMuonToiDa() + " ngay"
                + " | Thanh tien: " + String.format("%.0f", tinhThanhTien());
    }
}