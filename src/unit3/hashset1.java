package unit3;

import java.util.HashSet;
import java.util.Scanner;

public class hashset1 {
    public static void main(String[] args) {
        HashSet<String> hs1=new HashSet<>();
        Scanner sc=new Scanner(System.in);
        HashSet<String> hs2 =new HashSet<>();
        System.out.println("enter 1 elements");
        int m= sc.nextInt();
        System.out.println("enter 2 elements");
        int n= sc.nextInt();
        System.out.println("enter 1 ke andr elements");
        for (int i=0;i<m;i++){
            hs1.add(sc.next());
        }

        System.out.println("enter 2 ke andr elements");
        ;
        for (int i=0;i<n;i++){
            hs2.add(sc.next());
        }
        hs1.remove(hs2);
//        System.out.println(hs2);
//

        System.out.println(hs1);
        hs1.removeIf(str->str.contains("aa"));
    }
}
