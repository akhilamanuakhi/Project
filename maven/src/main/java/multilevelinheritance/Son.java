package multilevelinheritance;

public class Son extends Father {
	public void sonMethod(String st) {
		System.out.println(st);
	}

	public static void main(String[] args) {
		Son s=new Son();
		s.grandfatherMethod("grand");
		s.fatherMethod("father");
		s.sonMethod("son");
		
		

	}

}
