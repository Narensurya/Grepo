package abs;
import java.util.*;
public class List_dem0 {
	public static void main(String args[]) {
		List<Patient> l = new ArrayList<>();
		l.add(new Patient(101,"suma","hyd","fever",new Date()));
		l.add(new Patient(101,"kiran","chn","dengue",new Date()));
		l.add(new Patient(101,"muthu","chn","piles",new Date()));
		Iterator it= l.iterator();
		while(it.hasNext()) {
			Patient p =(Patient)it.next();
			System.out.println(p.patient_id+":::"+p.name+":::"+p.doj+":::"+p.address+":::"+p.dis_name);
			
		}
	}
}
