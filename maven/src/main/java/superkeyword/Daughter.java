package superkeyword;

public class Daughter extends Father{
	public void fatherMethod() {
		System.out.println("This is Daughter");
		super.fatherMethod();
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Daughter d=new Daughter();
		d.fatherMethod();

	}

}
