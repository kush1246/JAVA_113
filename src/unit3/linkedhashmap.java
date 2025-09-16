package unit3;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class linkedhashmap {


        public static void main(String[] args) {
            LinkedHashMap<String,Integer> hm= new LinkedHashMap<>();
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            for(int i=0;i<n;i++){
                String key=sc.next();
                int value=sc.nextInt();
                hm.put(key,value);
            }
            for(String k:hm.keySet()){
                System.out.println(hm.get(k+" "+hm.get(k)));
            }
        }
    }


