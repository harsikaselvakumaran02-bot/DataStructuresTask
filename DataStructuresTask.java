import java.util.Scanner;
// Array operations branch
// Sorting logic branch
public class DataStructuresTask {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[5];

        System.out.println("Enter 5 different numbers:");

        for(int i = 0; i < 5; i++) {
            numbers[i] = sc.nextInt();
        }

        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 4 - i; j++) {
                if(numbers[j] > numbers[j + 1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }

        System.out.println("Sorted Array:");
        for(int num : numbers) {
            System.out.print(num + " ");
        }

        System.out.println("\nSecond Lowest: " + numbers[1]);
        System.out.println("Second Highest: " + numbers[3]);

        sc.close();
    }
}