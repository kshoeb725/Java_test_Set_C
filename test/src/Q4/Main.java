package Q4;

import java.io.IOException;

class A {
	void meth() throws IOException {
		IOException exception = new IOException();
		throw exception;
	}
}

class B extends A {
	void meth1() throws IOException {
		B b = new B();
		b.meth();
		
	}
}
class C extends B{
	void meth3() {
		C c = new C();
		try {
			c.meth1();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
public class Main {
	public static void main(String[] args) {
		C c = new C();
		c.meth3();
	}

}
