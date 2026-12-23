package chuong2;
import java.util.Scanner;
public class HCN { //bt5
    int Dai, Rong;
    public HCN() { //Constructor không có tham số
        this.Dai = 0;
        this.Rong = 0;
    }
    public HCN(int dai, int rong) {
        this.Dai = dai;
        this.Rong = rong;
    }
    void nhap_hcn() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chieu dai HCN: ");
        this.Dai = sc.nextInt();
        System.out.print("Nhap chieu rong HCN: ");
        this.Rong = sc.nextInt();
    }
    int dien_tich() {
        int S = this.Dai*this.Rong;
        return S;
    }
    void isSquare() {
        if(Dai==Rong)
            {
                System.out.print("Ban vua nhap hinh vuong");
            }
        else
            {
                System.out.print("Ban vua nhap hinh chu nhat");
            }
    }
    public static void main(String[] args) {
        HCN m = new HCN();
        m.nhap_hcn();
        System.out.println(m.dien_tich());
        m.isSquare();
    }
}
