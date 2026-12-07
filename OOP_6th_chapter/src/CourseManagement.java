import java.util.Date;

class Student {
    public long ID;
    public String Name;
    public String Program;

    public Student(long id, String name, String program) {
        this.ID = id;
        this.Name = name;
        this.Program = program;
    }

    public void display() {
        System.out.println("Student ID: " + ID + " | Name: " + Name + " | Program: " + Program);
    }
}

class Instructor {
    public long ID;
    public String Name;
    public String Department;
    public String Title;

    public Instructor(long id, String name, String department, String title) {
        this.ID = id;
        this.Name = name;
        this.Department = department;
        this.Title = title;
    }

    public void display() {
        System.out.println("Instructor ID: " + ID + " | Name: " + Name + " | Dept: " + Department + " | Title: " + Title);
    }
}

class Course {
    public long ID;
    public String Syllabus;
    public String Title;
    public String Credits;
    public String Prerequisite;

    public Course(long id, String syllabus, String title, String credits, String prerequisite) {
        this.ID = id;
        this.Syllabus = syllabus;
        this.Title = title;
        this.Credits = credits;
        this.Prerequisite = prerequisite;
    }

    public void display() {
        System.out.println("Course ID: " + ID + " | Title: " + Title + " | Credits: " + Credits + " | Prereq: " + Prerequisite);
    }
}

class CourseOffering {
    public long StudentID;
    public long InstructorID;
    public long CourseID;
    public Date Time;
    public int SectionNo;
    public int RoomId;
    public int Year;
    public String Semester;

    public CourseOffering(Student student, Instructor instructor, Course course, Date time, int sectionNo, int roomId, int year, String semester) {
        this.StudentID = student.ID;
        this.InstructorID = instructor.ID;
        this.CourseID = course.ID;
        this.Time = time;
        this.SectionNo = sectionNo;
        this.RoomId = roomId;
        this.Year = year;
        this.Semester = semester;
    }

    public void displayOffering() {
        System.out.println("Course Offering -> CourseID: " + CourseID + " | StudentID: " + StudentID +
                " | InstructorID: " + InstructorID + " | Section: " + SectionNo +
                " | Room: " + RoomId + " | Term: " + Semester + " " + Year + " | Time: " + Time);
    }
}

public class CourseManagement {
    public static void main(String[] args) {
        Student s1 = new Student(20231001L, "Ahosun", "CSE");
        Instructor i1 = new Instructor(5001L, "Dr. Rahman", "CSE", "Associate Professor");
        Course c1 = new Course(2101L, "Classes, Inheritance, Polymorphism", "Object Oriented Programming", "3.0", "Structured Programming");

        CourseOffering offering = new CourseOffering(s1, i1, c1, new Date(), 1, 304, 2026, "FA");

        s1.display();
        i1.display();
        c1.display();
        offering.displayOffering();
    }
}