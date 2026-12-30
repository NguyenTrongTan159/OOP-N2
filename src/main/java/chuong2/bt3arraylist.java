package chuong2;

import java.util.ArrayList;
import java.util.Scanner;

public class bt3arraylist {
    ArrayList<String> a = new ArrayList<>();
    public void nhapDanhSachSinhVienCanThem()
        {
            Scanner bt3 = new Scanner(System.in);
            System.out.println("Nhap so luong sinh vien can them: ");
            int n = bt3.nextInt();
            bt3.nextLine(); //xóa kí tự xuống dòng còn lại
            for (int i=0;i<n;i++)
                {
                    System.out.println("Nhap ho va ten sinh vien thu "+i+": ");
                    a.add(bt3.nextLine());
                }
        }
    public void danhSachSinhVien()
        {
            System.out.println("Danh sach sinh vien");
            for (int i=0;i<a.size();i++)
                {
                    System.out.println("Sinh vien thu "+i+": "+a.get(i));
                }
        }
    public void tongSoSinhVien()
        {
            System.out.println("Tong so sinh vien: "+a.size());
        }
    public static void main(String[] args) {
        bt3arraylist x = new bt3arraylist();
        x.nhapDanhSachSinhVienCanThem();
        x.danhSachSinhVien();
        x.tongSoSinhVien();
    }
}
