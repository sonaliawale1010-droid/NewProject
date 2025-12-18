package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebsiteTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
WebDriver d=new ChromeDriver();
d.get("https://www.google.com/");
Thread.sleep(2000);

WebElement signup=d.findElement(By.xpath(""));
signup.click();









	}

}
