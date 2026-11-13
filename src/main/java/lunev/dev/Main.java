package lunev.dev;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("lunev.dev");
        SessionFactory sessionFactory = context.getBean(SessionFactory.class);

        Session session = sessionFactory.openSession();

        Student student1 = new Student("Vasya", 22);
        Student student2 = new Student("Pasha", 20);

        session.beginTransaction();
        session.persist(student1);
        session.persist(student2);
        session.getTransaction().commit();

        session.close();

        session = sessionFactory.openSession();
        student1 = session.merge(student1);

        session.beginTransaction();
        student1.setName("Dima");

        session.detach(student1);
        student1.setAge(30);

        session.getTransaction().commit();

        session.close();

//        Student studentById1 = session.get(Student.class, 1);
//        System.out.println("student1: " + studentById1.toString());
//
//        Student studentById2 = session.createQuery(
//                "SELECT s from Student s where s.id = :id", Student.class)
//                        .setParameter("id", 2)
//                                .getSingleResult();
//        System.out.println("student2: " + studentById2.toString());
//
//        Update
//        session.beginTransaction();
//        Student studentForUpdate = session.get(Student.class, 1);
//        studentForUpdate.setAge(30);
//        studentForUpdate.setName("Dima");
//
//        session.getTransaction().commit();

//        Delete
//        session.beginTransaction();
//        Student studentForDelete = session.get(Student.class, 2);
//        session.remove(studentForDelete);

//        Other way to delete
//        session.createQuery("DELETE FROM Student s where s.id = 2")
//                .executeUpdate();
//        session.getTransaction().commit();

//        удаление через SQL запрос
//        session.createNativeQuery("delete from students s where s.id = 2")
//                        .executeUpdate();

//        Поиск всех студентов в БД
//        List<Student> allStudents = session
//                .createQuery("SELECT s FROM Student s", Student.class)
//                        .list();
//
//        Поиск по полю
//        Student studentByName = session.createQuery(
//                        "SELECT s from Student s where s.name = :name", Student.class)
//                .setParameter("name", "Pasha")
//                .getSingleResult();
//        System.out.println("Student by name: " + studentByName.toString());
//
//        session.beginTransaction();
//        Student student3 = new Student("Pasha", 20);
//        session.persist(student3);
//        session.getTransaction().commit();

//        session.close();
    }
}