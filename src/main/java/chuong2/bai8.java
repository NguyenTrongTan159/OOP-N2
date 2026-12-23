package chuong2;
import java.util.Scanner;
public class bai8 {
    private String tenSp;
    private double donGia, giamGia;
    public bai8(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }
    public bai8(String tenSp, double donGia) {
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
    void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ten SP: ");
        tenSp = sc.nextLine();
        System.out.print("Nhap don gia: ");
        donGia = sc.nextInt();
        System.out.print("Nhap giam gia: ");
        giamGia = sc.nextInt();
    }
    public void xuat() {
        System.out.println("Ten san pham: "+tenSp);
        System.out.println("Don gia: "+donGia);
        System.out.println("Giam gia: "+giamGia);
        System.out.println("Thue nhap khau: "+ThueNhapKhau(donGia, giamGia));
    }
    
    public static void main(String[] args) {
        bai8 sp1 = new bai8("laptop", 18000000, 1000000);
        bai8 sp2 = new bai8("Keyboard", 1000000);
        System.out.println("San pham co giam gia");
        sp1.xuat();
        System.out.println(" ");
        System.out.println("San pham khong co giam gia");
        sp2.xuat();
    }
}
