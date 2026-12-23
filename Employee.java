package chuong2;
import java.util.Scanner;
public class Employee {
    String hoten;
    int cccd;
    public void khoitao(String a, int x)
        {
            this.hoten = a;
            this.cccd = x;
        }
    public void nhap(String ab, int y)
        {
            Scanner n = new Scanner(System.in);
            System.out.println("Vui long nhap ho va ten cong dan");
            this.hoten = n.nextLine();
            System.out.println("Vui long nhap so can cuoc cong dan");
            this.cccd = n.nextInt();
        }
    public void xuat(String abc, int z)
        {
            this.hoten = abc;
            this.cccd = z;
            System.out.println("Ho va ten cong dan: "+abc);
            System.out.println("So can cuoc cong dan: "+z);
        }
    public static void main(String[] args)
        {
            Employee m = new Employee();
            m.khoitao(m.hoten, m.cccd);
            m.nhap(m.hoten, m.cccd);
            m.xuat(m.hoten, m.cccd);
        }
}
