import java.util.Scanner;
import java.util.Random;
public class RockPaperScissors {
    static int playerScore=0,computerScore=0;
     static void whoWins(int p,int c){
         try {
                 Thread.sleep(200);

         }catch(InterruptedException e){
             System.out.println("Interrupted Exception");
         }

        if((p==2 && c==1) ||(p==3 && c==2 || (p==1 && c==3))) {
            playerScore++;
            System.out.println("YOU WIN!!");
            System.out.println("One point goes to you.");
        }
        else if((p==1 && c==2) || (p==2 && c==3) || (p==3 && c==1))
        {
            computerScore++;
            System.out.println("COMPUTER WINS!!");
            System.out.println("One point goes to the computer.");
        }
        else{
            playerScore++;
            computerScore++;
            System.out.println("\uD83E\uDD1D IT'S A TIE!!");
            System.out.println("One point goes to you and the computer.");
        }
        getScore(playerScore,computerScore);


    }
    private static void getScore(int playerScore,int computerScore){
        try {
            for (int i = 0; i < 2; i++) {
                Thread.sleep(200);
            }
        }catch(InterruptedException e){
            System.out.println("Interrupted Exception");
        }
        System.out.println("-------------------");
        System.out.println("|   Scoreboard    |");
        System.out.println("-------------------");
        System.out.println("Your Score: "+playerScore);
        System.out.println("Computer's Score: "+computerScore);
        if(playerScore>computerScore){
            System.out.println("You are leading!!");
        }
        else if(playerScore<computerScore){
            System.out.println("Computer is leading!!");
        }

    }
    public static void main(String[] args) throws InterruptedException {
        System.out.println("----------------------------");
        System.out.println("|  ROCK . PAPER . SCISSORS  |");
        System.out.println("----------------------------");

        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        while (true) {
            try {
                    Thread.sleep(200);

            }catch(InterruptedException e){
                System.out.println("Interrupted Exception");
            }
            System.out.print("Enter rock, paper, scissors or q to quit: ");
            String playCh = sc.next().toLowerCase();

            if (playCh.equals("q")) {
                System.out.println("----------------------------");
                System.out.println("|         GAME OVER        |");
                System.out.println("----------------------------");
                break;
            }
            int intPlayCh=0;
            switch (playCh) {
                case "rock":
                    intPlayCh = 1;
                    System.out.println("You chose Rock \u270A");
                    break;
                case "paper":
                    intPlayCh = 2;
                    System.out.println("You chose Paper \u270B");
                    break;
                case "scissor":
                case "scissors" :
                    intPlayCh = 3;
                    System.out.println("You chose Scissors \u270C");

                    break;
                default:
                    System.out.println("   Please enter Rock, Paper or Scissors!!!   ");
                    break;
            }
            if(intPlayCh==1 || intPlayCh==2 || intPlayCh==3) {
                int compCh = 1 + r.nextInt(4);
                switch (compCh) {
                    case 1:
                        System.out.println("The computer chose Rock \u270A");
                        break;
                    case 2:
                        System.out.println("The computer chose Paper \u270B");
                        break;
                    case 3:
                        System.out.println("The computer chose Scissors \u270C");
                        break;

                }
                whoWins(intPlayCh, compCh);

            }
        }
    }
}
