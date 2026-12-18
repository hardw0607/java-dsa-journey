package arrays;

public class ReverseArray {
    public static void main(String[] args) {
        int arr[] = { 10, 20, 30, 40, 50 };
        System.out.println("First index :" + arr[0]);
        System.out.println("last index :" + arr[arr.length - 1]);
        System.out.println("Normal order:");

        for (int i = 0; i < arr.length; i++) {
            System.out.println("index " + i + " =" + arr[i]);
        }
        System.out.println("Reverse order:");
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.println("index " + i + "=" + arr[i]);
        }
    }

}
