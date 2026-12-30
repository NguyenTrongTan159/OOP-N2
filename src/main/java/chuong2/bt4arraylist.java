package chuong2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class bt4arraylist {
    ArrayList<Integer> a = new ArrayList<>();
    public void nhapDanhSachSoNguyen()
        {
            Scanner bt4 = new Scanner(System.in);
            System.out.println("Nhap n: ");
            int n = bt4.nextInt();
            for (int i=0;i<n;i++)
                {
                    System.out.print("Nhap so nguyen thu "+i+": ");
                    a.add(bt4.nextInt());
                }
        }
    public void sapXepTangDan()
        {
            System.out.println("Sap xep tang dan");
            Collections.sort(a);
            System.out.println("Tang dan: "+a);
        }
    public void sapXepGiamDan()
        {
            System.out.println("Sap xep giam dan");
            Collections.reverse(a);
            System.out.println("Giam dan: "+a);
        }
    public static void main(String[] args) {
        bt4arraylist x = new bt4arraylist();
        x.nhapDanhSachSoNguyen();
        x.sapXepTangDan();
        x.sapXepGiamDan();
    }
}
