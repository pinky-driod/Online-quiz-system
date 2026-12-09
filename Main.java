import java.util.*;
public class Main{
    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);
        Quiz quiz=new Quiz();

        while(true){
            System.out.println("\n=====ONLINE QUIZ SYSTEM ====== ");
            System.out.print("Enter Your Name: ");

            String name=sc.nextLine();

            quiz.setStudentName(name);

            System.out.println();
            System.out.println("Welcome " + name + "!");
            System.out.println();


            System.out.println("1. Start Quiz");
            System.out.println("2. Exit");

            System.out.print("Enter choice: ");

            int choice=sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    quiz = new Quiz();
                    quiz.setStudentName(name);

                    quiz.startQuiz();
                    quiz.showResult();

                    System.out.println();
                    System.out.println("Do you want to play again");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.println("Enter choice: ");

                    int playAgain = sc.nextInt();
                    sc.nextLine();

                    if(playAgain==2){
                        System.out.println("Thank You!");
                        return;
                    }


                    break;
                
                case 2:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}