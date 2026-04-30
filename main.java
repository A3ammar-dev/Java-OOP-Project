import java.util.ArrayList;
import java.util.Scanner;

abstract class Student {
    private String name;
    private double mark;

    public Student(String name, double mark) {
        this.name = name;
        this.mark = mark;
    }

    public String getName() { return name; }
    public double getMark() { return mark; }
    public void setMark(double mark) { this.mark = mark; }

    public abstract boolean isPassed();
}

class UndergradStudent extends Student {
    public UndergradStudent(String name, double mark) {
        super(name, mark);
    }

    @Override
    public boolean isPassed() {
        return getMark() >= 60;
    }
}

class GradStudent extends Student {
    public GradStudent(String name, double mark) {
        super(name, mark);
    }

    @Override
    public boolean isPassed() {
        return getMark() >= 80;
    }
}

class RegistrationSystem {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public void updateMark(String name, double newMark) throws Exception {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                if (newMark < 0 || newMark > 100) {
                    throw new Exception("Error: Mark must be between 0 and 100.");
                }
                s.setMark(newMark);
                return;
            }
        }
        throw new Exception("Error: Student not found.");
    }

    public void displayResults() {
        for (Student s : students) {
            String status = s.isPassed() ? "Passed" : "Failed";
            System.out.println("Name: " + s.getName() + " | Mark: " + s.getMark() + " | Status: " + status);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        RegistrationSystem system = new RegistrationSystem();
        Scanner input = new Scanner(System.in);

        system.addStudent(new UndergradStudent("Ahmed", 65));
        system.addStudent(new GradStudent("Sara", 75));

        System.out.println("Current Results:");
        system.displayResults();

        try {
            System.out.print("\nEnter student name to update mark: ");
            String name = input.next();
            System.out.print("Enter new mark: ");
            double newMark = input.nextDouble();

            system.updateMark(name, newMark);
            
            System.out.println("\nUpdate Successful. New Results:");
            system.displayResults();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            input.close();
        }
    }
}
