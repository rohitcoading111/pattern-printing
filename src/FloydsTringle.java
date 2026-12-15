import java.util.Scanner;

public class FloydsTringle {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int c = 1;
        for(int i = 1; i<=x; i++){
            for(int j =1; j<=i; j++){
                System.out.print(c++ +  " ");
            }
            System.out.println();
        }
    }
}
