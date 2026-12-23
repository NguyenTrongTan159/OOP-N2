package chuong2;
import java.util.Scanner;
public class bai7 {
    String sp;
    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap sp: ");
        this.sp = sc.nextLine();
    }
    public void xuat() {
        System.out.println("sp: "+this.sp);
    }
    public static void main(String[] args) {
        bai7 sp1 = new bai7(); 
        bai7 sp2 = new bai7();
        sp1.nhap();
        sp1.xuat();
        sp2.nhap();
        sp2.xuat();
    }
}

