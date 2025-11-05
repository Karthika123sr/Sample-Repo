package collections;

import java.util.HashSet;
import java.util.Set;

public class SetSample {

	public static void main(String[] args) {
		Set<String> s=new HashSet<>();
		s.add("green");
		s.add("yellow");
		s.add("black");
		s.add("GREEN");
		s.add("green");
		s.remove("GREEN");
		//System.out.println(s);
		//System.out.println(s.contains("Red"));
		Set<String> s1=new HashSet<>();
		s1.add("Pink");
		s1.addAll(s);
		s1.add("Orange");
		//System.out.println(s1);
		System.out.println(s1.isEmpty());
		s1.retainAll(s);
		System.out.print(s1);
		System.out.print(s);
		s1.add("pink");
		s.add("orange");
		System.out.println(s1.containsAll(s));
		s1.removeAll(s);
		System.out.print(s1);
		
		// TODO Auto-generated method stub

	}

}
