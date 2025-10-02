package Testng2;

import org.testng.annotations.Test;

public class A2 {
	@Test(groups = "one")
	public void a1(){
		int code  = 2;
		String name="roriya";
		System.out.println("code:"+code);
		System.out.println("name:"+name);
				
	}
	@Test(groups = "two")
	public void b1(){
		int members  = 40;
		String colour="black";
		System.out.println("members:"+members);
		System.out.println("colour:"+colour);
				

	}

}
