import java.util.*;
public class Quiz{
    Scanner sc=new Scanner(System.in);

        Question[] questions;
        int score=0;
        int wrong=0;
        String studentName;
        double percentage;
        String grade;

        public Quiz(){
            questions = new Question[]{
                new Question(
                    "Who developed java?",
                    new String[]{
                        "MicroSoft",
                        "Sun MicroSystems",
                        "Google",
                        "Apple"
                    },
                    2
                ),
                new Question(
                    "Which key word is used to create an object?",
                    new String[]{
                        "new",
                        "class",
                        "void",
                        "static"
                    },
                    1
                ),
                new Question(
                    "Java is a ______ language?",
                    new String[]{
                        "Programming",
                        "Markup",
                        "DataBase",
                        "Operating"
                    },
                    1
                ),
                new Question(
                    "Which symbol end a java statement?",
                    new String[]{
                        ":",
                        ",",
                        ";",
                        "."
                    },
                    3
                ),
                new Question(
                    "Which method is the starting point of java?",
                    new String[]{
                        "start()",
                        "run()",
                        "main()",
                        "execute()"
                    },
                    3
                )
            };
    }

    public void setStudentName(String name) {
        studentName = name;
    }


    public void startQuiz(){
        for(int i=0;i<questions.length;i++){
            Question q= questions[i];

            System.out.println();
            System.out.println("Question "+(i+1));

            System.out.println(q.question);

            for(int j=0;j<q.options.length;j++){

                System.out.println((j+1) + ". "+q.options[j]);
            }
            System.out.print("Enter Answer: ");

            int userAnswer = sc.nextInt();

            if(userAnswer == q.answer){
                System.out.println("Correct!");

                score++;

            }
            else{
                System.out.println("Wrong!");
                System.out.println("Correct Answer: " + q.getCorrectAnswer());

                wrong++;
            }
        }
    }
    public void showResult(){
        System.out.println();
        System.out.println("====Result====");

        System.out.println("Student Name    : " +studentName);

        System.out.println("Correct Answers : "+score);
        System.out.println("Wrong Answers   : " +wrong);
        System.out.println("Score           : " + score + "/" +questions.length);
        percentage = (score * 100.0) / questions.length;
        System.out.println("Percentage      : " + percentage + "%");

        if(percentage >= 90){
            grade="A+";
        }

        else if(percentage >= 80){
            grade="A";

        }

        else if(percentage >= 70){
            grade="B";
        }

        else if(percentage >= 60){
            grade="C";
        }
        else{
           grade="Fail";
        }

        System.out.println("Grade               :" +grade);

        if(percentage >= 60){
            System.out.println("Status          :PASS ");
        }

        else{
            System.out.println("Status          : FAIL ");
        }

        if(score==questions.length){
            System.out.println("Excellent!");
        }
        else if(score>=3){
            System.out.println("Good Job!");
        }
        else{
            System.out.println("Keep Practicing");
        }

        ResultDAO.saveResult(studentName, score, wrong, percentage, grade);
    }
}