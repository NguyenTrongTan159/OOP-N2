package demo;

import java.util.ArrayList;
import java.util.Collections;

public class demoArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> a1 = new ArrayList<>();
        a1.add(7);
        a1.add(3);
        a1.add(4);
        //a1.remove(3);
        //a1.clear(); //xóa toàn bộ
        Collections.sort(a1);
        System.out.println(a1);
    }
}
