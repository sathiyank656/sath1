package Testing1;

import org.testng.annotations.Test;

public class priority {
	@Test(priority=0)
	public void day1() {
		System.out.println("sunday");
		
	}
	@Test(priority=3)
	public void day3() {
		System.out.println("tuesday");
	}
	@Test(priority=2)
	public void day2() {
		System.out.println("monday");
	}
	@Test(priority=1,enabled=false)
		public void day4() {
			System.out.println("wednesday");
		}
	}



