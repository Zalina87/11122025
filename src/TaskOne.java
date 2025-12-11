import java.util.Scanner;

public class TaskOne {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();

        if (a > b) {
            System.out.println("a > b");
        } else if (a < b){
            System.out.println("a < b");
        } else {
            System.out.println("a = b");
        }

        int sum = a + b;
        System.out.println("a + b = " + sum);

        int difference = a - b;
        System.out.println("a - b = " + difference);

        if (b != 0) {
            int division = a / b;
            System.out.println(" a / b = " + division);
        } else {
            System.out.println("Делить на ноль нельзя");
        }

        int multiplication = a * b;
        System.out.println(" a * b = " + multiplication);


    }
}
