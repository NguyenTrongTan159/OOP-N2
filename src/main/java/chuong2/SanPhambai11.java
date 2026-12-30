package chuong2;
import java.util.Scanner;
public class SanPhambai11 {
    private String maSanPham, tenSanPham;
    private double donGia;
    private int soLuongTonKho;
    Scanner bt11 = new Scanner(System.in);
    public SanPhambai11(String masanpham, String tensanpham, double dongia, int soluongtonkho)
        {
            this.maSanPham = masanpham;
            this.tenSanPham = tensanpham;
            this.donGia = dongia;
            this.soLuongTonKho = soluongtonkho;
        }
    public void setMaSanPham(String masanpham) {
        this.maSanPham = masanpham;
    }
    public void setTenSanPham(String tensanpham) {
        this.tenSanPham = tensanpham;
    }
    public void setDonGia(double dongia) {
        if(this.donGia>0)
            {
                this.donGia = dongia;
            }
    }
    public void setSoLuongTonKho(int soluongtonkho) {
        if(this.soLuongTonKho>0)
            { 
                this.soLuongTonKho = soluongtonkho;
            }
    }
    public String getMaSanPham() {
        return maSanPham;
    }
    public String getTenSanPham() {
        return tenSanPham;
    }
    public double getDonGia() {
        return donGia;
    }
    public int getSoLuongTonKho() {
        return soLuongTonKho;
    }
    public void tongGiaTriTonKho()
        {
            double tongtonkho = this.donGia * this.soLuongTonKho;
        }
    public void banHang(int soluongban)
        {
            if (this.soLuongTonKho < soluongban)
                {
                    System.out.println("Het hang");
                } 
            else
                {
                    this.soLuongTonKho -= soluongban;
                    System.out.println("Da ban " + soluongban + " san pham. So luong ton kho con lai: " + this.soLuongTonKho);
                }
        }
        public void nhap()
        {
            System.out.print("Nhap ma sp: ");
            maSanPham = bt11.nextLine();
            setMaSanPham(maSanPham);
            System.out.print("Nhap ten sp: ");
            tenSanPham = bt11.nextLine();
            setTenSanPham(tenSanPham);
            System.out.print("Nhap don gia: ");
            donGia = bt11.nextDouble();
            setDonGia(donGia);
            System.out.print("Nhap so luong ton kho: ");
            soLuongTonKho = bt11.nextInt();
            setSoLuongTonKho(soLuongTonKho);
        }
        public void xuat()
        {
            System.out.println("Ma sp: "+maSanPham);
            System.out.println("Ten sp: "+tenSanPham);
            System.out.println("Don gia: "+donGia);
            System.out.println("So luong ton kho: "+soLuongTonKho);
        }
        public void nhapBanHang()
        {
            System.out.print("Nhap so luong ban: ");
            int soluongban = bt11.nextInt();
            banHang(soluongban);
        }
    public static void main(String[] args)
        {
            SanPhambai11 b11 = new SanPhambai11("SP001", "Laptop", 15000000, 10);
            b11.nhap();
            b11.xuat();
            b11.nhapBanHang();
        }
}
