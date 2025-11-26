import java.util.Scanner;
public class second_topper {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first number:");
        int num1= scanner .nextInt();
        System.out.println("Enter the second number:");
        int num2= scanner .nextInt();
        System.out.println("Enter the third number:");
        int num3= scanner .nextInt();
        int second;
        if ((num1 > num2 && num1 < num3) || (num1 > num3 && num1 < num2)) {
            second = num1;
        } else if ((num2 > num1 && num2 < num3) || (num2 > num3 && num2 < num1)) {
            second = num2;
        } else {
            second = num3;
        }

        System.out.println("The second highest number is: " + second);
    }


        
         
    
}
