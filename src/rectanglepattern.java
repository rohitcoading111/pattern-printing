import java.util.Scanner;

public class rectanglepattern {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        for(int i = 0; i<x ;i++){
            for (int j =0; j<y; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
