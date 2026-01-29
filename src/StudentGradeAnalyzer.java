public class StudentGradeAnalyze {

    public static void main(String[] args) {

        double assignmentScore = 85;
        double midtermScore = 78;
        double finalExamScore = 92;

        double average = calculateAverage(
                assignmentScore,
                midtermScore,
                finalExamScore
        );

        String grade = determineGrade(average);

        System.out.println("Average Score: " + average);
        System.out.println("Final Grade: " + grade);
    }

    static double calculateAverage(double a, double b, double c) {
        return (a + b + c) / 3;
    }

    }
}
