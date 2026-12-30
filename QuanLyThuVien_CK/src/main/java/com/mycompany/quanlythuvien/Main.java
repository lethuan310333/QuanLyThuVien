/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.quanlythuvien;

/**
 *
 * @author Admin
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ql = new DSSach();
        String tenFile = "SACH.TXT";

        // Khoi tao vai sach mau
        try {
            SachGiaoKhoa s1 = new SachGiaoKhoa("SGK01", "Toan 12", "Bo GD", "NXB Giao Duc",
                    "01/09/2026", 2025, 20000, 10, "moi");
            s1.muonSach(3);
            ql.themSach(s1);

            SachGiaoKhoa s2 = new SachGiaoKhoa("SGK02", "Vat Ly 12", "Bo GD", "NXB Giao Duc",
                    "02/09/2026", 2024, 18000, 5, "cu");
            ql.themSach(s2);

            SachThamKhao s3 = new SachThamKhao("STK01", "Lap trinh Java", "Nguyen Van A", "NXB DHQG",
                    "05/09/2026", 2025, 100000, 4, 15000);
            s3.muonSach(1);
            ql.themSach(s3);
        } catch (DuplicateBookException e) {
            System.out.println("Loi: " + e.getMessage());
        }

        // Menu chinh
        int chon = -1;
        do {
            System.out.println("\n--- QUAN LY SACH THU VIEN ---");
            System.out.println("1. Them sach giao khoa");
            System.out.println("2. Them sach tham khao");
            System.out.println("3. Hien thi danh sach sach");
            System.out.println("4. Tim kiem sach theo ma");
            System.out.println("5. Tim kiem sach theo ten");
            System.out.println("6. Cap nhat thong tin sach theo ma");
            System.out.println("7. Xoa sach theo ma");
            System.out.println("8. Muon sach / Tra sach");
            System.out.println("9. Sap xep sach theo thanh tien giam dan");
            System.out.println("10. Thong ke thu vien");
            System.out.println("11. Xuat sach giao khoa theo NXB");
            System.out.println("12. Ghi danh sach ra file SACH.TXT");
            System.out.println("13. Doc danh sach tu file SACH.TXT");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");

            try {
                chon = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so tu 0 den 13!");
                chon = -1;
                continue;
            }

            switch (chon) {
                case 1:
                    xuLyThemSGK(sc, ql);
                    break;

                case 2:
                    xuLyThemSTK(sc, ql);
                    break;

                case 3:
                    ql.hienThiDanhSach();
                    break;

                case 4:
                    System.out.print("Nhap ma sach can tim: ");
                    String maTim = sc.nextLine();
                    try {
                        Sach ketQua = ql.timKiemSach(maTim);
                        System.out.println("Tim thay: " + ketQua.toString());
                    } catch (BookNotFoundException e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                    break;

                case 5:
                    System.out.print("Nhap tu khoa ten sach: ");
                    String tenTim = sc.nextLine();
                    ql.timKiemTheoTen(tenTim);
                    break;

                case 6:
                    xuLyCapNhat(sc, ql);
                    break;

                case 7:
                    System.out.print("Nhap ma sach can xoa: ");
                    String maXoa = sc.nextLine();
                    try {
                        ql.xoaSach(maXoa);
                        System.out.println("Xoa thanh cong!");
                    } catch (BookNotFoundException e) {
                        System.out.println("Loi: " + e.getMessage());
                    } catch (IllegalArgumentException e) {
                        System.out.println("Loi: " + e.getMessage());
                    }
                    break;

                case 8:
                    xuLyMuonTra(sc, ql);
                    break;

                case 9:
                    ql.sapXepTheoThanhTienGiamDan();
                    System.out.println("Da sap xep theo thanh tien giam dan!");
                    ql.hienThiDanhSach();
                    break;

                case 10:
                    ql.thongKeTheoLoai();
                    break;

                case 11:
                    System.out.print("Nhap ten nha xuat ban: ");
                    String nxbTim = sc.nextLine();
                    ql.xuatSGKTheoNXB(nxbTim);
                    break;

                case 12:
                    ql.ghiFile(tenFile);
                    break;

                case 13:
                    ql.docFile(tenFile);
                    break;

                case 0:
                    System.out.println("Da thoat chuong trinh!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
                    break;
            }
        } while (chon != 0);

        sc.close();
    }

    // Them sach giao khoa
    private static void xuLyThemSGK(Scanner sc, DSSach ql) {
        try {
            System.out.print("Ma sach: ");
            String ma = sc.nextLine();
            System.out.print("Ten sach: ");
            String ten = sc.nextLine();
            System.out.print("Tac gia: ");
            String tacGia = sc.nextLine();
            System.out.print("Nha xuat ban: ");
            String nxb = sc.nextLine();
            System.out.print("Ngay nhap (dd/MM/yyyy): ");
            String ngayNhap = sc.nextLine();
            System.out.print("Nam xuat ban: ");
            int namXB = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Don gia: ");
            double gia = Double.parseDouble(sc.nextLine().trim());
            System.out.print("So luong: ");
            int sl = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Tinh trang (moi/cu): ");
            String tt = sc.nextLine();

            ql.themSach(ma, ten, tacGia, nxb, ngayNhap, namXB, gia, sl, tt);
            System.out.println("Them sach giao khoa thanh cong!");
        } catch (NumberFormatException e) {
            System.out.println("Loi: Nam xuat ban, don gia, so luong phai la so!");
        } catch (IllegalArgumentException e) {
            System.out.println("Loi: " + e.getMessage());
        } catch (DuplicateBookException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    // Them sach tham khao
    private static void xuLyThemSTK(Scanner sc, DSSach ql) {
        try {
            System.out.print("Ma sach: ");
            String ma = sc.nextLine();
            System.out.print("Ten sach: ");
            String ten = sc.nextLine();
            System.out.print("Tac gia: ");
            String tacGia = sc.nextLine();
            System.out.print("Nha xuat ban: ");
            String nxb = sc.nextLine();
            System.out.print("Ngay nhap (dd/MM/yyyy): ");
            String ngayNhap = sc.nextLine();
            System.out.print("Nam xuat ban: ");
            int namXB = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Don gia: ");
            double gia = Double.parseDouble(sc.nextLine().trim());
            System.out.print("So luong: ");
            int sl = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Thue: ");
            double thue = Double.parseDouble(sc.nextLine().trim());

            ql.themSach(ma, ten, tacGia, nxb, ngayNhap, namXB, gia, sl, thue);
            System.out.println("Them sach tham khao thanh cong!");
        } catch (NumberFormatException e) {
            System.out.println("Loi: Nam xuat ban, don gia, so luong, thue phai la so!");
        } catch (IllegalArgumentException e) {
            System.out.println("Loi: " + e.getMessage());
        } catch (DuplicateBookException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    // Cap nhat thong tin sach
    private static void xuLyCapNhat(Scanner sc, DSSach ql) {
        System.out.print("Nhap ma sach can cap nhat: ");
        String maSua = sc.nextLine();
        try {
            Sach s = ql.timKiemSach(maSua);
            System.out.println("Thong tin hien tai: " + s.toString());
            System.out.println("(Nhan Enter de giu nguyen gia tri cu)");

            System.out.print("Ten sach moi [" + s.getTenSach() + "]: ");
            String inTen = sc.nextLine();
            String tenMoi;
            if (inTen.trim().isEmpty()) {
                tenMoi = s.getTenSach();
            } else {
                tenMoi = inTen;
            }

            System.out.print("Tac gia moi [" + s.getTacGia() + "]: ");
            String inTG = sc.nextLine();
            String tacGiaMoi;
            if (inTG.trim().isEmpty()) {
                tacGiaMoi = s.getTacGia();
            } else {
                tacGiaMoi = inTG;
            }

            System.out.print("Nha xuat ban moi [" + s.getNhaXuatBan() + "]: ");
            String inNXB = sc.nextLine();
            String nxbMoi;
            if (inNXB.trim().isEmpty()) {
                nxbMoi = s.getNhaXuatBan();
            } else {
                nxbMoi = inNXB;
            }

            System.out.print("Ngay nhap moi (dd/MM/yyyy) [" + s.getNgayNhap() + "]: ");
            String inNgay = sc.nextLine();
            String ngayNhapMoi;
            if (inNgay.trim().isEmpty()) {
                ngayNhapMoi = s.getNgayNhap();
            } else {
                ngayNhapMoi = inNgay;
            }

            System.out.print("Nam xuat ban moi [" + s.getNamXuatBan() + "]: ");
            String inNam = sc.nextLine().trim();
            int namMoi;
            if (inNam.isEmpty()) {
                namMoi = s.getNamXuatBan();
            } else {
                namMoi = Integer.parseInt(inNam);
            }

            System.out.print("Don gia moi [" + String.format("%.0f", s.getDonGia()) + "]: ");
            String inGia = sc.nextLine().trim();
            double giaMoi;
            if (inGia.isEmpty()) {
                giaMoi = s.getDonGia();
            } else {
                giaMoi = Double.parseDouble(inGia);
            }

            System.out.print("So luong moi [" + s.getSoLuong() + "]: ");
            String inSL = sc.nextLine().trim();
            int slMoi;
            if (inSL.isEmpty()) {
                slMoi = s.getSoLuong();
            } else {
                slMoi = Integer.parseInt(inSL);
            }

            if (s instanceof SachGiaoKhoa) {
                SachGiaoKhoa sgkCu = (SachGiaoKhoa) s;
                System.out.print("Tinh trang moi (moi/cu) [" + sgkCu.getTinhTrang() + "]: ");
                String inTT = sc.nextLine();
                String ttMoi;
                if (inTT.trim().isEmpty()) {
                    ttMoi = sgkCu.getTinhTrang();
                } else {
                    ttMoi = inTT;
                }
                SachGiaoKhoa sgkMoi = new SachGiaoKhoa(s.getMaSach(), tenMoi, tacGiaMoi,
                        nxbMoi, ngayNhapMoi, namMoi, giaMoi, slMoi, ttMoi);
                ql.capNhatSach(s.getMaSach(), sgkMoi);
            } else if (s instanceof SachThamKhao) {
                SachThamKhao stkCu = (SachThamKhao) s;
                System.out.print("Thue moi [" + String.format("%.0f", stkCu.getThue()) + "]: ");
                String inThue = sc.nextLine().trim();
                double thueMoi;
                if (inThue.isEmpty()) {
                    thueMoi = stkCu.getThue();
                } else {
                    thueMoi = Double.parseDouble(inThue);
                }
                SachThamKhao stkMoi = new SachThamKhao(s.getMaSach(), tenMoi, tacGiaMoi,
                        nxbMoi, ngayNhapMoi, namMoi, giaMoi, slMoi, thueMoi);
                ql.capNhatSach(s.getMaSach(), stkMoi);
            }
            System.out.println("Cap nhat thanh cong!");
        } catch (BookNotFoundException e) {
            System.out.println("Loi: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Loi: Vui long nhap dung dinh dang so!");
        } catch (IllegalArgumentException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    // Muon va tra sach
    private static void xuLyMuonTra(Scanner sc, DSSach ql) {
        System.out.println("1. Muon sach | 2. Tra sach");
        System.out.print("Chon thao tac: ");
        String loaiMT = sc.nextLine().trim();
        try {
            System.out.print("Nhap ma sach: ");
            String maMT = sc.nextLine();
            System.out.print("Nhap so luong: ");
            int slMT = Integer.parseInt(sc.nextLine().trim());
            if (loaiMT.equals("1")) {
                Sach s = ql.muonSach(maMT, slMT);
                System.out.println("Muon thanh cong! Han muon toi da: "
                        + s.getSoNgayMuonToiDa() + " ngay | Con tren ke: " + s.getSoLuongConLai());
            } else if (loaiMT.equals("2")) {
                Sach s = ql.traSach(maMT, slMT);
                System.out.println("Tra thanh cong! Con tren ke: " + s.getSoLuongConLai()
                        + " | Dang muon: " + s.getSoLuongDangMuon());
            } else {
                System.out.println("Lua chon khong hop le!");
            }
        } catch (NumberFormatException e) {
            System.out.println("Loi: So luong phai la so nguyen!");
        } catch (BookNotFoundException e) {
            System.out.println("Loi: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }
}
