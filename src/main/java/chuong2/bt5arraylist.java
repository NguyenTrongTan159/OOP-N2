package chuong2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class bt5arraylist {
    ArrayList<String> a = new ArrayList<>();
    Scanner bt5 = new Scanner(System.in);
    void nhapDanhSach()
        {
            System.out.println("---------------------");
            System.out.println("Nhap danh sach ho ten");
            System.out.println("Nhap so luong danh sach:");
            int n = bt5.nextInt();
            bt5.nextLine();
            for (int i=0;i<n;i++)
                {
                    System.out.print("Nhap ho ten thu "+(i+1)+": ");
                    a.add(bt5.nextLine());
                }
        }
    void xuatDanhSach()
        {
            System.out.println("---------------------");
            System.out.println("Danh sach");
            for (int i=0;i<a.size();i++)
                {
                    System.out.println("Nguoi thu "+(i+1)+": "+a.get(i));
                }
        }
    void xuatDanhSachNgauNhien()
        {
            System.out.println("---------------------");
            System.out.println("Danh sach ngau nhien");
            Collections.shuffle(a);
            System.out.println(a);
        }
    void sapXepGiamDan()
        {
            System.out.println("---------------------");
            System.out.println("Danh sach giam dan");
            Collections.sort(a);
            Collections.reverse(a);
            System.out.println(a);
        }
    void timVaXoaHoTen()
        {
            System.out.println("---------------------");
            System.out.println("Tim va xoa ho ten");
            System.out.println("Nhap ho ten can xoa: ");
            String ten = bt5.nextLine();
            boolean timthay = false;
            for (int i=0;i<a.size();i++)
                {
                    if (a.get(i).equalsIgnoreCase(ten))
                        {
                            a.remove(i);
                            timthay = true;
                            break;
                        }
                }
            if (timthay)
                {
                    System.out.println("Da tim thay");
                    System.out.println(a);
                }
            else
                {
                    System.out.println("Khong co trong danh sach");
                }
        }
    void menu()
        {
            int chon;
            do
                {
                    System.out.println("Chon cac so tu 0-6: 1 la nhap; 2 la xuat; 3 la xuat danh sach ngau nhien; 4 la sap xep giam dan; 5 la tim va xoa ho ten; 0 la thoat chuong trinh");
                    chon = bt5.nextInt();
                    bt5.nextLine();
                    switch (chon) {
                        case 1:
                            nhapDanhSach();
                            break;
                        case 2:
                            xuatDanhSach();
                            break;
                        case 3:
                            xuatDanhSachNgauNhien();
                            break;
                        case 4:
                            sapXepGiamDan();
                            break;
                        case 5:
                            timVaXoaHoTen();
                            break;
                        case 0:
                            System.out.println("Thoat chuong trinh!");
                            break;
                        default:
                            break;
                    }
                }
            while (chon!=0);
        }
    public static void main(String[] args) {
        bt5arraylist x = new bt5arraylist();
        //sử dụng switch case kết hợp do while để làm menu
        x.menu();
    }
}
