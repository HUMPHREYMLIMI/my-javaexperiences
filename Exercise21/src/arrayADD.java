
    import java.util.Scanner;

    public class arrayADD  {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            int[][] array = new int[3][4]; // 3 rows, 4 columns
            int sum = 0;
            // Step 1: Read values from user and Calculate sum of all elements
            System.out.println("Enter 12 integers (3 rows, 4 columns):");
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 4; j++) {
                    array[i][j] = scanner.nextInt();
                    sum += array[i][j];
                }
            }


          /*  int sum = 0;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 4; j++) {
                    sum += array[i][j];
                }
            }
*/
            // Step 3: Printing thesum sum
            System.out.println("The sum of all elements is: " + sum);

            scanner.close();
        }
    }
