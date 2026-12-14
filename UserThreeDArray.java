
import java.util.Scanner;

public class UserThreeDArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter rows:");
        int rows = sc.nextInt();

        System.out.println("Enter columns:");
        int columns = sc.nextInt();

        System.out.println("Enter blocks:");
        int blocks = sc.nextInt();

        int[][][] arr = new int[rows][columns][blocks];

        System.out.println("Enter array elements:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                for (int k = 0; k < blocks; k++) {

                    arr[i][j][k] = sc.nextInt();

                }
            }
        }

        System.out.println("3D Array Elements:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                for (int k = 0; k < blocks; k++) {

                    System.out.print(arr[i][j][k] + "  ");

                }
                System.out.println();
            }
            System.out.println("Next Block");
        }

        sc.close();
    }
}
