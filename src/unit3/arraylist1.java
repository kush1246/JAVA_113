package unit3;

import java.util.ArrayList;

public class arraylist1 {
    public static void main(String[] args) {
        ArrayList<Integer> a=new ArrayList<>();
        a.add(12);
        a.add(13);
        a.add(34);
        a.add(54);
        System.out.println(a);
        for(int al:a){
            System.out.println(al);
        }
    }
}
