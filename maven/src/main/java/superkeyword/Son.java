package superkeyword;

public class Son extends Mother{
	public Son(String s){
		super("Mother");
		System.out.println("This is son constructer "+ s);
		
	}

	public static void main(String[] args) {
		Son s =new Son("son");

	}

}
