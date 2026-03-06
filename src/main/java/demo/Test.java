package demo;
import org.hibernate.cfg.Configuration; 
import org.hibernate.*;
public class Test {

	public static void main(String[] args) {
		try
		{
			Configuration con=new Configuration().configure(); 
			 SessionFactory sf=con.buildSessionFactory(); 
			 Session s=sf.openSession(); 
			 Transaction t=s.beginTransaction();
			 
			/* Book ob1=new Book(); 
			 ob1.setBno(101); 
			 ob1.setBname("Java"); 
			 ob1.setBprice(2000.0f);
			 
			 s.persist(ob1);
			 t.commit();*/
			 Book b=s.find(Book.class,101); 
			 System.out.println(b);
			 
			 b.setBname("dotnet"); 
			 s.merge(b);//s.update(b);
			 t.commit();
			 
			 
		}
		catch(Exception e)
		{
		
		}

	}

}
