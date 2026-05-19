package hierarchical;

public class Son extends Father{
	public void sonMethod(String name) {
		System.out.println("son method"+ " "+name);
	}

	public static void main(String[] args) {
	
		Son son=new Son();
		son.fatherMethod();
		son.sonMethod("aiden");
	}

}
