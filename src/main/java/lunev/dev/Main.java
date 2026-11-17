package lunev.dev;

import lunev.dev.service.CourseService;
import lunev.dev.service.GroupService;
import lunev.dev.service.ProfileService;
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
        ProfileService profileService = context.getBean(ProfileService.class);
        GroupService groupService = context.getBean(GroupService.class);
        CourseService courseService = context.getBean(CourseService.class);

//        Group group1 = groupService.saveGroup("1", 2026L);
//        Group group2 = groupService.saveGroup("2", 2026L);
//        Group group3 = groupService.saveGroup("3", 2026L);

//        Student student1 = new Student("Vasya", 22, group1);
//        Student student2 = new Student("Pasha", 20, group1);
//
//        studentService.saveStudent(student1);
//        studentService.saveStudent(student2);

//        var session = sessionFactory.openSession();
//        group1 = session.get(Group.class, 1L);
//        session.close();
//
//        List<Student> studentList = group1.getStudentList();
//        studentList.forEach(System.out::println);
        System.out.println("_______________");
        groupService.findAll();
        System.out.println("________________");

        Course course1 = new Course("math-1", "math");
        Course course2 = new Course("math-2", "math");
        Course course3 = new Course("math-3", "math");

//        courseService.saveCourse(course1);
//        courseService.saveCourse(course2);
//        courseService.saveCourse(course3);

        courseService.enrollStudentToCourse(2L, 2L);
        courseService.enrollStudentToCourse(3L, 2L);

        Student student = studentService.getById(2L);
    }
}