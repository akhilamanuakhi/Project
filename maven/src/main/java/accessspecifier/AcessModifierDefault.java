package accessspecifier;

public class AcessModifierDefault {
	void defaultMethod() {
		System.out.println("This is default");
	}

	public static void main(String[] args) {
		AcessModifierDefault a=new AcessModifierDefault();
		a.defaultMethod();

	}

}
