package com.aicodertest.teacherapp.result;

import java.util.List;

public class ResultCalculator {

    public static double computeTotalMarks(List<Double> marks) {
        return marks.stream().mapToDouble(Double::doubleValue).sum();
    }

    public static String calculateGrade(double totalMarks, double maxMarks) {
        double percentage = (totalMarks / maxMarks) * 100;
        if (percentage >= 90) {
            return "A";
        } else if (percentage >= 80) {
            return "B";
        } else if (percentage >= 70) {
            return "C";
        } else if (percentage >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public static double computeGPA(List<Double> grades) {
        return grades.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }

    public static double computeCGPA(List<Double> gpas) {
        return gpas.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
    }
}
