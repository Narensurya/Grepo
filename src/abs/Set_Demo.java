package abs;
import java.util.*;

public class Set_Demo {
	public static void main(String args[]) {
		Set<Doctors> s = new HashSet<>();
		s.add(new Doctors(101,"heart","suma","111111",new Date()));
		s.add(new Doctors(101,"ent","kumar","238752",new Date()));
		s.add(new Doctors(101,"fever","senu","238653",new Date()));
		s.add(new Doctors(101,"mental","venkat","0972323",new Date()));
		System.out.println(s);
		s.forEach(x->{
			Doctors d = (Doctors)x;
			System.out.println(d.did+":::"+d.dname+":::"+d.phno+":::"+d.spec);
		
		for(Doctors d2 :s) {
			System.out.println(d2.did+":::");
		}
		});
	}
	
	

}
