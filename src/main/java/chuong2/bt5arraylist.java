package chuong2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class bt5arraylist {
    ArrayList<String> a = new ArrayList<>();
    public void nhapDanhSach()
        {
            Scanner bt5 = new Scanner(System.in);
            System.out.println("Nhap so luong nguoi can nhap: ");
            int n = bt5.nextInt();
            bt5.nextLine(); //xóa kí tự xuống dòng còn lại
            for (int i=0;i<n;i++)
                {
                    System.out.println("Nhap ho va ten nguoi thu "+i+": ");
                    a.add(bt5.nextLine());
                }
        }
    public void xuatDanhSach()
        {
            System.out.println("Danh sach");
            for (int i=0;i<a.size();i++)
                {
                    System.out.println("Nguoi thu "+i+": "+a.get(i));
                }
        }
    public void xuatDanhSachNgauNhien()
        {
            System.out.println("Danh sach ngau nhien");
            Collections.shuffle(a);
            System.out.println(a);
        }
    public void sapXepGiamDan()
        {
            System.out.println("Danh sach giam dan");
            Collections.reverse(a);
            System.out.println(a);
        }
    public void timVaXoaHoTen()
        {
            //System.out.println("Tim va xoa ho ten");
        }
    public static void main(String[] args) {
        bt5arraylist x = new bt5arraylist();
        //sử dụng switch case kết hợp do while để làm menu
        x.nhapDanhSach();
        x.xuatDanhSach();
        x.xuatDanhSachNgauNhien();
    }
}
