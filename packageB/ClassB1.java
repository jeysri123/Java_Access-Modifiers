package packageB;

import packageA.ClassA1;

public class ClassB1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ClassA1 obj=new ClassA1();
		obj.displayPublic();
		
//		ClassA1 obj3=new ClassA1();
//		obj3.displaydefault();  default method accessed in same class and same package
		
//		ClassA1 obj4=new ClassA1();
//		obj4.displayprotected();   protected method can accessed in different package using inheritance

	}

}
