/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.btht10;

/**
 *
 * @author Admin
 */
import java.util.ArrayList;

public class test {
    public static void main(String[] args) {
        ArrayList<Sach> dsSach = new ArrayList<>();

        dsSach.add(new SachGiaoKhoa("SGK01", "Toán 12", 20000, 10, "moi"));
        dsSach.add(new SachGiaoKhoa("SGK02", "Vật Lý 12", 18000, 5, "cu"));
        dsSach.add(new SachThamKhao("STK01", "Lập trình Java", 100000, 2, 15000));

        double tongTien = 0; // 1. Tạo biến lưu tổng tiền

        System.out.println("=== DANH SÁCH SÁCH ===");
        for (Sach s : dsSach) {
            double tien = s.tinhThanhTien(); // Gọi hàm tính tiền của từng loại sách (Đa hình)
            tongTien += tien;                // 2. Cộng dồn vào tổng
            System.out.println(s.maSach + " | " + s.tenSach + " | Thành tiền: " + tien + " VNĐ");
        }

        // 3. In tổng tiền sau khi chạy hết danh sách
        System.out.println("-------------------------------------");
        System.out.println("TỔNG TIỀN TẤT CẢ SÁCH TRONG THƯ VIỆN: " + tongTien + " VNĐ");
    }
}