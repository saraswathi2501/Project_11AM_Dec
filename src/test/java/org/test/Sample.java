package org.test;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Sample extends BaseClass{
public static void main(String[] args) throws IOException {

	chromeBrowser();
	maximize();
	waitt(10);
	url("https://www.facebook.com/");
		
	LoginPage l=new LoginPage();
	
	sendkey(l.getUser(), "sara");
	
	sendkey(l.getPass(), "12345");
	
	//click(l.getBtn());
	
	System.out.println("--Tests--");
	System.out.println("Test1");
	System.out.println("Test2");
	System.out.println("Test3");
}
}
