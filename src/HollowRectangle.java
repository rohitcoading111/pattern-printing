import java.util.Scanner;

public class HollowRectangle {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        for(int i = 1; i<=x; i++) {
            for (int j = 1; j <= y; j++) {
                if (i == 1 || i == x) {
                    System.out.print(" * ");
                }
               else if (j == 1 || j == y) {
                    System.out.print(" * ");
                } else {
                    System.out.print(" # ");
                }
            }
            System.out.println();
        }
    }
}
