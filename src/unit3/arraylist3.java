package unit3;

import java.util.*;

public class arraylist3 {
    public static void main(String[] args) {
        ArrayList<String> product=new ArrayList<>();
        System.out.println("enter no. of products");
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
            product.add(sc.next());
        }
        Collections.sort(product);
        Iterator it =product.iterator();

        while (it.hasNext()){
            System.out.println(it.next());
        }
    }
}
