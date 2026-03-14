package hibernatecrudskill2;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class ProductDAO {

public void insertProduct(){

Session session = HibernateUtil.getSessionFactory().openSession();
Transaction tx = session.beginTransaction();

Product p1 = new Product("Laptop","Gaming Laptop",75000,5);
Product p2 = new Product("Keyboard","Mechanical Keyboard",2000,10);

session.save(p1);
session.save(p2);

tx.commit();
session.close();

}

public void getProduct(int id){

Session session = HibernateUtil.getSessionFactory().openSession();

Product p = session.get(Product.class,id);

System.out.println(p.getName()+" "+p.getPrice());

session.close();

}

public void updateProduct(int id){

Session session = HibernateUtil.getSessionFactory().openSession();
Transaction tx = session.beginTransaction();

Product p = session.get(Product.class,id);

p.setPrice(80000);
p.setQuantity(7);

session.update(p);

tx.commit();
session.close();

}

public void deleteProduct(int id){

Session session = HibernateUtil.getSessionFactory().openSession();
Transaction tx = session.beginTransaction();

Product p = session.get(Product.class,id);

session.delete(p);

tx.commit();
session.close();

}

}