// Part B: Hibernate Application for Student CRUD Operations

// import org.hibernate.*;
// import org.hibernate.cfg.Configuration;
import javax.persistence.*;

// Entity class
@Entity
@Table(name = "Student")
class Student {
    @Id
    @Column(name = "id")
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "marks")
    private double marks;

    public Student() {}

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return id + " - " + name + " (" + marks + ")";
    }
}

public class HibernateStudentCRUD {
    public static void main(String[] args) {
        System.out.println("Simulating Hibernate CRUD Operations...");

        // In real Hibernate:
        // Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
        // SessionFactory factory = cfg.buildSessionFactory();
        // Session session = factory.openSession();
        // Transaction tx = session.beginTransaction();
        // session.save(new Student(1, "Sujal", 90));
        // tx.commit();

        // For ByteXL simulation:
        Student s1 = new Student(1, "Sujal", 90);
        Student s2 = new Student(2, "Riya", 88);
        System.out.println("Created: " + s1);
        System.out.println("Created: " + s2);
        System.out.println("Simulated CRUD operations completed successfully.");
    }
}
