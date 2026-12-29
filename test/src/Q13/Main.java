package Q13;

import java.util.Iterator;
import java.util.LinkedList;

class Emp{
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
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", Sal=" + Sal + "]";
	}
	
	
	
}
public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp();
		emp.setId(1);
		emp.setName("Tom");
		emp.setSal(6500.69);
		
		
		Emp emp2 = new Emp();
		emp2.setId(2);
		emp2.setName("Tommy");
		emp2.setSal(6500.69);
		
		
		Emp emp3 = new Emp();
		emp3.setId(3);
		emp3.setName("Jerry");
		emp3.setSal(6500.69);
		
		LinkedList<Emp>emps= new LinkedList<Emp>();
		
		emps.add(emp);
		emps.add(emp2);
		emps.add(emp3);
		
		Iterator<Emp>iterator = emps.iterator();
		
		while (iterator.hasNext()) {
			Emp emp4 = (Emp) iterator.next();
			System.out.println(emp4);
		}
		
	}

}
