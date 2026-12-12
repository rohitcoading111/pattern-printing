import java.util.Scanner;

public class NumberSquare2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        for(int i =1; i<=x;  i++){
            for(int j =0; j<x; j++){
                System.out.print(i+ " ");
            }
            System.out.println();
        }
    }
}
