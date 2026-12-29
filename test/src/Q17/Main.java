package Q17;


class Hospital{
	static String name ="Abc hospital";
	
	String areaname ="mumbai";
	
	void displayInfo() {
		System.out.println(name);
		System.out.println(areaname);
	}
	
	static void showInfo() {
		System.out.println(name);
	}
	
}
public class Main {
	public static void main(String[] args) {
		Hospital hospital = new Hospital();
		hospital.displayInfo();
		Hospital.showInfo();
	}

}
