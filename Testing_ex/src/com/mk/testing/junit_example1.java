package com.mk.testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


class evenOrOdd{
	
	public boolean isEven(int x) {
		return x%2==0;
	}
}



class add2Number{
	int add2Num(int a, int b) {
		return a+b;
	}
}

class sub2Number{
	int sub2Num(int a, int b) {
		return a-b;
	}
}



class junit_example1 {

	@Test
	@DisplayName("this demo testcase")
	@Disabled
	void test() {

		System.out.println("hello mk");
	}
	
	@Test
	@DisplayName("assertEquals(actualValue,expectedValue);")
	
	
	void test2values()
	{
		int actualValue = 3;
		int expectedValue = 3;
		
		int unExceptedValue = 3;
		
		//1--------->5,3
		assertEquals(actualValue,expectedValue);
		
		
		//for Failures
		//2---------->3,3
//		assertNotEquals(unExceptedValue, actualValue);
		
	}
	
	@Test
	@DisplayName("add 2 number")
	void test2NumberAdding() {
		
		add2Number add = new add2Number();
		int actualAddNumber = add.add2Num(2,3);
		
		int exceptedValues=5;
		
		assertEquals(actualAddNumber, exceptedValues);
	}
	
	@Test
	@DisplayName("sub 2 number")
	void test2NumberSub() {
		
		sub2Number sub = new sub2Number();
		int actualSubNumber = sub.sub2Num(8,3);
		
		int exceptedValues=5;
		
		assertEquals(actualSubNumber, exceptedValues);
	}

	@Test
	@DisplayName("assertTrue for Even or odd")
	void checkEvenOrOdd() {
		evenOrOdd e = new evenOrOdd();
		assertTrue(e.isEven(4));
		
		
		//for Failures
//		assertFalse(e.isEven(4));

	}
	
	@Test
	void testObjectCreation()
	{
		String str=new String("hello");
		assertNotNull(str);
		
		
		//for Failures
//		String str2="rk";
//		assertNull(str2);
		
	}
	
	//testFixtures
	
//	@BeforeAll
//	@BeforeEach
//	@AfterAll
//	@AfterEach
	
	@BeforeAll
	static void testObjectCreation2() {
		
		System.out.println("i am starting Before All !!! befor each every test i call first");
	}
	
	
	@BeforeEach
	 void testObjectCreation3() {
		
			System.out.println("i am starting Before Each !!! befor each every test i call first");
		}
	
	@AfterAll
	 static void testObjectCreation4() {
		
			System.out.println("i am starting After All !!! befor each every test i call first");
		}
	
	@AfterEach
	 void testObjectCreation5() {
		
			System.out.println("i am starting After Each !!! befor each every test i call first");
		}
	
	
	@Test
	@DisplayName("Test All Details")
	void testAllDetails() {
		String name = "mk";
		int age = 24;
		String city = "KKD";
		
		assertAll("User Details",
				
				()->assertEquals("mk", name),
				()->assertTrue(age>20),
				()->assertNotNull(city));
	}
	
	@Test
	@DisplayName("Test Dvide By Zero")
	void testDivideByZero() {
		assertThrows(Exception.class,
				()->
		
				{
					int result = 10/0;
				});
	}
	
	
}
	

