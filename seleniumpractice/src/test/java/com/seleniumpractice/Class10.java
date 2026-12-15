package com.seleniumpractice;

	
		// TODO Auto-generated method stub
import java.io.File;
import java.io.FileOutputStream;
import java.util.Base64;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


//import io.github.bonigarcia.wdm.WebDriverManager;
		

		
		 // How to capture screenshots of a web page using Selenium WebDriver?
		 
		public class Class10 {
			public static void main(String[] args) throws Exception {
				//WebDriverManager.chromedriver().setup();
				WebDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				
				driver.get("https://www.google.com/");
				
				// File
			File sourceFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
				File destFile = new File("./Screenshots/img7.jpg");
			FileUtils.copyFile(sourceFile, destFile);
			System.out.println("Screenshot saved successfully");
				
				//Bytes
				byte[] byteArr = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
				File destFile1 = new File("./Screenshots/img8.jpg");
				FileOutputStream fos = new FileOutputStream(destFile1);
				fos.write(byteArr);
				fos.close();
				System.out.println("Screenshot saved successfully");
				
				//Base64
				String base64code = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
				byte[] byteArr1 = Base64.getDecoder().decode(base64code);
				File destFile11 = new File("./Screenshots/img9.jpg");
				FileOutputStream fos1 = new FileOutputStream(destFile11);
				fos1.write(byteArr1);
				fos1.close();
				System.out.println("Screenshot saved successfully");
				
			}
		}
				
				