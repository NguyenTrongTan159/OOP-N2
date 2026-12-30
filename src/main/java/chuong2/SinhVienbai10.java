package chuong2;
import java.util.Scanner;
public class SinhVienbai10 {
    private String maSinhVien, hoTen;
    private int tuoi;
    private double diemTrungBinh;
    public SinhVienbai10()
        {
            Scanner bt10 = new Scanner(System.in);
            System.out.println("Nhap ma sinh vien");
            maSinhVien = bt10.nextLine();
            System.out.println("Nhap ho va ten");
            hoTen = bt10.nextLine();
            System.out.println("Nhap so tuoi");
            tuoi = bt10.nextInt();
            System.out.println("Nhap diem trung binh");
            diemTrungBinh = bt10.nextDouble();   
        }
    public SinhVienbai10(String masinhvien, String hoten, int tuoi, double diemtrungbinh)
        {
            this.maSinhVien = masinhvien;
            this.hoTen = hoten;
            this.tuoi = tuoi;
            this.diemTrungBinh = diemtrungbinh;
        }
    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;     
    }
    public void setDiemTrungBinh(double diemtrungbinh) {
        if (diemtrungbinh>=0.0 && diemtrungbinh<=10.0)
            {
                this.diemTrungBinh = diemtrungbinh;
            }
    }
    public void setMaSinhVien(String masinhvien) {
        this.maSinhVien = masinhvien;
    }
    public void setHoTen(String hoten) {
        this.hoTen = hoten;
    }
    public String getMaSinhVien() {
        return maSinhVien;
    }
    public String getHoTen() {
        return hoTen;
    }
    public boolean getTuoi() {
        if (tuoi<18 || tuoi>100)
            {
                return false;
            }
        return true;

    }
    public double getDiemTrungBinh() {
        return diemTrungBinh;
    }
    public int xepLoaiHocLuc(double diemtrungbinh)
        {
            this.diemTrungBinh = diemtrungbinh;
            if (diemtrungbinh>=8.5)
                {
                    return 1;
                }
            else if (diemtrungbinh>=6.5)
                {
                    return 2;
                }
            else if (diemtrungbinh>=5.0)
                {
                    return 3;
                }
            else
                {
                    return 4;
                }
        }
    public void hienthithongtin()
        {
            if (getTuoi()==false)
                {
                    System.out.println("Vui long nhap lai so tuoi");
                }
            else
                {
                    System.out.println("MSSV: "+this.maSinhVien);
                    System.out.println("Ho va ten: "+this.hoTen);
                    System.out.println("Tuoi: "+this.tuoi);
                    if (xepLoaiHocLuc(this.diemTrungBinh)==1)
                        {
                            System.out.println("Xep loai: Gioi");
                        }
                    else if (xepLoaiHocLuc(this.diemTrungBinh)==2)
                        {
                            System.out.println("Xep loai: Kha");
                        }
                    else if (xepLoaiHocLuc(this.diemTrungBinh)==3)
                        {
                            System.out.println("Xep loai: Trung Binh");
                        }
                    else
                        {
                            System.out.println("Xep loai: Yeu");
                        }
                }
        }
    public static void main(String[] args) {
        SinhVienbai10 a = new SinhVienbai10();
        System.out.println("----------------");
        a.hienthithongtin();
    }
}