package app;

public class Main {

    
    record Student(String name, String rollNo, int marks, int age) {

        String grade() {
            switch (marks) {
                case 100:
                    return "Grade A";
                case 90:
                    return "Grade B";
                case 80:
                    return "Grade C";
                case 70:
                    return "Grade D";
                case 60:
                    return "Grade E";
                case 50:
                    return "Grade F";
                default:
                    return "Fail";
            }
        }
    }

    public static void main(String[] args) {

        Student s = new Student("Job", "23ITR066", 50, 18);

        System.out.println("Grade: " + s.grade());
        System.out.println(s);
    }
}