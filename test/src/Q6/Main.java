package Q6;

class Patient{
	int id;
	String name;
	String Address;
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
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		Address = address;
	}
	
	
	
}
public class Main {
	public static void main(String[] args) {
		Patient patient = new Patient();
		patient.setId(1);
		patient.setName("Tom");
		patient.setAddress("Mumbai");
		
		System.out.println(patient.getId());
		System.out.println(patient.getName());
		System.out.println(patient.getAddress());
	}

}
