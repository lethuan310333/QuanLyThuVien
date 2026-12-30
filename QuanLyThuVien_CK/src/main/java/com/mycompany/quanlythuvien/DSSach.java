/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quanlythuvien;

/**
 *
 * @author Admin
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class DSSach {
    private ArrayList<Sach> ds = new ArrayList<>();

    // Them mot doi tuong Sach vao danh sach
    public void themSach(Sach s) throws DuplicateBookException {
        for (Sach item : ds) {
            if (item.getMaSach().equalsIgnoreCase(s.getMaSach())) {
                throw new DuplicateBookException("Ma sach " + s.getMaSach() + " da ton tai!");
            }
        }
        ds.add(s);
    }

    // Them sach giao khoa
    public void themSach(String maSach, String tenSach, String tacGia, String nhaXuatBan,
                         String ngayNhap, int namXuatBan, double donGia, int soLuong,
                         String tinhTrang) throws DuplicateBookException {
        SachGiaoKhoa sgk = new SachGiaoKhoa(maSach, tenSach, tacGia, nhaXuatBan,
                ngayNhap, namXuatBan, donGia, soLuong, tinhTrang);
        themSach(sgk);
    }

    // Them sach tham khao
    public void themSach(String maSach, String tenSach, String tacGia, String nhaXuatBan,
                         String ngayNhap, int namXuatBan, double donGia, int soLuong,
                         double thue) throws DuplicateBookException {
        SachThamKhao stk = new SachThamKhao(maSach, tenSach, tacGia, nhaXuatBan,
                ngayNhap, namXuatBan, donGia, soLuong, thue);
        themSach(stk);
    }

    // Hien thi danh sach sach
    public void hienThiDanhSach() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach sach dang trong!");
            return;
        }
        System.out.println("--- DANH SACH SACH ---");
        for (Sach s : ds) {
            System.out.println(s.toString());
        }
    }

    // Tim sach theo ma
    public Sach timKiemSach(String maSach) throws BookNotFoundException {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new BookNotFoundException("Ma sach can tim khong duoc de trong!");
        }
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(maSach.trim())) {
                return s;
            }
        }
        throw new BookNotFoundException("Khong tim thay sach co ma: " + maSach);
    }

    // Tim sach theo ten
    public void timKiemTheoTen(String tuKhoa) {
        if (tuKhoa == null || tuKhoa.trim().isEmpty()) {
            System.out.println("Tu khoa ten sach khong duoc de trong!");
            return;
        }
        String key = tuKhoa.trim().toLowerCase();
        boolean timThay = false;
        for (Sach s : ds) {
            if (s.getTenSach().toLowerCase().contains(key)) {
                System.out.println(s.toString());
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay sach nao chua tu khoa: " + tuKhoa);
        }
    }

    // Muon sach theo ma
    public Sach muonSach(String maSach, int soLuongMuon) throws BookNotFoundException {
        Sach s = timKiemSach(maSach);
        s.muonSach(soLuongMuon);
        return s;
    }

    // Tra sach theo ma
    public Sach traSach(String maSach, int soLuongTra) throws BookNotFoundException {
        Sach s = timKiemSach(maSach);
        s.traSach(soLuongTra);
        return s;
    }

    // Xoa sach theo ma
    public void xoaSach(String maSach) throws BookNotFoundException {
        Sach s = timKiemSach(maSach);
        if (s.getSoLuongDangMuon() > 0) {
            throw new IllegalArgumentException(
                    "Khong the xoa sach dang co " + s.getSoLuongDangMuon() + " cuon cho muon!");
        }
        ds.remove(s);
    }

    // Cap nhat thong tin sach theo ma
    public void capNhatSach(String maSach, Sach sachMoi) throws BookNotFoundException {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new BookNotFoundException("Ma sach can cap nhat khong duoc de trong!");
        }
        for (int i = 0; i < ds.size(); i++) {
            Sach sachCu = ds.get(i);
            if (sachCu.getMaSach().equalsIgnoreCase(maSach.trim())) {
                sachMoi.setSoLuongDangMuon(sachCu.getSoLuongDangMuon());
                ds.set(i, sachMoi);
                return;
            }
        }
        throw new BookNotFoundException("Khong tim thay sach co ma: " + maSach);
    }

    // Sap xep theo thanh tien giam dan
    public void sapXepTheoThanhTienGiamDan() {
        int n = ds.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (ds.get(i).tinhThanhTien() < ds.get(j).tinhThanhTien()) {
                    Sach temp = ds.get(i);
                    ds.set(i, ds.get(j));
                    ds.set(j, temp);
                }
            }
        }
    }

    // Tinh tong tien tat ca sach
    public double tinhTongTienTatCa() {
        double tong = 0;
        for (Sach s : ds) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    // Tinh tong tien sach giao khoa
    public double tinhTongTienSGK() {
        double tong = 0;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    // Tinh tong tien sach tham khao
    public double tinhTongTienSTK() {
        double tong = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    // Tinh trung binh don gia sach tham khao
    public double tinhTrungBinhDonGiaSTK() {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : ds) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            return 0;
        }
        return tongDonGia / dem;
    }

    // Thong ke theo loai sach
    public void thongKeTheoLoai() {
        int demSGK = 0;
        int demSTK = 0;
        int tongSoHuu = 0;
        int tongDangMuon = 0;
        int tongConLai = 0;

        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                demSGK++;
            } else if (s instanceof SachThamKhao) {
                demSTK++;
            }
            tongSoHuu += s.getSoLuong();
            tongDangMuon += s.getSoLuongDangMuon();
            tongConLai += s.getSoLuongConLai();
        }

        System.out.println("--- THONG KE THU VIEN ---");
        System.out.printf("Sach giao khoa: %d dau sach | Tong tien: %.0f VND%n", demSGK, tinhTongTienSGK());
        System.out.printf("Sach tham khao: %d dau sach | Tong tien: %.0f VND%n", demSTK, tinhTongTienSTK());
        System.out.printf("Tong tien tat ca sach: %.0f VND%n", tinhTongTienTatCa());
        System.out.printf("Trung binh don gia Sach tham khao: %.0f VND%n", tinhTrungBinhDonGiaSTK());
        System.out.println("Tong so ban so huu: " + tongSoHuu
                + " | Dang muon: " + tongDangMuon
                + " | Con tren ke: " + tongConLai);
    }

    // Xuat sach giao khoa theo NXB
    public void xuatSGKTheoNXB(String nxb) {
        if (nxb == null || nxb.trim().isEmpty()) {
            System.out.println("Ten nha xuat ban khong duoc de trong!");
            return;
        }
        boolean timThay = false;
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb.trim())) {
                System.out.println(s.toString());
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong co sach giao khoa nao cua NXB: " + nxb);
        }
    }

    // Ghi danh sach ra file
    public void ghiFile(String tenFile) {
        BufferedWriter bw = null;
        try {
            bw = new BufferedWriter(new FileWriter(tenFile));
            for (Sach s : ds) {
                bw.write(s.toFileString());
                bw.newLine();
            }
            System.out.println("Ghi file " + tenFile + " thanh cong!");
        } catch (IOException e) {
            System.out.println("Loi ghi file: " + e.getMessage());
        } finally {
            try {
                if (bw != null) {
                    bw.close();
                }
            } catch (IOException e) {
                System.out.println("Loi dong file: " + e.getMessage());
            }
        }
    }

    // Doc danh sach tu file
    public void docFile(String tenFile) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(tenFile));
            ArrayList<Sach> dsTam = new ArrayList<>();
            String line;
            int soDong = 0;
            int soDongLoi = 0;

            while ((line = br.readLine()) != null) {
                soDong++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] p = line.split(";", -1);
                if (p.length != 11) {
                    soDongLoi++;
                    System.out.println("Bo qua dong " + soDong + ": sai dinh dang.");
                    continue;
                }
                try {
                    String loai = p[0].trim();
                    String ma = p[1].trim();
                    String ten = p[2].trim();
                    String tacGia = p[3].trim();
                    String nxb = p[4].trim();
                    String ngayNhap = p[5].trim();
                    int namXB = Integer.parseInt(p[6].trim());
                    double donGia = Double.parseDouble(p[7].trim());
                    int soLuong = Integer.parseInt(p[8].trim());
                    int soLuongDangMuon = Integer.parseInt(p[10].trim());

                    Sach sachMoi;
                    if (loai.equalsIgnoreCase("SGK")) {
                        String tinhTrang = p[9].trim();
                        sachMoi = new SachGiaoKhoa(ma, ten, tacGia, nxb, ngayNhap,
                                namXB, donGia, soLuong, tinhTrang);
                    } else if (loai.equalsIgnoreCase("STK")) {
                        double thue = Double.parseDouble(p[9].trim());
                        sachMoi = new SachThamKhao(ma, ten, tacGia, nxb, ngayNhap,
                                namXB, donGia, soLuong, thue);
                    } else {
                        soDongLoi++;
                        System.out.println("Bo qua dong " + soDong + ": loai sach khong hop le.");
                        continue;
                    }

                    sachMoi.setSoLuongDangMuon(soLuongDangMuon);

                    boolean trungMa = false;
                    for (Sach item : dsTam) {
                        if (item.getMaSach().equalsIgnoreCase(sachMoi.getMaSach())) {
                            trungMa = true;
                            break;
                        }
                    }
                    if (trungMa) {
                        soDongLoi++;
                        System.out.println("Bo qua dong " + soDong + ": trung ma sach " + sachMoi.getMaSach() + ".");
                        continue;
                    }
                    dsTam.add(sachMoi);
                } catch (NumberFormatException e) {
                    soDongLoi++;
                    System.out.println("Bo qua dong " + soDong + ": sai kieu so.");
                } catch (IllegalArgumentException e) {
                    soDongLoi++;
                    System.out.println("Bo qua dong " + soDong + ": " + e.getMessage());
                }
            }

            if (!dsTam.isEmpty()) {
                ds = dsTam;
                System.out.println("Doc file thanh cong! Da doc " + ds.size()
                        + " sach (bo qua " + soDongLoi + " dong loi).");
            } else {
                System.out.println("File khong co du lieu hop le!");
            }
        } catch (IOException e) {
            System.out.println("Loi doc file: " + e.getMessage());
        } finally {
            try {
                if (br != null) {
                    br.close();
                }
            } catch (IOException e) {
                System.out.println("Loi dong file: " + e.getMessage());
            }
        }
    }
}
