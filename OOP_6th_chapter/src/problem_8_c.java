public class problem_8_c {
    public static void main(String[] args) {
        double[] credits = {3.0, 3.0, 4.0, 2.0, 3.0};

        double[][] grades = {
                {3.75, 3.50, 4.00, 3.25, 3.75},
                {3.00, 3.25, 3.50, 3.00, 3.25},
                {4.00, 3.75, 4.00, 3.75, 4.00},
                {2.75, 3.00, 3.25, 3.00, 2.75},
                {3.50, 3.50, 3.75, 3.25, 3.50}
        };

        double totalCredits = 0;
        for (double c : credits) {
            totalCredits += c;
        }

        for (int i = 0; i < grades.length; i++) {
            double weightedSum = 0;
            for (int j = 0; j < grades[i].length; j++) {
                weightedSum += grades[i][j] * credits[j];
            }
            double cgpa = weightedSum / totalCredits;
            System.out.printf("Student %d CGPA: %.2f%n", (i + 1), cgpa);
        }
    }
}