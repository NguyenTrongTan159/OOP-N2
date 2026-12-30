package chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class bt2arraylist {
    ArrayList<Double> a = new ArrayList<>();
    public void nhapDanhSachSoThuc()
        {
            Scanner bt2 = new Scanner(System.in);
            System.out.println("Nhap n: ");
            int n = bt2.nextInt();
            for (int i=0;i<n;i++)
                {
                    System.out.print("Nhap so thuc thu "+i+": ");
                    a.add(bt2.nextDouble());
                }
        }
    public void danhSachPhanTu()
        {
            System.out.println("Danh sach phan tu");
            for (int i=0;i<a.size();i++)
                {
                    System.out.println("Phan tu thu "+i+": "+a.get(i));
                }
        }
    public void tinhTong()
        {
            double S=0;
            for (int i=0; i<a.size(); i++)
                {
                    S += a.get(i);
                }
            System.out.println("Tong cac phan tu la: "+S);
        }
    public void tinhTrungBinhCong()
        {
            double S=0;
            for (int i=0; i<a.size(); i++)
                {
                    S += a.get(i);
                }
            double tb = S/(a.size());
        System.out.println("Trung binh cong cua danh sach la: "+tb);
        }
    public static void main(String[] args) {
        bt2arraylist x = new bt2arraylist();
        x.nhapDanhSachSoThuc();
        x.danhSachPhanTu();
        x.tinhTong();
        x.tinhTrungBinhCong();
    }
}
