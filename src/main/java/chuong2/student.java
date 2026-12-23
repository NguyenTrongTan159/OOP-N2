package chuong2;
import java.util.Scanner;
public class student { //bt4
    String ten;
    double diemToan, diemHoa;
    public student(String ten, double diemToan, double diemHoa) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }
    public void ten(String ten) {
        this.ten = ten;
    }
    public boolean diemToan(double diemToan) {
        if(diemToan>=0 && diemToan<=10)
            {
                this.diemToan = diemToan;
                return true;
            }
        else
            {
                System.out.println("Diem Toan chi hop le tu 0 den 10");
            }
        return false;
    }
    public boolean diemHoa(double diemHoa) {
        if(diemHoa>=0 && diemHoa<=10)
            {
                this.diemHoa = diemHoa;
                return true;
            }
        else
            {
                System.out.println("Diem Hoa chi hop le tu 0 den 10");
            }
        return false;
    }
    public double tinhdtb(double diemToan, double diemHoa) {
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
        double dtb = (diemToan + diemHoa)/2;
        return dtb;
    }
    public static  void main(String[] args) {
        String ten;
        double diemToan, diemHoa;
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap Ten");
        ten = sc.nextLine();
        System.out.println("Nhap diem Toan");
        diemToan = sc.nextDouble();
        System.out.println("Nhap diem Hoa");
        diemHoa = sc.nextDouble();
        student m = new student(ten, diemToan, diemHoa);
        if(m.diemToan(diemToan)==true && m.diemHoa(diemHoa)==true)
            {
                System.out.println(m.tinhdtb(diemToan, diemHoa));
            }
        
    }
}
