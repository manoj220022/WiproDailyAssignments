package com.mk.testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

class Junit_Ex2 {

	@ParameterizedTest
	@ValueSource(ints = {1,2,3,4,5,6,7,45,23,21})
	void testEvenNumber(int number)
	{
		assertTrue(number%2==0);
	}
	
	@ParameterizedTest
	@CsvSource({ "2,3,5", "2,6,8", "3,9,12" })
	void testAddition(int a, int b, int result) {
		assertEquals(result, a + b);
	}
	
	@ParameterizedTest
		@CsvFileSource(resources="./data.csv",numLinesToSkip = 1)
		void testUsersFromFile(String name,int age)
		{
			assertNotNull(name);
			assertTrue(age>0);
		}
	
	 @ParameterizedTest
		@EnumSource(Status.class)
		void testSatausNotNull(Status status)
		{
			assertNotNull(status);
		}enum Status
	{
	ACTIVE,
	INACTIVE
	}

}
