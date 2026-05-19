package polymorphism;

public class Polymorphism {
	public void testMethod() {
		System.out.println("Polymorphism");
	}
public void testMethod(int a,int b) {
	int sum= a+b;System.out.println(sum);
}
public void testMethod(String str) {
	System.out.println("This is Test method "+ str);
}
	public static void main(String[] args) {
		Polymorphism p= new Polymorphism();
		p.testMethod();
		p.testMethod(4,6);
		p.testMethod("string");

	}

}
