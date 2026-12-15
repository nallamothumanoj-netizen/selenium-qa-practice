package com.seleniumpractice;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Base64;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class class11 {

	public static void main(String[] args) throws IOException  {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
	
	driver.get("https://www.google.com/");
		
		// File
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
	File destFile = new File("./Screenshots/img4.jpg");
		FileUtils.copyFile(sourceFile, destFile);
		System.out.println("Screenshot saved successfully");
		
		//Bytes
	TakesScreenshot takesScreenshot1 = (TakesScreenshot) driver;
		byte[] byteArr = takesScreenshot1.getScreenshotAs(OutputType.BYTES);
		File destFile1 = new File("./Screenshots/img5.jpg");
		FileOutputStream fos = new FileOutputStream(destFile1);
		fos.write(byteArr);
	fos.close();
	System.out.println("Screenshot saved successfully");
		
		//Base64
		TakesScreenshot takesScreenshot11 = (TakesScreenshot) driver;
		String base64code = takesScreenshot11.getScreenshotAs(OutputType.BASE64);
		byte[] byteArr1 = Base64.getDecoder().decode(base64code);
	File destFile11 = new File("./Screenshots/img6.jpg");
		FileOutputStream fos1 = new FileOutputStream(destFile11);
	fos1.write(byteArr1);
fos1.close();
		System.out.println("Screenshot saved successfully");
		
		driver.quit();

}




	}


