package arrays;

public class IndexPractice {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50 };
        System.out.println(" first index" + arr[0]);
        System.out.println("last index :" + arr[arr.length - 1]);

        for (int i = 0; i < arr.length; i++) {
            System.out.println("index " + i + " =" + arr[i]);
        }
    }
}