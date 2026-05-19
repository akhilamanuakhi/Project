package accessspecifier;

public class AcessModifierPrivate {
	private void add(int a,int b) {
		int add = a+b;
		System.out.println(add);
	}

	public static void main(String[] args) {
		AcessModifierPrivate a= new AcessModifierPrivate();
		a.add(4, 6);

	}

}
