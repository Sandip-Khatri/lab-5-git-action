package com.example.unit_testing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UnitTestingApplication {

	public static void main(String[] args) {
		SpringApplication.run(UnitTestingApplication.class, args);
	}

    // This is the method we want to test
    public int add(int a, int b) {
        return  a + b;
}
}
//echo "# lab-5-git-action" >> README.md
//git init
//git add README.md
//git commit -m "first commit"
//git branch -M main
//git remote add origin https://github.com/Sandip-Khatri/lab-5-git-action.git
//git push -u origin main