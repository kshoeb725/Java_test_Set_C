package Q7;

class A{
	int a = 10;
	void meth() {
		
		System.out.println("Parent Class");
	}
}

class B extends A{
	@Override
	void meth() {
		// TODO Auto-generated method stub
		System.out.println("Child Class");
		System.out.println(a);
	}
}

public class Single {
	public static void main(String[] args) {
		A a = new A();
		a.meth();
		
		System.out.println("------------------------------");
		B b = new B();
		b.meth();
		
	}
	

}
