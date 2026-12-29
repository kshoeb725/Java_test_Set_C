package Q19;

class A{
	int a =10;
	static int c = 60;
	void meth() {
		int b =20;
		System.out.println("local varaiable"+b);
		System.out.println("Global varaiable"+a);
		System.out.println("static varaiable "+c);
	}
}

public class Main {
	
	public static void main(String[] args) {
		A a = new A();
		a.meth();
	}

}
