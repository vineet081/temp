package labsheet7;

import java.util.Scanner;

public class code1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int [] neww = new int[n];

        for (int i = 0; i < n; i++) {
            neww[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            System.out.print(neww[i]+ " ");
        }

    }
}
