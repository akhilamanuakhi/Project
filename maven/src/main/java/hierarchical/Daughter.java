package hierarchical;

public class Daughter extends Father {
	public void daughterMethod(String str) {
		System.out.println("daughter method"+ " "+str);
	}

	public static void main(String[] args) {
		Daughter d=new Daughter();
		d.fatherMethod();
		d.daughterMethod("akhi");

	}

}
