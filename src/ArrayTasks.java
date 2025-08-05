import java.util.Arrays;
import java.util.Scanner;

public class ArrayTasks {

    // 1D Array processing
    public static void processScores() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of scores: ");
        int n = sc.nextInt();
        int[] scores = new int[n];
        int sum = 0;
        System.out.print("Enter " + n + " training scores: ");
        for(int i = 0; i < n; i++) {
            scores[i] = sc.nextInt();
            sum += scores[i];
        }
        Arrays.sort(scores);

        double average = (double) sum / n;
        System.out.println("Average: " + average + " | Max: " + scores[n-1] + " | Min: " + scores[0]);
    }

    // 2D multiplication table
    public static void printMultiplicationTable() {
        int[][] table = new int[3][3];
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                table[i][j] = (i+1)*(j+1);
                System.out.print(table[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Command line sum
    public static void sumFromArgs(String[] args) {
        if(args.length < 3){
            System.out.println("Please provide 3 integer arguments.");
            return;
        }
        int sum = 0;
        for(int i=0; i<3; i++){
            sum += Integer.parseInt(args[i]);
        }
        System.out.println("Sum from args: " + sum);
    }
}
