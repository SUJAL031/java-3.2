// Part A: Dependency Injection using Spring Java-based Configuration

import org.springframework.context.annotation.*;

// Dependent class
class Course {
    public void showCourse() {
        System.out.println("Enrolled in Java Spring Development Course.");
    }
}

// Dependent consumer class
class Student {
    private Course course;

    // Constructor Injection
    public Student(Course course) {
        this.course = course;
    }

    public void displayInfo() {
        System.out.println("Student is successfully injected with Course dependency!");
        course.showCourse();
    }
}

// Configuration class
@Configuration
class AppConfig {
    @Bean
    public Course course() {
        return new Course();
    }

    @Bean
    public Student student() {
        return new Student(course());
    }
}

public class SpringDIExample {
    public static void main(String[] args) {
        System.out.println("Simulating Spring Dependency Injection using Java-based Config...");

        // In real Spring app:
        // AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        // Student s = context.getBean(Student.class);
        // s.displayInfo();

        // For ByteXL simulation:
        Course c = new Course();
        Student s = new Student(c);
        s.displayInfo();

        System.out.println("DI simulation successful!");
    }
}
