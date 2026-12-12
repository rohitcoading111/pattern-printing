import java.util.Scanner;

public class firstpatternprint {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int first = sc.nextInt();

         for(int i =0; i<first ;i++){
             for(int j = 0; j<=first;  j++){
                 System.out.print(" * ");
             }
             System.out.println();
         }
    }
}
