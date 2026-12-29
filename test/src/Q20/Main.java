package Q20;


class A{
	void meth(int a , int b) {
		System.out.println(a+b);
	}
	
	void meth(int a , int b , int c) {
		System.out.println(a+b+c);
	}
}
public class Main {
	public static void main(String[] args) {
		A a = new A();
		 a.meth(10, 20);
		 a.meth(10, 20, 30);
	}
	 
}
