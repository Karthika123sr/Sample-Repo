package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class ArrayListSample {

	public static void main(String[] args) {
		ArrayList<String> fruits=new ArrayList<String>();
		fruits.add("Apple");
		fruits.add("Orange");
		fruits.add("Kiwi");
		System.out.println(fruits);
		//for(int i=0;i<fruits.size();i++) {
			//System.out.println(fruits.get(i));
		//}
		//for(String f:fruits) {
			//System.out.println(f);
			
		//}
		
		Collections.sort(fruits);
		Iterator<String> it=fruits.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		System.out.println(fruits.get(1));
		fruits.set(1,"Grapes");
		System.out.println(fruits);
		fruits.remove(2);
		System.out.println(fruits);
		System.out.println(fruits.size());
		fruits.clear();
		System.out.println(fruits);//
		
		
		
		
		
	
		
		
		// TODO Auto-generated method stub

	}

}
