import java.util.*;

public class UniqueWords{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a sentence");
        String line = sc.nextLine();

        String[] words = line.toLowerCase().split("\\W+");
        Set<String> uniquewords = new HashSet<>(Arrays.asList(words));
        System.out.println("Unique words");
        for (String word : uniquewords){
            System.out.println(word);
        }
    }
}