package chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class bt1arraylist {
    ArrayList<Integer> a = new ArrayList<>();
    public void nhapDanhSachSoNguyen()
        {
            Scanner bt1 = new Scanner(System.in);
            System.out.println("Nhap n: ");
            int n = bt1.nextInt();
            for (int i=0;i<n;i++)
            {
                System.out.print("Nhap so nguyen thu "+i+": ");
                a.add(bt1.nextInt());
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
    public void soLuongPhanTu()
        {
            System.out.println("So phan tu: "+a.size());
        }
    public static void main(String[] args) {
        bt1arraylist x = new bt1arraylist();
        x.nhapDanhSachSoNguyen();
        x.danhSachPhanTu();
        x.soLuongPhanTu();
    }
}
