import java.util.Scanner;

public class starplus {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int mid = x/2+1;
        for(int i = 1; i<=x ;i++){
            for (int j =1; j<=x; j++){
                if(i==mid || j==mid){
                    System.out.print("* ");
                }
                else System.out.print("  ");
            }
            System.out.println();
        }
    }
}
