package collections;

import java.util.ArrayList;
import java.util.Iterator;

public class NonGenericArrayList {

	public static void main(String[] args) {
		ArrayList list=new ArrayList();
		list.add("Apple");
		list.add(2);
		list.add(2.3);
		
		Iterator it=list.iterator();
		while(it.hasNext()) {
			System.out.println(it.next())
			;
		}
		ArrayList<Integer> num=new ArrayList<Integer>();
		num.add(3);
		num.add(4);
		num.add(5);
		for(int i:num) {
			System.out.println(i);
		}
		
		
		// TODO Auto-generated method stub

	}

}
