package com.example.unit_testing;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;



@SpringBootTest
class UnitTestingApplicationTests {

	@Test
	void contextLoads() {
	}
    @Test
     void testapp() {
        UnitTestingApplication app = new UnitTestingApplication(); // create object of main class
        int result = app.add(2, 3); // call add method
        assertEquals(6, result); // check result
}
}


