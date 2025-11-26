import java.util.Scanner;
public class Rock_paper_scissors {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.println("Show your move (Rock , Paper , Scissors):");
        String moveA=scanner.nextLine() . toLowerCase();
        String moveB;
        switch(moveA){
            case "scissors":
                moveB="rock";
                break;
            case "rock":
                moveB="paper";
                break;
            case "paper":
                moveB="scissors";
                break;
            default:
            moveB="invalid move by player A";
            break;            


        }
        System.out.println("Player B has choosed:"+moveB);
        System.out.println("Player B has won:");

    }
}
