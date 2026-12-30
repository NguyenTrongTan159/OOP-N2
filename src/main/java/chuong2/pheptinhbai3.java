package chuong2;

import java.util.Scanner;

public class pheptinhbai3 {
    int x, y;
    public void pheptinhbai3(int x, int y)
        {
            this.x = x;
            this.y = y;
        }
    public int tinhTong(int x, int y)
        {
            this.x = x;
            this.y = y;
            int S = x + y;
            return S;
        }
    public static void main(String[] args) {
        Scanner bt3 = new Scanner(System.in);
        pheptinhbai3 a = new pheptinhbai3();
        System.out.print("Nhap x: ");
        int x = bt3.nextInt();
        System.out.print("Nhap y: ");
        int y = bt3.nextInt();
        a.pheptinhbai3(x, y);
        System.out.println("Tong 2 so vua nhap la: "+a.tinhTong(x, y));
    }
}
