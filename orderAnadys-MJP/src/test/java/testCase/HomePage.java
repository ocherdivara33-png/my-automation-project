package testCase;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class HomePage {
	public static void main(String[] args) throws InterruptedException{	
	}
	
FirefoxDriver oleg=new FirefoxDriver();

@BeforeSuite
public void openWebsite() throws InterruptedException {
	oleg.get(testData.Parameters.url);
	Thread.sleep(1000);
}

@BeforeTest
public void maximizebrowser() throws InterruptedException {
	oleg.manage().window().maximize();
	Thread.sleep(1000);
}

@Test(priority=1)
public void addtoCart() throws InterruptedException {
	Thread.sleep(4000); 
	oleg.findElement(By.xpath(testData.Locators.addtoCart)).click();
}

@Test(priority=2)
public void clickBors() throws InterruptedException {
	Thread.sleep(1000);
	oleg.findElement(By.xpath(testData.Locators.clickBors)).click();
}

@Test(priority=3)
public void notAdd() throws InterruptedException {
	Thread.sleep(1000);
	oleg.findElement(By.xpath(testData.Locators.notAdd)).click();
}


}
