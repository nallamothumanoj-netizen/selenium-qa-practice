package com.seleniumpractice;



	
		// TODO Auto-generated method stub
		
		import java.time.Duration;
		import java.time.Instant;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.chrome.ChromeDriver;
		//import io.github.bonigarcia.wdm.WebDriverManager;

		
		 //PageLoadTimeout in Selenium WebDriver?
		 
		public class class12 {
			public static void main(String[] args) throws Exception {
				//WebDriverManager.chromedriver().setup();
				WebDriver driver = new ChromeDriver();
				driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
					driver.manage().window().maximize();
				
				Instant startTime = Instant.now();
				System.out.println(startTime.toString());
				
				driver.get("https://www.hyrtutorials.com/");
				
				Instant endTime = Instant.now();
				System.out.println(endTime.toString());
				
				Duration duration = Duration.between(startTime, endTime);
				System.out.println("PageLoad time: "+duration.toMillis() + " milli seconds");
				
				System.out.println(driver.getTitle());
				driver.quit();
			}
		

	}


