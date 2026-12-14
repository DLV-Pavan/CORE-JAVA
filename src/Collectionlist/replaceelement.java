package Collectionlist;

import java.util.ArrayList;
import java.util.ListIterator;

public class replaceelement {
	public static void main(String[] args) {
		ArrayList<Integer> al = new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		
		ListIterator<Integer> li=al.listIterator();
		while(li.hasNext()) {
			if(li.next()==20) {
				li.set(25);
			}
		}
		System.out.println(al);
	}

}
