package edu.valencia.swd2.repo;

import edu.valencia.swd2.entity.ToDoItem;
import edu.valencia.swd2.persistence.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ToDoRepository {

    public Long add(ToDoItem item) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Long id = (Long) session.save(item);
            tx.commit();
            return id;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    public List<ToDoItem> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from ToDoItem order by createdAt desc", ToDoItem.class)
                    .getResultList();
        }
    }

    public boolean deleteById(Long id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            ToDoItem item = session.get(ToDoItem.class, id);
            if (item != null) {
                session.delete(item);  
                tx.commit();
                return true;
            } else {
                if (tx != null) tx.rollback();
                return false;
            }
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

}
