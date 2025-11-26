import java.util.Scanner;
public class Outdoor_event_safety {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter the temperature");
        int temperature = scanner. nextInt();
        if(temperature>0){
            System.out.println("safe for outdoor activities");
        } if(temperature>40){
            System.out.println("not safe for outdoor activities and it's too hot");
        }else{
            System.out.println("too cold for activities");
        }
    }
    
}
