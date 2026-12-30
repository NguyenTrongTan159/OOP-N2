package chuong2;
import java.util.Scanner;
public class HinhChuNhatbai12{
    private double chieuDai = 1;
    private double chieuRong = 1;
    Scanner bt12 = new Scanner(System.in);
    public HinhChuNhatbai12(double chieudai, double chieurong)
        {
            this.chieuDai = chieudai;
            this.chieuRong = chieurong;
        }
    public void setChieuDai(double chieuDai)
        {
            if (chieuDai > 0)
                {
                    this.chieuDai = chieuDai;
                }
            else
                {
                    this.chieuDai = 1;
                }
        }
    public void setChieuRong(double chieuRong)
        {
            if (chieuRong > 0)
                {
                    this.chieuRong = chieuRong;
                }
            else
                {
                    this.chieuRong = 1;
                }
        }
    public double getChieuDai() {
        return chieuDai;
    }
    public double getChieuRong() {
        return chieuRong;
    }
    public double tinhChuVi()
        {
            return (this.chieuDai + this.chieuRong) * 2;
        }
    public double tinhDienTich()
        {
            return this.chieuDai * this.chieuRong;
        }
    public boolean kiemtrahinhvuong()
        {
            if (this.chieuDai == this.chieuRong)
                {
                    return true;
                }
            return false;
        }
    public void nhap()
        {
            System.out.print("Nhap chieu dai HCN: ");
            this.chieuDai = bt12.nextDouble();
            setChieuDai(this.chieuDai);
            System.out.print("Nhap chieu rong HCN: ");
            this.chieuRong = bt12.nextDouble();
            setChieuRong(this.chieuRong);
        }
    public void xuat()
        {
            System.out.println("Chieu dai HCN: " + this.chieuDai);
            System.out.println("Chieu rong HCN: " + this.chieuRong);
            System.out.println("Chu vi HCN: " + this.tinhChuVi());
            System.out.println("Dien tich HCN: " + this.tinhDienTich());
            if (this.kiemtrahinhvuong())
                {
                    System.out.println("Hinh chu nhat nay cung la hinh vuong");
                }
            else
                {
                    System.out.println("Hinh nay chi la hinh chu nhat");
                }
        }
    public static void main(String[] args)
        {
            HinhChuNhatbai12 b12 = new HinhChuNhatbai12(5, 3);
            b12.nhap();
            b12.xuat();
        }
}