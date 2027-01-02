
package arrays;

public class LargestOfThree {
    public static void main(String[] args) {
        int a = 10;
        int b = 23;
        int c = 45;
        if (a > b && a > c) {
            System.out.println("Largst number is :" + a);
        } else if (b > a && b > c) {
            System.out.println("Largest number is :" + b);
        } else {
            System.out.println("Largest number is :" + c);
        }

    }
}