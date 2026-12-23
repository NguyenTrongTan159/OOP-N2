package chuong2;

import java.util.Scanner;

public class bai9 {
    private String tenSp;
    private double donGia, giamGia;
    private bai9(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }
    private bai9(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }
    public void settenSp(String tenSp) {
        this.tenSp = tenSp;
    }
    public void setdonGia(double donGia) {
        this.donGia = donGia;
    }
    public void setgiamGia(double giamGia) {
        this.giamGia = giamGia;
    }
    public String gettenSp() {
        return tenSp;
    }
    public double getdonGia() {
        return donGia;
    }
    public double getgiamGia() {
        return giamGia;
    }
    private double ThueNhapKhau(double donGia, double giamGia) {
        this.donGia = donGia;
        this.giamGia = giamGia;
        double tnk = (donGia)*0.1;
        return tnk;
    }
    private void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ten SP: ");
        tenSp = sc.nextLine();
        System.out.print("Nhap don gia: ");
        donGia = sc.nextInt();
        System.out.print("Nhap giam gia: ");
        giamGia = sc.nextInt();
    }
    private void xuat() {
        System.out.println("Ten san pham: "+tenSp);
        System.out.println("Don gia: "+donGia);
        System.out.println("Giam gia: "+giamGia);
        System.out.println("Thue nhap khau: "+ThueNhapKhau(donGia, giamGia));
    }
    
    public static void main(String[] args) {
        bai9 sp1 = new bai9("laptop", 18000000, 1000000);
        bai9 sp2 = new bai9("Keyboard", 1000000);
        System.out.println("San pham co giam gia");
        sp1.xuat();
        System.out.println(" ");
        System.out.println("San pham khong co giam gia");
        sp2.xuat();
    }
}
