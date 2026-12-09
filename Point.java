package chuong2;
public class Point { //lớp Point
    int x, y; //thuộc tính
    public Point()//các contructor
        {
            this.x = 0;
            this.y = 0;
        }
    public void khoigan(int a, int b)
        {
            this.x = a;
            this.y = b;
        }
    public void dichuyen(int dcx, int dcy)
        {
            this.x += dcx;
            this.y += dcy;
        }
    public void hienthi(int x, int y)
        {
            System.out.print("Toa do: ");
            System.out.print("(x, y)= ("+x+","+y+")\n");
        }
    public static void main(String[] args)
        {
            Point m = new Point();
            m.hienthi(m.x, m.y);
            m.khoigan(3, 5);
            m.hienthi(m.x, m.y);
            m.dichuyen(2, 5);
            m.hienthi(m.x, m.y);
        }
}