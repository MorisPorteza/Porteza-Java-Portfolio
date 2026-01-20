// Superclass Person
class Person { 
    protected String name;
    protected int age;
    protected String gender;

    public Person(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
    }
}

// Subclass Student, Student IS-A Person
class Student extends Person {
    private String studentId;

    public Student(String name, int age, String gender, String studentId) {
        super(name, age, gender);
        this.studentId = studentId;
    }

    public void displayStudent() {
        System.out.println("--- Student Information ---");
        displayInfo();
        System.out.println("Student ID: " + studentId);
    }
}

// Subclass Teacher, Teacher IS-A Person
class Teacher extends Person {
    private String department;
    private Course[] courses; // Aggregation: Teacher has Courses

    public Teacher(String name, int age, String gender, String department, Course[] courses) {
        super(name, age, gender);
        this.department = department;
        this.courses = courses;
    }

    public void displayTeacher() {
        System.out.println("--- Teacher Information ---");
        displayInfo();
        System.out.println("Department: " + department);
        System.out.println("Courses Handled:");
        for (Course c : courses) {
            System.out.println("    " + c.toString());
        }
    }
}

class Course {
    private String courseCode;
    private String courseName;

    public Course(String courseCode, String courseName) {
        this.courseCode = courseCode;
        this.courseName = courseName;
    }

    public void displayCourse() {
        System.out.println(courseCode + " - " + courseName);
    }

    @Override
    public String toString() {
        return courseCode + " - " + courseName;
    }
}

public class TeacherStudentAssignment {
    public static void main(String[] args) {
        
        System.out.println("✧══꒰ა 𝓢𝓬𝓱𝓸𝓸𝓵 𝓜𝓪𝓷𝓪𝓰𝓮𝓶𝓮𝓷𝓽 𝓢𝔂𝓼𝓽𝓮𝓶 ໒꒱══✧");
        System.out.println("\n⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀   ⠀⡀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡠⠴⢚⣛⣭⡓⣆⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⢀⡴⢒⣊⣭⣴⣶⠿⠟⠛⠻⣿⣌⠳⡀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠸⣟⢿⣽⡉⢡⣤⠶⠦⣤⡀⠈⢻⣷⡙⠒⠲⢤⡄⠀");
        System.out.println("⠀⠀⠀⠀⠀⡞⣹⣤⣽⣿⣿⠂⠀⠀⠙⣿⢀⣠⣽⣿⡏⠙⢶⡙⣆");
        System.out.println("⠀⠀⠀⠀⢸⢃⡏⠀⠀⠉⠉⠉⠛⠒⠶⠿⣿⣏⡉⡄⣿⢠⢸⠇⡏");
        System.out.println("⠀⠀⠀⠀⡟⣸⠁⣼⠃⣼⣰⣲⣦⣤⡀⠀⠀⣸⣷⠀⣯⡿⢾⢄⡇");
        System.out.println("⠀⠀⠀⢸⢃⡏⠀⠛⠃⠃⢿⡿⣼⣿⣿⣻⠀⣟⡏⣽⠶⠖⠒⠛⠁");
        System.out.println("⠀⠀⠀⡞⣸⠃⣄⣀⡀⠀⠀⠀⠀⠈⠉⠉⢰⢿⢡⡇⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⢠⢃⡟⢸⠉⢳⢉⣉⡓⣒⠢⠤⢄⠀⣾⡟⢸⠁⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⡼⣸⠃⣎⡠⠜⡏⠁⣸⠉⠓⠐⢺⣤⣿⠇⡿⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⢰⢏⡏⢰⠹⠀⡠⠭⢭⠀⣶⡄⠐⡏⣹⣿⢸⠇⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⡼⣸⠃⡎⠀⡞⠁⠀⠀⢣⠻⠁⢸⠁⣿⡏⡾⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⢠⡇⣟⣀⡉⠙⠒⠒⠦⠤⢅⣀⣀⡜⢸⣻⢁⡇⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⢇⠿⠭⣭⣝⣛⣒⠶⠦⢤⣤⣀⣁⡿⡟⣸⠁⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠈⠙⠓⠒⠶⠬⠭⣭⣙⣛⣒⠶⠯⢷⢇⡏⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⠉⠙⠛⠒⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀");

        // Student Information
        System.out.println("\n⊱ ─── 1. 𝓓𝓲𝓼𝓹𝓵𝓪𝔂𝓲𝓷𝓰 𝓢𝓽𝓾𝓭𝓮𝓷𝓽 𝓘𝓷𝓯𝓸𝓻𝓶𝓪𝓽𝓲𝓸𝓷 ─── ⊰");
        Student s = new Student("Ana Santos", 19, "Female", "S1023");
        s.displayStudent();
        System.out.println();

        // Teacher Information
        System.out.println("⊱ ─── 2. 𝓓𝓲𝓼𝓹𝓵𝓪𝔂𝓲𝓷𝓰 𝓣𝓮𝓪𝓬𝓱𝓮𝓻 𝓘𝓷𝓯𝓸𝓻𝓶𝓪𝓽𝓲𝓸𝓷 ─── ⊰");
        Course c1 = new Course("CS101", "Programming Fundamentals");
        Course c2 = new Course("CS102", "Object-Oriented Programming");
        Course[] teacherCourses = { c1, c2 };
        Teacher t = new Teacher("Mr. Dela Cruz", 45, "Male", "Computer Studies", teacherCourses);
        t.displayTeacher();
        System.out.println();

        // Course
        System.out.println("⊱ ─── 3. 𝓓𝓲𝓼𝓹𝓵𝓪𝔂𝓲𝓷𝓰 𝓽𝓱𝓮 𝓒𝓸𝓾𝓻𝓼𝓮 ─── ⊰");
        c1.displayCourse();
    }
}

// Submitted by: Porteza, Moris L. (BSCS-2D)

// AI Model: GPT-5 (ChatGPT)

// AI Prompt:
// You are a Java Programmer tasked by a school to develop a simple program that manages its people and resources. 
// In this school, all individuals are considered Persons but there are two specific types: Students and Teachers. 
// Each Teacher is responsible for handling one or more Courses, and every Course has both a name and a code. 
// Your task is to design and implement a Java program that models this system using the principles of inheritance and aggregation. 
// I will be providing the program requirements one by one, so make sure to carefully follow each instruction 
// and gradually build the program as new features are introduced. 
// All classes must be contained within a single file named TeacherStudentAssignment.java. 
// Ensure that the code compiles and runs correctly after every update. 
// After completing each requirement, include a clear explanation of how inheritance 
// was implemented through the use of the 'extends' keyword. 
// Also describe how the IS-A and HAS-A relationships are represented in the class design.
// Keep your explanations simple and beginner-friendly.

// Transaction ID: https://chatgpt.com/share/69070b81-9f00-8013-8e10-be78aea09f55 

// Text style generated using: https://boldtext.online/
// Text art sourced from: https://emojicombos.com/book-text-art
// Line art sourced from: https://emojicombos.com/border
