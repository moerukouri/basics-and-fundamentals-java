import java.util.*;

public class Bayaborda_C2A_GradeAnalysisSystem {
    static Scanner sc = new Scanner(System.in);
    static int numStudents = 0;
    static String[] studentGrades;
    static int max = -1;
    static List<String> topStudents = new ArrayList<>();
    static boolean thresholdFlag;
    static int passCtr = 0;
    static int failCtr = 0;

    public static void main(String[] args) {
        System.out.println("========== GRADE ANALYSIS PROGRAM ==========");
        numStudents = Integer.parseInt(getValidatedInput("Enter number of students in the class: ",
                "^[1-9]\\d*$",
                "Please enter a valid positive integer."));

        System.out.println("\n================== NAMES ===================");
        String[] studentNames = new String[numStudents];
        for (int i = 0; i < numStudents; i++) {
            studentNames[i] = getValidatedInput("Enter student " + (i + 1) + " name: ",
                    "^[A-Za-z]+([ '.-][A-Za-z]+)*\\.?$",
                    "Please enter a valid name.");
        }

        System.out.println("\n================= GRADES ===================");
        int[] studentScores = new int[numStudents];
        for (int i = 0; i < numStudents; i++) {
            studentScores[i] = Integer.parseInt(getValidatedInput(String.format("Enter final score of %s: ", studentNames[i]),
                    "^0*(100|[1-9]?[0-9])$",
                    "Please enter a valid integer from 0-100."));
        }

        assignGrades(studentScores);
        findHighestScore(studentScores, studentNames);
        countPassFail(studentScores);
        double average = classAverage(studentScores);
        thresholdFlag = average < 70;

        printReport(studentNames, studentScores, average);
    }

    static String getValidatedInput(String prompt, String regex, String errorMsg) {
        boolean running = true;
        String input = "";
        while (running) {
            System.out.print(prompt);
            input = sc.nextLine().trim();
            if (!input.matches(regex)) {
                System.out.println(errorMsg);
                continue;
            }
            running = false;
        }
        return input;
    }

    static String getGrades(int score) {
        if (score >= 98) return "A+";
        if (score >= 92) return "A";
        if (score >= 87) return "B+";
        if (score >= 81) return "B";
        if (score >= 77) return "C+";
        if (score >= 71) return "C";
        if (score >= 60) return "D";
        return "F";
    }

    static void assignGrades(int[] studentScores) {
        studentGrades = new String[numStudents];
        for (int i = 0; i < numStudents; i++) {
            studentGrades[i] = getGrades(studentScores[i]);
        }
    }

    static void countPassFail(int[] studentScores) {
        passCtr = 0;
        failCtr = 0;
        for (int score : studentScores) {
            if (score >= 60) {
                passCtr++;
            } else {
                failCtr++;
            }
        }
    }

    static void findHighestScore(int[] studentScores, String[] studentNames) {
        for (int i = 0; i < numStudents; i++) {
            if (studentScores[i] > max) {
                max = studentScores[i];
                topStudents.clear();
                topStudents.add(studentNames[i]);
            } else if (studentScores[i] == max) {
                topStudents.add(studentNames[i]);
            }
        }
    }

    static double classAverage(int[] studentScores) {
        int sum = 0;
        for (int score : studentScores) {
            sum += score;
        }
        return (double) sum / numStudents;
    }

    static int calculateNamePadding(String[] studentNames) {
        int width = "Name".length();
        for (String name : studentNames) {
            width = Math.max(width, name.length());
        }
        return width + 2;
    }

    static void printReport(String[] studentNames, int[] studentScores, double average) {
        int namePadding = calculateNamePadding(studentNames);
        int tableWidth = namePadding + 8 + 6 + 2;
        String border = "=".repeat(Math.max(40, tableWidth));

        String rowFormat = "%-" + namePadding + "s %-8s %-6s%n";
        String topGrade = getGrades(max);

        System.out.println();
        System.out.println(border);
        System.out.println("          CLASS GRADE REPORT");
        System.out.println(border);
        System.out.printf(rowFormat, "Name", "Score", "Grade");
        System.out.println("-".repeat(border.length()));

        for (int i = 0; i < numStudents; i++) {
            System.out.printf(rowFormat, studentNames[i], studentScores[i], studentGrades[i]);
        }

        System.out.println(border);
        System.out.println("             TOP STUDENT(S)");
        System.out.println(border);
        System.out.printf(rowFormat, "Name", "Score", "Grade");
        System.out.println("-".repeat(border.length()));
        for (String name : topStudents) {
            System.out.printf(rowFormat, name, max, topGrade);
        }

        System.out.println(border);
        System.out.println("                SUMMARY");
        System.out.println(border);
        System.out.printf(
                "Class average:  %.2f%n" +
                        "Passed:         %d%n" +
                        "Failed:         %d%n" +
                        "Below 70 avg?   %s%n",
                average, passCtr, failCtr, thresholdFlag ? "Yes" : "No");
        System.out.println(border);
    }
}