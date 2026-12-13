import java.util.Scanner;

public class AlphabetTringleHorizontelyfLIPPED {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i =0; i<=n; i++){
            for(int j =1; j<=n-i; j++){
                System.out.print(((char) (96 + j)) + " ");
            }
            System.out.println();
        }
    }
}
