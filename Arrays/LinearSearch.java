import java.util.Scanner;
public class LinearSearch {
    // linear search
    public static int linearSearch(int array[],int target){
        int index = -1;
        for(int i = 0;i<array.length;i++){
            if(array[i] == target){
                index = i;
                break;
            }
        }
        return index;
    }
    // for using this we create a main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the size of array: ");
        int size = scanner.nextInt();
        //defining the array and initialization
        int arr[] =new int[size];
        System.out.println("Enter the array value one by one : ");
        for(int i = 0; i< size;i++) {
            arr[i] = scanner.nextInt();
        }
        // target value to search
        System.out.println("Enter the target element: ");
        int target = scanner.nextInt();
        //calling linear search method
        int foundIndex = linearSearch(arr, target);
        if (foundIndex == -1) {
            System.out.println("Element not found");
        } else {
            System.out.println("Element found at index: " + foundIndex);
        }

    }
}