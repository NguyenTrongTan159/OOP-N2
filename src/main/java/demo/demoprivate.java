package demo;

public class demoprivate {
    //B1: Khai báo thuộc tính
    private String hoten; //private tính đóng gói
    private double diem;
    //B2: Tạo hàm tạo/Constructor
    public demoprivate(String hoten, double diem) { //hàm tạo có tham số
        this.hoten = hoten;
        this.diem = diem;
    }
    //B3: Tạo setter, getter
    public void setHoten(String hoten) {
        this.hoten = hoten;
    }
    public void setDiem(double diem) {
        if(diem<0 || diem>10)
            {
                System.out.println("Diem chi hop le tu 0 den 10");
            }
        else
            {
                this.diem = diem;
            }
    }
    public String getHoten() {
        return hoten;
    }
    public double getDiem() {
        return diem;
    }
    public static void main(String[] args) {
        //Tạo đối tượng
        demoprivate m = new demoprivate("An", 8);
        //thiết lập điểm cho sv
        m.setDiem(11.5);
        System.out.println(m.getHoten()+" "+m.getDiem());
    }
}
