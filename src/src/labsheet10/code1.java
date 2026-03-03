package labsheet10;

import java.util.HashSet;
import java.util.Hashtable;
import java.util.Scanner;

public class code1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        HashSet<String>  boxx = new  HashSet<String>();
        for(int i = 0; i<n; i++){
            boxx.add(sc.nextLine());
        }
        int k = sc.nextInt();
        sc.nextLine();

        for(int j = 0; j< k; j++){
            String query = sc.nextLine();
            if(boxx.contains(query)){
                System.out.println("Found");
            }else {
                System.out.println("Not found");
            }
        }

    }
}
