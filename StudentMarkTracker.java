public class StudentMarkTracker {

    private static final int NUMBER_OF_SUBJECTS = 4;

    public static void main(String[] args) {

        String[] studentNames = {
                "Ann",
                "Emma",
                "Sarah",
                "Alina"
        };

        String[] subjects = {
                "English",
                "Java",
                "SQL",
                "Maths"
        };

        int[][] studentMarks = {
                {80, 85, 90, 95},
                {60, 65, 70, 75},
                {70, 75, 80, 85},
                {50, 55, 60, 65}
        };

        printStudentResults(studentNames, subjects, studentMarks);
    }

    private static void printStudentResults(String[] studentNames,
                                            String[] subjects,
                                            int[][] studentMarks) {

        for (int i = 0; i < studentMarks.length; i++) {

            System.out.println("-------------------------");
            System.out.println("Student Name : " + studentNames[i]);

            for (int j = 0; j < subjects.length; j++) {
                System.out.println(subjects[j] + " : " + studentMarks[i][j]);
            }

            double average = calculateAverage(studentMarks[i]);

            System.out.printf("Average Marks : %.2f%n", average);

            System.out.println("Result : " + getResult(average));
        }
    }

    private static double calculateAverage(int[] marks) {

        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return (double) total / NUMBER_OF_SUBJECTS;
    }

    private static String getResult(double average) {

        if (average >= 90) {
            return "Excellent";
        } else if (average >= 80) {
            return "Very Good";
        } else if (average >= 70) {
            return "Good";
        } else if (average >= 60) {
            return "Pass";
        } else {
            return "Fail";
        }
    }
}