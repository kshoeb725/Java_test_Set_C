package Q3;

class Emp{
	int id;
	String name;
	double Sal;
	public Emp(int id, String name, double sal) {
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
		Emp emp = new Emp(1, "Tom", 65.36);
		System.out.println(emp);
		
		System.out.println(emp.getClass().getName());
		System.out.println(emp.getClass());
		System.out.println(emp.getClass().getModifiers());
		System.out.println(emp.getClass().getPackage());
		System.out.println(emp.getClass().getModule());
	}
	

}
