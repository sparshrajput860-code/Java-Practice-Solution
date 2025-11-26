import java.util.Scanner;
public class RversingArray{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int size = sc.nextInt();
        int [] arr = new int[size];
        System.out.println("Enter the elements:");
        for(int i=0 ; i<size ; i++){
            arr[i]=sc.nextInt();
        }
        for(int i = 0 ; i<size/2 ; i++){
            int temp= arr[i];
            arr[i]=arr[size-1-i];
            arr[size-1-i]=temp;
        }
        System.out.println("Reversed array:");
        for(int num:arr){
            System.out.println(num+ "");
        }
    }    
        


}