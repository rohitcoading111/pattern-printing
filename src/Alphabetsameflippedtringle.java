import java.util.Scanner;

public class Alphabetsameflippedtringle {
    static void main() {
        Scanner sd = new Scanner(System.in);
        int n = sd.nextInt();
        for(int i =0; i<n; i++){
            for(int j = 1; j<n+1-i; j++){
                System.out.print(((char)(65+i)) + " ");
            }
            System.out.println();
        }
    }
}
