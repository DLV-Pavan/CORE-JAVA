package Collectionlist;

import java.util.ArrayList;
import java.util.ListIterator;

public class addingele {
	public static void main(String[] args) {
		ArrayList<Integer> al=new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		
		
		ListIterator<Integer> aa = al.listIterator();
		while(aa.hasNext()) {
			if(aa.next()==20) {
				aa.add(25);
				break;
				
			}
			
		}
		System.out.println(al);
		
	}

}
