import java.util.*;
public class PracticeQuestion{
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    HashSet<Integer> set=new HashSet<>();
    System.out.println("enter 5 integers");
    for (int i=1;i<6;i++){
        int num=sc.nextInt();
        set.add(num);
    }
    System.out.println("unique integers are: "+ set);
    sc.close();
}
}


