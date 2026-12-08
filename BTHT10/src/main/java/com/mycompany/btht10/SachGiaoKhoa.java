/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.btht10;

/**
 *
 * @author Admin
 */
public class SachGiaoKhoa extends Sach {
    private String tinhTrang;
    
    public SachGiaoKhoa(String maSach,String tenSach,double donGia,int soLuong,String tinhTrang){
        super(maSach,tenSach,donGia,soLuong);
        this.tinhTrang=tinhTrang;
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("moi")) {
            return soLuong*donGia;
        }else{
            return soLuong*donGia*0.5;        
        }
            
        }
    
}
