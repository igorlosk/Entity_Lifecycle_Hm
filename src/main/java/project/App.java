package project;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App {

    public static void main(String[] args) {

        EntityManagerFactory factory = Persistence
                .createEntityManagerFactory("myPU");
        EntityManager em = factory.createEntityManager();

        System.out.println("Создается в памяти: transient");
        User user = new User("Igor", "igor@losku.ru");

        em.getTransaction().begin();
        System.out.println("сохраняется: persistent");
        em.persist(user);

        System.out.println("отсоединяется: detached");
        em.detach(user);

        User mergedUser = em.merge(user);
        System.out.println("удаляется: removed");
        em.remove(mergedUser);

        em.getTransaction().commit();
        em.close();

    }
}
