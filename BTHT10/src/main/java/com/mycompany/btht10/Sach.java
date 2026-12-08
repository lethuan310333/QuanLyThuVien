/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.btht10;

/**
 *
 * @author Admin
 */
public abstract class Sach implements IThanhTien {
    protected String maSach;
    protected String tenSach;
    protected double donGia;
    protected int soLuong;
    
    public Sach(){
        
    }
    public Sach(String maSach, String tenSach, double donGia, int soLuong){
        this.maSach=maSach;
        this.tenSach=tenSach;
        this.donGia=donGia;
        this.soLuong=soLuong;
    }

    public String getMaSach() {
        return maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public double getDonGia() {
        return donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }
    
}
