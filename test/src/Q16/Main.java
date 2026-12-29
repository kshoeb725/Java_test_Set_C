package Q16;

import java.awt.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

class Emp implements Comparable<Emp>{
	int id;
	String name;
	Double Sal;
	
	
	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public Double getSal() {
		return Sal;
	}


	public void setSal(Double sal) {
		Sal = sal;
	}


	@Override
	public int compareTo(Emp o) {
		// TODO Auto-generated method stub
		if(this.id < o.id) {
			return -1;
		}else if(this.id > o.id) {
			return 1;  
		}else {
			return 0;
		}
		
	}


	public Emp(int id, String name, Double sal) {
		super();
		this.id = id;
		this.name = name;
		Sal = sal;
	}


	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", Sal=" + Sal + "]";
	}
	
	


	
	
}
public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp(101,"Tom",6500.36);
		
		Emp emp2 = new Emp(102, "Jerry", 6590.63);
		
		Emp emp3 = new Emp(103, "Kin", 6590.6333);
		
		ArrayList<Emp>arrayList = new ArrayList<Emp>();
		
		arrayList.add(emp);
		arrayList.add(emp3);
		arrayList.add(emp2);
		
		System.out.println("before.................");
		Iterator<Emp>iterator = arrayList.iterator();
		while (iterator.hasNext()) {
			Emp emp4 = (Emp) iterator.next();
			System.out.println(emp4);
		}
		
		System.out.println("after..........");
		
		Iterator<Emp>iterator2 = arrayList.iterator();
		Collections.sort(arrayList);
		while (iterator.hasNext()) {
			Emp emp5 = (Emp) iterator2.next();
			System.out.println(emp5);
		}
	}

}
