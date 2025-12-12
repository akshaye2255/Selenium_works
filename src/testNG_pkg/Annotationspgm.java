package testNG_pkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Annotationspgm {
@BeforeTest
public void  beforetestmethd() {
	  System.out.println("@BeforeTest method");
}

 @BeforeMethod
 public void beforemethodmthd() {
	 System.out.println("@Beforemethod method");
 }
 
 @Test
 public void method1() {
	 System.out.println("@Test method1");
 }
 
 @Test
 public void method2() {
	 System.out.println("@Test method2");
 }
 
 @Test
 public void method3() {
	 System.out.println("@Test method3");
 }
 
 @AfterMethod
 public void aftermethodmethd() {
	 System.out.println("@Aftermethod method");
 }
 
 @AfterTest
 public void Aftertestmethd() {
	 System.out.println("@Aftertest method");
 }
}