import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static SessionFactory sessionFactory;
    static{
        try{
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .buildSessionFactory();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public static Session getSession(){
        return sessionFactory.openSession();
    }
    public static void closeSession(){
        sessionFactory.close();
    }
}
