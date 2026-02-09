import org.hibernate.Session;

public class HibernateDemoMain {
    public static void main(String[] args) {
        Session session=HibernateUtil.getSession();
        try{
            //we don't need to pass "id" value if we using Generated value annotation
            //in entity of UserClassHibernate as it auto generated it
            //and in that case constructor with single parameter will be called
            UserClassHibernate user=new UserClassHibernate(1L,"Alice");
            session.beginTransaction();
            session.persist(user);
            session.getTransaction().commit();
            System.out.println("User Saved:"+user.getId());
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            HibernateUtil.closeSession();
        }
    }
}
