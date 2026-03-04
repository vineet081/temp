import java.util.HashSet;
import java.util.Scanner;

public class pratice10_1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();

        HashSet<String> set = new HashSet<>();
        for(int i = 0; i<n; i++) {
            set.add(sc.nextLine());
        }
        int q =  sc.nextInt();
        sc.nextLine();
        for(int i = 0; i<q; i++) {
            String query  = sc.nextLine();
            if(set.contains(query)) {
                System.out.println("found");

            }else {
                System.out.println("not found");
            }
        }
    }
}
