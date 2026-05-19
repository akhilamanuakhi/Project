package accessspecifier;

public class ProtectedAcessmodifier {
	protected void protectMethod() {
		System.out.println("protected acessmodifier");
		
	}

	public static void main(String[] args) {
		ProtectedAcessmodifier a= new ProtectedAcessmodifier();
		a.protectMethod();
		
		

	}

}
