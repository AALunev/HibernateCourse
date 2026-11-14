package lunev.dev;

import lunev.dev.service.StudentService;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.LocalDateTime;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("lunev.dev");

        SessionFactory sessionFactory = context.getBean(SessionFactory.class);

        StudentService studentService = context.getBean(StudentService.class);

        Student student1 = new Student("Vasya", 22);
        Student student2 = new Student("Pasha", 20);

        studentService.saveStudent(student1);
        studentService.saveStudent(student2);

        System.out.println(studentService.getById(1L));
        System.out.println(studentService.getById(2L));

        studentService.deleteStudent(1L);

        System.out.println(studentService.findAll());

        Profile profile1 = new Profile("My bio", LocalDateTime.now(), student1);

        Session session = sessionFactory.openSession();
        session.beginTransaction();
        session.persist(profile1);
        session.getTransaction().commit();

        session.close();

        session = sessionFactory.openSession();

//        profile1 = session.get(Profile.class, 1L);
        student1 = session.get(Student.class, 1L);
        session.beginTransaction();
//        session.remove(profile1);
        session.remove(student1);
        session.getTransaction().commit();
        session.close();

    }
}