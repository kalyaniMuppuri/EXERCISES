
class Student {
    String name;
    int rollNumber;
    int marks;

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
    }

    void calculateGrade() {
        if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 75) {
            System.out.println("Grade: B");
        } else if (marks >= 50) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: Fail");
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Kalyani";
        s1.rollNumber = 101;
        s1.marks = 95;

        s1.displayDetails();
        s1.calculateGrade();
    }
}
