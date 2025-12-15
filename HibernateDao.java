package hibernate;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class HibernateDao {
    public void addBook(Books b)  {
        Session session=HibernateUtil.getSf().openSession();
        Transaction tx= session.beginTransaction();

        session.persist(b);
        tx.commit();
        session.close();

    }
    public List<Books> getAllBooks() throws HibernateException {
        Session session =HibernateUtil.getSf().openSession();
        List<Books> list= session.createQuery("FROM Books ",Books.class).list();
        session.close();
        return list;
    }
    public Books getBookById(int id){
        Session session=HibernateUtil.getSf().openSession();
        return session.get(hibernate.Books.class,id);
    }
    public void updateBook(Books book){
        Session session=HibernateUtil.getSf().openSession();
        session.merge(book);
        Transaction tx=session.beginTransaction();
        tx.commit();
        session.close();
    }
    public void deleteBook(int id){
        Session session=HibernateUtil.getSf().openSession();
        Books book=session.get(hibernate.Books.class,id);
        session.remove(book);
        Transaction tx=session.beginTransaction();
        tx.commit();
        session.close();
    }

}
