package chuong2;
public class bai1 {
    //Khai báo thuộc tính
    String Hoten = "Nguyen Trong Tan";
    int tuoi = 23;
    int x, y;
    public void baiso1()
        {
            System.out.println("Xin chao");
            this.x = 0;
            this.y = 0;
            System.out.println("So x: "+this.x+" So y: "+this.y);
        }
    public static void main(String[] args) 
        {
            bai1 m = new bai1();
            m.baiso1();
            System.out.println("Ho va ten: "+m.Hoten);
            System.out.println("Tuoi: "+m.tuoi);
        }
}
