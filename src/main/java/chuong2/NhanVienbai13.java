package chuong2;

import java.util.Scanner;

public class NhanVienbai13 {
    private String maNhanVien, hoTen;
    private double luongCoBan;
    private int soNgayCong;
    Scanner bt12 = new Scanner(System.in);
    public NhanVienbai13(String manhanvien, String hoten, double luongcoban, int songaycong)
        {
            this.maNhanVien = manhanvien;
            this.hoTen = hoten;
            this.luongCoBan = luongcoban;
            this.soNgayCong = songaycong;
        }
    public void setMaNhanVien(String maNhanVien) {
        this.maNhanVien = maNhanVien;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void setLuongCoBan(double luongCoBan) {
        if (luongCoBan > 0) {
            this.luongCoBan = luongCoBan;
        }
    }

    public void setSoNgayCong(int soNgayCong) {
        if (soNgayCong <= 31 && soNgayCong >= 0) {
            this.soNgayCong = soNgayCong;
        }
    }
    public String getMaNhanVien() {
        return maNhanVien;
    }
    public String getHoTen() {
        return hoTen;
    }
    public double getLuongCoBan() {
        return luongCoBan;
    }
    public int getSoNgayCong() {
        return soNgayCong;
    }
    public void nhap()
        {
            System.out.print("Nhap ma nhan vien: ");
            this.maNhanVien = bt12.nextLine();
            setMaNhanVien(maNhanVien);
            System.out.print("Nhap ho ten: ");
            this.hoTen = bt12.nextLine();
            setHoTen(hoTen);
            System.out.print("Nhap luong co ban: ");
            this.luongCoBan = bt12.nextDouble();
            setLuongCoBan(luongCoBan);
            System.out.print("Nhap so ngay cong: ");
            this.soNgayCong = bt12.nextInt();
            setSoNgayCong(soNgayCong);
        }
    public double luongThucLinh()
        {
            return (this.luongCoBan * this.soNgayCong)/26;
        }
    public void xuat()
        {
            System.out.println("Ma nhan vien: " + this.maNhanVien);
            System.out.println("Ho ten: " + this.hoTen);
            System.out.println("Luong co ban: " + this.luongCoBan);
            System.out.println("So ngay cong: " + this.soNgayCong);
            System.out.println("Luong thuc linh: " + this.luongThucLinh());
        }
    public static void main(String[] args)
        {
            NhanVienbai13 b13 = new NhanVienbai13("NV001", "Nguyen Van A", 5000000, 22);
            b13.nhap();
            b13.xuat();
        }
}
