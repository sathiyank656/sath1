package Testng2;

import org.testng.annotations.Test;

public class A1 {
	@Test(groups = "one")
	public void a1(){
		int code  = 12;
		String name="sathiya";
		System.out.println("code:"+code);
		System.out.println("name:"+name);
				
	}
	@Test(groups = "two")
	public void b1(){
		int members  = 20;
		String colour="pink";
		System.out.println("members:"+members);
		System.out.println("colour:"+colour);
				

	}
}
