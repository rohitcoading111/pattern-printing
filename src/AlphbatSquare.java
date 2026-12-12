import java.util.Scanner;

public class AlphbatSquare {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 65; i< 65 + n; i++ ){
             for(int j=65; j< 65 + n;j++){
                 System.out.print((char)j + " ");
             }
            System.out.println();
        }
    }
}
