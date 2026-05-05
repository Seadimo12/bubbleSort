import java.util.Scanner;
import java.util.ArrayList;

public class bubbleSort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        
        System.out.println("How many numbers do you wish to sort?");
        int count = scanner.nextInt();

        for (int i = 0; i < count; i++) {
            System.out.println("Enter number " + (i + 1) + ":");
            numbers.add(scanner.nextInt());
        }
        
        bubbleSort(numbers);
        
        System.out.println("Sorted numbers:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
    }

    public static void bubbleSort(ArrayList<Integer> arr) {
        int n = arr.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr.get(j) > arr.get(j + 1)) {
                    // Swap elements
                    int temp = arr.get(j);
                    arr.set(j, arr.get(j + 1));
                    arr.set(j + 1, temp);
                }
            }
        }
    }
}
