package hibernate_hql.hibernate_hql_MovieBooking;
import java.util.*;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

/**
 * Hello world!
 *
 */


public class App 
{
    public static void main( String[] args )
    {
    	SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Movie.class)
                .addAnnotatedClass(Member.class)
                .buildSessionFactory();

        Session session = factory.openSession();
       
        Scanner sc = new Scanner(System.in);
        
        while(true)
        {
        	System.out.println("MOVIE OPERATIONS");
        	System.out.println("1.Add Movie\n2.Show Movies\n3.Search Movie\n4.Update Price\n5.Delete Movie");
            System.out.println("MEMBER OPERATIONS");
        	System.out.println("6.Add Member\n7.Show Members\n8.Search Member\n9.Delete Member");
            System.out.println("BOOKING OPERATIONS");
        	System.out.println("10.Book Ticket\n11.Cancel Ticket\n12.Booking Details\n13.Total Amount\n14.Exit");
        	
        	System.out.println("Enter the choice");
        	int ch=sc.nextInt();
        	
        	switch(ch)
        	{
     
        	case 1:
        		Transaction tx1 = session.beginTransaction();
                Movie m = new Movie();
                System.out.print("Enter Movie Id:");
                m.setMovieId(sc.nextInt());
                System.out.print("Enter Movie Name:");
                m.setMovieName(sc.next());
                System.out.print("Enter Price:");
                m.setPrice(sc.nextDouble());
                System.out.print("Enter No. of Seats:");
                m.setSeats(sc.nextInt());
                session.save(m);
                tx1.commit();
                break;
                
        	case 2:
        		Query<Movie> q1 = session.createQuery("from Movie", Movie.class);
                List<Movie> list = q1.list();
                for(Movie i : list) 
                	System.out.println(i);
                break;
                
        	case 3:
        		System.out.print("Enter id: ");
                int id = sc.nextInt();
                Query<Movie> q2 = session.createQuery("from Movie where movieId=:id", Movie.class);
                q2.setParameter("id", id);
                System.out.println(q2.uniqueResult());
                break;
                
        	case 4:
        		Transaction tx2 = session.beginTransaction();
        		System.out.print("Enter id & new price: ");
                Query q3 = session.createQuery("update Movie set price=:p where movieId=:id");
                q3.setParameter("id", sc.nextInt());
                q3.setParameter("p", sc.nextDouble());
                q3.executeUpdate();
                tx2.commit();
                break;
                
        	case 5:
        		Transaction tx3 = session.beginTransaction();
        		System.out.print("Enter id: ");
                Query q4 = session.createQuery("delete from Movie where movieId=:id");
                q4.setParameter("id", sc.nextInt());
                q4.executeUpdate();
                tx3.commit();
                break;
                
        	case 6:
        		Transaction tx4 = session.beginTransaction();
        		Member mem = new Member();
                System.out.print("Enter id :");
                mem.setMemberId(sc.nextInt());
                System.out.print("Enter name:");
                mem.setMemberName(sc.next());
                System.out.println("Enter Movie-Id");
                mem.setMovieId(sc.nextInt());
                System.out.println("Enter tickets");
                mem.setTickets(sc.nextInt());
                session.save(mem);
                tx4.commit();
                break;
                
        	case 7:
        		Query<Member> q5 = session.createQuery("from Member", Member.class);
                List<Member> list2 = q5.list();
                for(Member i : list2) 
                	System.out.println(i);
                break;
                
        	case 8:
        		System.out.print("Enter id: ");
                Query<Member> q6 = session.createQuery("from Member where memberId=:id", Member.class);
                q6.setParameter("id", sc.nextInt());
                System.out.println(q6.uniqueResult());
                break;
                
        	case 9:
        		Transaction tx5 = session.beginTransaction();
        		System.out.print("Enter id: ");
                Query<Member> q7 = session.createQuery("delete from Member where memberId=:id");
                q7.setParameter("id", sc.nextInt());
                q7.executeUpdate();
                tx5.commit();
                break;
                
        	case 10:
        		Transaction tx6 = session.beginTransaction();
        		System.out.println("Enter Movie Id & Tickets");
        		int mid=sc.nextInt();
        		int t=sc.nextInt();
        		Query<Movie> q8=session.createQuery("from Movie where movieId=:id",Movie.class);
        		q8.setParameter("id", mid);
        		Movie mov=q8.uniqueResult();
        		if(mov != null && mov.getSeats() >= t) {
                    Query q9 = session.createQuery("update Movie set seats=seats-:t where movieId=:id");
                    q9.setParameter("t", t);
                    q9.setParameter("id", mid);
                    q9.executeUpdate();
                    tx6.commit();
                    System.out.println("Booked");
                } else {
                	tx6.rollback();
                    System.out.println("Not enough seats");
                }
                break;
                
        	case 11:
        		Transaction tx7 = session.beginTransaction();
        	    System.out.print("Enter memberId: ");
        	    int id1 = sc.nextInt();
        	    Query<Member> q10 = session.createQuery("from Member where memberId=:id1", Member.class);
        	    q10.setParameter("id1", id1);
        	    Member mem2 = q10.uniqueResult();
        	    if(mem2 != null) {
        	        Query q101 = session.createQuery("update Movie set seats=seats+:t where movieId=:id");
        	        q101.setParameter("t", mem2.getTickets());
        	        q101.setParameter("id", mem2.getMovieId());
        	        q101.executeUpdate();

        	        Query q102 = session.createQuery("delete from Member where memberId=:id1");
        	        q102.setParameter("id1", id1);
        	        q102.executeUpdate();
        	        tx7.commit();
        	        System.out.println("Ticket Cancelled");

        	    } else {
        	        tx7.rollback();
        	        System.out.println("Member not found");
        	    }
        	    break;
        	
             
        	case 12:
        		Query<Member> q11 = session.createQuery("from Member", Member.class);
        		List<Member> list3 = q11.list();
        		for(Member m1 : list3) {
        		    Query<Movie> q12 = session.createQuery("from Movie where movieId=:id", Movie.class);
        		    q12.setParameter("id", m1.getMovieId());
        		    Movie mv = q12.uniqueResult();
        		    System.out.println(m1.getMemberName() + " " +
        		                       mv.getMovieName() + " " +
        		                       m1.getTickets());
        	}
        		
        	case 13:
        		Query<Double> q12 = session.createQuery("select sum(m.tickets * mv.price) " +
                        "from Member m, Movie mv where m.movieId=mv.movieId",Double.class);
                System.out.println("Total = " + q12.uniqueResult());
                break;
        		
        	case 14:
        		System.exit(0);
        		
        	}
        }
    }
 }
       
