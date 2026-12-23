package chuong2;
import java.util.Scanner;
public class SanPham { //bt6
    String tenSp;
    double donGia, giamGia;
    double ThueNhapKhau(double donGia, double giamGia) {
        this.donGia = donGia;
        this.giamGia = giamGia;
        double tnk = (donGia)*0.1;
        return tnk;
    }
    void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ten SP: ");
        tenSp = sc.nextLine();
        System.out.print("Nhap don gia: ");
        donGia = sc.nextInt();
        System.out.print("Nhap giam gia: ");
        giamGia = sc.nextInt();
    }
    void xuat() {
        System.out.println("Ten san pham: "+tenSp);
        System.out.println("Don gia: "+donGia);
        System.out.println("Giam gia: "+giamGia);
        System.out.println("Thue nhap khau: "+ThueNhapKhau(donGia, giamGia));
    }
    public static void main(String[] args) {
        SanPham m = new SanPham();
        m.nhap();
        m.xuat();
    }
}
