
class Question {
    String questionText;
    final int maxMarks;

    Question(String text, int marks) {
        questionText = text;
        maxMarks = marks;
    }

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maxMarks);
    }

    double evaluateAnswer(String answer) {
        return 0;
    }
}

class MCQ extends Question {
    String correctAnswer;

    MCQ(String text, int marks, String correct) {
        super(text, marks);
        correctAnswer = correct;
    }

    @Override
    double evaluateAnswer(String answer) {
        if (answer.equalsIgnoreCase(correctAnswer)) {
            return maxMarks;
        }
        return 0;
    }
}

class Descriptive extends Question {
    int awardedMarks;

    Descriptive(String text, int marks, int awarded) {
        super(text, marks);
        awardedMarks = awarded;
    }

    @Override
    double evaluateAnswer(String answer) {
        return Math.min(awardedMarks, maxMarks);
    }
}

public class OnlineExamPlatform {
    public static void main(String[] args) {

        Question q1 = new MCQ("What is Java?", 5, "Programming Language");
        Question q2 = new Descriptive("Explain Inheritance", 10, 8);

        q1.displayQuestion();
        System.out.println("Obtained Marks: " +
                q1.evaluateAnswer("Programming Language"));

        System.out.println();

        q2.displayQuestion();
        System.out.println("Obtained Marks: " +
                q2.evaluateAnswer("Inheritance explained"));
    }
}
