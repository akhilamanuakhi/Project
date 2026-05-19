package polymorphism;

public class ChildMethodoverriding extends Parent {
	
	public void parentMethod(String str) {
		super.parentMethod("calling parent method");
		System.out.println("child method "+str);
	}
	public static void main(String[] args) {
		ChildMethodoverriding c=new ChildMethodoverriding();
		c.parentMethod("calling child method");
		Parent p=new ChildMethodoverriding();
		p.parentMethod("calling child method");
		
		

	}

}
