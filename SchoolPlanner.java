import java.util.Scanner;
import java.time.LocalDate;

public class SchoolPlanner { 
    static final double COST_PER_CREDIT = 350.00;
    static final int MAX_WEEKLY_HOURS = 168;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LocalDate today = LocalDate.now();
        System.out.println("--- School Planner (" + today + ") ---");

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your major: ");
        String major = scanner.nextLine();

        Student currentStudent = new Student(name, major);

        System.out.print("Enter the number of courses you are taking: ");
        int numCourses = scanner.nextInt();
        scanner.nextLine(); 

        String[] courseNames = new String[numCourses];
        int[] courseCredits = new int[numCourses];
        double[] weeklyStudyHours = new double[numCourses];

        for (int i = 0; i < numCourses; i++) {
            System.out.print("\nEnter course name for Course " + (i + 1) + ": ");
            courseNames[i] = scanner.nextLine();

            System.out.print("Enter credits for " + courseNames[i] + ": ");
            courseCredits[i] = scanner.nextInt();

            System.out.print("Enter estimated weekly study hours for " + courseNames[i] + ": ");
            weeklyStudyHours[i] = scanner.nextDouble();
            scanner.nextLine(); 
        }

        System.out.print("\nEnter your total weekly work hours: ");
        double workHours = scanner.nextDouble();

        System.out.print("Enter your budget for the semester: $");
        double budget = scanner.nextDouble();

        int totalCredits = calculateTotalCredits(courseCredits);
        double totalStudyHours = calculateTotalStudyHours(weeklyStudyHours);
        double tuitionCost = calculateTuition(totalCredits);
        String status = determineStatus(totalCredits);
        String manageability = evaluateManageability(totalStudyHours, workHours);

        System.out.println("\n=========================");
        System.out.println("SEMESTER PLAN FOR: " + currentStudent.getName().toUpperCase()); 
        System.out.println("MAJOR: " + currentStudent.getMajor());
        System.out.println("===========================");

        System.out.println("Total Credits: " + totalCredits + " (" + status + ")");
        System.out.println("Total Weekly Study Hours: " + Math.round(totalStudyHours) + " hours"); 
        System.out.println("Weekly Work Hours: " + workHours + " hours");

        System.out.println("Estimated Tuition Cost: $" + String.format("%.2f", tuitionCost));
        System.out.println("Available Budget: $" + String.format("%.2f", budget)); 

        System.out.println("\n--- Final Recommendations ---");
        System.out.println("Schedule Manageability: " + manageability);
        
        if (tuitionCost > budget) {
            double deficit = tuitionCost - budget;
            System.out.println(" Financial Warning: You are under budget by $" + String.format("%.2f", deficit)
                    + ". Consider applying for financial aid or reducing credits.");
        } else {
            System.out.println("Financial Status: You are all good to go. ");
        }

        System.out.println("=================================\n");
        scanner.close();
    }

    public static int calculateTotalCredits(int[] creditsArray) {
        int total = 0;
        for (int credit : creditsArray) {
            total += credit;
        }
        return total;
    }

    public static double calculateTotalStudyHours(double[] studyHoursArray) {
        double total = 0;
        for (double hours : studyHoursArray) {
            total += hours;
        }
        return total;
    }

    public static double calculateTuition(int totalCredits) {
        return totalCredits * COST_PER_CREDIT;
    }

    public static String determineStatus(int totalCredits) {
        if (totalCredits >= 12) {
            return "Full-Time";
        } else {
            return "Part-Time";
        }
    }

    public static String evaluateManageability(double studyHours, double workHours) {
        double totalCommittedHours = studyHours + workHours;
        if (totalCommittedHours > 80) {
            return "Quite risky. " + totalCommittedHours + " hours of commitments. Burnout is highly likely. Reduce work hours or course load.";
        } else if (totalCommittedHours >= 50) {
            return "Fairly Good, Moderate I'd say. This will require strict time management.";
        } else {
            return "Good, Your schedule appears realistic and manageable.";
        }
    }
} 

class Person {
    protected String name;

    public Person(String name) {
        this.name = name;
    }
}

class Student extends Person {
    private String major;

    public Student(String name, String major) {
        super(name);
        this.major = major;
    }

    public String getName() {
        return name;
    }

    public String getMajor() {
        return major;
    }
}
