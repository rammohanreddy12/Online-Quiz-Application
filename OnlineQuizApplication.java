import java.util.*;

class Question {
    String question;
    String[] options;
    int correctAnswer;

    Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    boolean checkAnswer(int answer) {
        return answer == correctAnswer;
    }
}

public class OnlineQuizApplication {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        List<Question> quiz = new ArrayList<>();

        // ✅ Added more questions
        quiz.add(new Question("Which is the capital of India?",
                new String[]{"1. Mumbai", "2. New Delhi", "3. Kolkata", "4. Chennai"}, 2));

        quiz.add(new Question("Which company developed Java?",
                new String[]{"1. Microsoft", "2. Oracle", "3. Sun Microsystems", "4. IBM"}, 3));

        quiz.add(new Question("What is the national animal of India?",
                new String[]{"1. Lion", "2. Tiger", "3. Elephant", "4. Peacock"}, 2));

        quiz.add(new Question("Who is known as the Father of Computers?",
                new String[]{"1. Charles Babbage", "2. Alan Turing", "3. Bill Gates", "4. Steve Jobs"}, 1));

        quiz.add(new Question("Which data structure uses FIFO (First In First Out)?",
                new String[]{"1. Stack", "2. Queue", "3. Tree", "4. Graph"}, 2));

        quiz.add(new Question("Which keyword is used to inherit a class in Java?",
                new String[]{"1. implements", "2. extends", "3. inherits", "4. super"}, 2));

        quiz.add(new Question("Which planet is known as the Red Planet?",
                new String[]{"1. Earth", "2. Mars", "3. Jupiter", "4. Venus"}, 2));

        quiz.add(new Question("Which one is NOT an OOP principle?",
                new String[]{"1. Encapsulation", "2. Polymorphism", "3. Abstraction", "4. Compilation"}, 4));

        quiz.add(new Question("Which symbol is used for single-line comments in Java?",
                new String[]{"1. #", "2. //", "3. /* */", "4. <!-- -->"}, 2));

        quiz.add(new Question("In Java, which of these is NOT a primitive data type?",
                new String[]{"1. int", "2. String", "3. double", "4. boolean"}, 2));

        int score = 0;

        System.out.println("=== Online Quiz Application ===\n");

        for (int i = 0; i < quiz.size(); i++) {
            Question q = quiz.get(i);
            System.out.println("Q" + (i + 1) + ". " + q.question);

            for (String option : q.options) {
                System.out.println(option);
            }

            System.out.print("Enter your answer (1-4): ");
            int ans = sc.nextInt();

            if (q.checkAnswer(ans)) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer is option " + q.correctAnswer + "\n");
            }
        }

        System.out.println("Quiz Completed!");
        System.out.println("Your Score: " + score + " / " + quiz.size());
    }
}
