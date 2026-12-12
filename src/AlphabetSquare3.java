import java.util.Scanner;

public class AlphabetSquare3 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        for (int i = 65; i< 65 + x; i++){
            for (int j = 65; j<65+x; j++){
                System.out.print((char) i + " ");
            }
            System.out.println();
        }
    }
}
