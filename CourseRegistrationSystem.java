import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Course {
    int courseId;
    String courseName;
    String instructor;
    int seats;

    Course(int courseId, String courseName, String instructor, int seats) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.instructor = instructor;
        this.seats = seats;
    }

    void displayCourse() {
        System.out.println(courseId + " | " + courseName + " | "
                + instructor + " | Seats: " + seats);
    }
}

public class CourseRegistrationSystem {
    private static final ArrayList<Course> courses = new ArrayList<>();
    private static final HashMap<Integer, ArrayList<Integer>> registrations =
            new HashMap<>();
    private static final Scanner sc = new Scanner(System.in);

    private static void addCourses() {
        courses.add(new Course(101, "Java Programming", "Anusha", 30));
        courses.add(new Course(102, "Python", "Ravi", 25));
        courses.add(new Course(103, "Database Management", "Priya", 20));
        courses.add(new Course(104, "Web Development", "Kiran", 15));
    }

    private static void viewCourses() {
        System.out.println("\\n--- Available Courses ---");
        for (Course course : courses) {
            course.displayCourse();
        }
    }

    private static void registerCourse() {
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();

        viewCourses();
        System.out.print("Enter Course ID: ");
        int courseId = sc.nextInt();

        Course selected = null;
        for (Course course : courses) {
            if (course.courseId == courseId) {
                selected = course;
                break;
            }
        }

        if (selected == null) {
            System.out.println("Course not found!");
            return;
        }

        ArrayList<Integer> studentCourses = registrations.get(studentId);
        if (studentCourses == null) {
            studentCourses = new ArrayList<>();
            registrations.put(studentId, studentCourses);
        }

        if (studentCourses.contains(courseId)) {
            System.out.println("Already registered!");
        } else if (selected.seats > 0) {
            studentCourses.add(courseId);
            selected.seats--;
            System.out.println("Registration successful!");
        } else {
            System.out.println("No seats available!");
        }
    }

    private static void viewRegistrations() {
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();

        ArrayList<Integer> studentCourses = registrations.get(studentId);
        if (studentCourses == null || studentCourses.isEmpty()) {
            System.out.println("No registrations found!");
            return;
        }

        System.out.println("\\n--- Registered Courses ---");
        for (int id : studentCourses) {
            for (Course course : courses) {
                if (course.courseId == id) {
                    course.displayCourse();
                }
            }
        }
    }

    private static void searchCourse() {
        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();

        for (Course course : courses) {
            if (course.courseId == id) {
                System.out.println("Course found:");
                course.displayCourse();
                return;
            }
        }
        System.out.println("Course not found!");
    }

    private static void cancelRegistration() {
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();
        System.out.print("Enter Course ID: ");
        int courseId = sc.nextInt();

        ArrayList<Integer> studentCourses = registrations.get(studentId);
        if (studentCourses != null
                && studentCourses.remove(Integer.valueOf(courseId))) {
            for (Course course : courses) {
                if (course.courseId == courseId) {
                    course.seats++;
                    break;
                }
            }
            System.out.println("Registration cancelled!");
        } else {
            System.out.println("Registration not found!");
        }
    }

    public static void main(String[] args) {
        addCourses();
        int choice;

        do {
            System.out.println("\\n===== COURSE REGISTRATION SYSTEM =====");
            System.out.println("1. View Courses");
            System.out.println("2. Register Course");
            System.out.println("3. View Registrations");
            System.out.println("4. Search Course");
            System.out.println("5. Cancel Registration");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Please enter a number: ");
                sc.next();
            }
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewCourses();
                    break;
                case 2:
                    registerCourse();
                    break;
                case 3:
                    viewRegistrations();
                    break;
                case 4:
                    searchCourse();
                    break;
                case 5:
                    cancelRegistration();
                    break;
                case 6:
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 6);

        sc.close();
    }
}
