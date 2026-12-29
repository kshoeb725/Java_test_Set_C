package Q7;


interface Car{
	int a =10;
	void display();
	
}

interface Bike{
	int b = 20;
	void show();
}


class Vechile  implements Car,Bike{

	@Override
	public void show() {
		// TODO Auto-generated method stub
		System.out.println("Bike Details...........");
		System.out.println(a);
		System.out.println(b);
	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("Car Details............");
		System.out.println(a);
		System.out.println(b);
	}
	
}
public class MultiLevel {
	
	public static void main(String[] args) {
		
	
	Vechile vechile = new Vechile();
	vechile.display();
	vechile.show();
	}	

}
