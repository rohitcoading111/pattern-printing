import java.util.Scanner;

public class AlphabetSquare2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        for(int i =97; i< 97 + x; i++){
            for(int j = 97; j< 97 + x; j++){
                System.out.print((char) j + " ");
            }
            System.out.println();
        }
    }
}
