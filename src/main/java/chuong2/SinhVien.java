package chuong2;
import java.util.Scanner;
public class SinhVien {
    int maSV;
    String hoTen;
    public void SinhVien()
        {
            Scanner n = new Scanner(System.in);
            System.out.println("Nhap mssv");
            maSV = n.nextInt();
            n.nextLine();
            System.out.println("Nhap ho ten sinh vien");
            hoTen = n.nextLine();
        }
    public void SinhVien(int x, String y)
        {
            this.maSV = x;
            this.hoTen = y;
        }
    public void hienthi(int x, String y)
        {
            System.out.println("Mssv: "+x);
            System.out.println("Ho va ten: "+y);
        }
    public static void main(String[] args)
        {
            SinhVien m = new SinhVien();
            m.SinhVien();
            m.SinhVien(m.maSV, m.hoTen);
            m.hienthi(m.maSV, m.hoTen);
        }
}
