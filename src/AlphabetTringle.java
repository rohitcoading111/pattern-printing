import java.util.Scanner;

public class AlphabetTringle {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        for(int i = 65; i<65+x; i++){
            for(int j = 65; j<=i; j++){
                System.out.print((char) j + " ");
            }
            System.out.println();
        }
    }
}
