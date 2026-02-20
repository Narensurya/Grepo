package abs;
import java.util.*;
import java.util.Map.Entry;

public class MapDemo {
	public static void main(String args[]) {
		Map m = new HashMap<>();
		m.put("111",19000);
		m.put("222",12000);
		m.put("333",14000);
		Collection c = m.values();
		c.forEach(x->{
			System.out.println(x);
			
		});
		System.out.println("-------------------");
		Set s=m.keySet();
		s.forEach(x->{
			System.out.println(x);
			
		});
		
		Set s1=m.entrySet();
		Iterator it =s1.iterator();
		while(it.hasNext()) {
			Entry e =(Entry)it.next();
			System.out.println(e.getKey()+":::"+e.getValue());;
			
		}
	}

}
