package Quiz;
import java.sql.*;
import java.util.*;

class Question {
    String questionText;
    String optionA, optionB, optionC, optionD;
    char correctAnswer;

    public Question(String questionText, String optionA, String optionB,
                    String optionC, String optionD, char correctAnswer) {
        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctAnswer = Character.toUpperCase(correctAnswer);
    }

    public void display() {
        System.out.println(questionText);
        System.out.println("A) " + optionA);
        System.out.println("B) " + optionB);
        System.out.println("C) " + optionC);
        System.out.println("D) " + optionD);
    }
}

public class QuizDBGame {

    static final String URL = "jdbc:mysql://localhost:3306/quizdb";
    static final String USER = "root";        // change if needed
    static final String PASSWORD = "";        // add password if set

    public static ArrayList<Question> fetchQuestions() {
        ArrayList<Question> questions = new ArrayList<>();

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM questions");

            while (rs.next()) {
                questions.add(new Question(
                        rs.getString("questionText"),
                        rs.getString("optionA"),
                        rs.getString("optionB"),
                        rs.getString("optionC"),
                        rs.getString("optionD"),
                        rs.getString("correctAnswer").charAt(0)
                ));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return questions;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {

            ArrayList<Question> questions = fetchQuestions();

            if (questions.isEmpty()) {
                System.out.println("No questions found in database!");
                return;
            }

            int score = 0;

            for (Question q : questions) {
                q.display();
                System.out.print("Enter answer (A/B/C/D): ");
                char userAns = Character.toUpperCase(sc.next().charAt(0));

                if (userAns == q.correctAnswer) {
                    score++;
                }
                System.out.println();
            }

            System.out.println("------ Final Score: " + score + "/" + questions.size() + " ------");

            System.out.print("Play Again? (Y/N): ");
            char again = Character.toUpperCase(sc.next().charAt(0));

            if (again != 'Y') {
                System.out.println("Thank you for playing!");
                break;
            }

            System.out.println("\nRestarting...\n");
        }

        sc.close();
    }
}
