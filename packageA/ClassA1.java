package packageA;

public class ClassA1 {
	
	public void displayPublic() {
		System.out.println("public method accessed in same project but with build path can from anywhere");
	}
	
	public static void main(String [] args) {
		
		ClassA1 obj1=new ClassA1();
		obj1.displayPublic();
		
		ClassA1 obj2=new ClassA1();
		obj2.displayPrivate();
		
		ClassA1 obj3=new ClassA1();
		obj3.displaydefault();
		
		ClassA1 obj4=new ClassA1();
		obj4.displayprotected();
		
		
		
	}
	
	private void displayPrivate() {
		
		System.out.println("private method accessed only within same class");
		
	}

	void displaydefault() {
		
		System.out.println("default method can accessed within same class and package.");
	
	}
	
	void displayprotected() {
		
		System.out.println("Protected method can accessed within same class and package.In diiferent Package using inheritance");
		
	}

}
