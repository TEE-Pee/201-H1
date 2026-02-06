public class GradeReport {

    public static void executeGradeReport(double score) {
        if (!validateScore(score)) {
            System.out.println("Invalid Score");
            return; 
        }

        char grade = calculateLetterGrade(score);

        displayPerformanceMessage(grade);
    }

    public static boolean validateScore(double score) {
        return score >= 0 && score <= 100;
    }

    public static char calculateLetterGrade(double score) {
        if (score >= 90) return 'A';
        else if (score >= 80) return 'B';
        else if (score >= 70) return 'C';
        else if (score >= 60) return 'D';
        else return 'F';
    }

    public static void displayPerformanceMessage(char grade) {
        switch (grade) {
            case 'A' -> System.out.println("Excellent work!");
            case 'B' -> System.out.println("Good job!");
            case 'C' -> System.out.println("You passed.");
            case 'D' -> System.out.println("Needs improvement.");
            case 'F' -> System.out.println("Failing. Try harder!");
        }
    }

    public static void main(String[] args) {
        executeGradeReport(95);
        executeGradeReport(72);
        executeGradeReport(105);
    }
}
