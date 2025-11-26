import java.util.*;
public class UniqueSortedNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashSet<Integer>  numbers = new HashSet<>();

        System.out.println("Enter 5 integer:");

        for (int i = 0 ; i<5 ; i++){
            int num = sc.nextInt();
            numbers.add(num);
        }
        List<Integer> sortedList = new ArrayList<>(numbers);
        Collections.sort(sortedList);

        System.out.println("unique numbers in sorted orders");
        for(int n : sortedList){
            System.out.println(n + "");
        }
    }
    
}
