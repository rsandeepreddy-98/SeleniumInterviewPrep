package com.InterviewPrep;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

interface SearchContext{
/* SearchContext is an root interface in selenium which has two abstract methods
 * 		FindElement & findElements.
 */
	 List<WebElement> findElements(By by);
/*Returns n empty list if nothing matches*/
	  WebElement findElement(By by);
/*Return NoSuchElementException If no matching elements are found*/
	
}

class WebDrivers implements SearchContext{

	@Override
	public List<WebElement> findElements(By by) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public WebElement findElement(By by) {
		// TODO Auto-generated method stub
		return null;
	}
	
}
public class WebDriverHierarchy {

	public void earlierVersionDriverImplementation() {
		/*Earlier we need to install specific driver version which matches our browser
		version. and Pass that driver location into the project*/
		System.setProperty("webdriver.chrome.driver", "LocationofDrivers");
		WebDriver driver = new ChromeDriver();
		driver.get("applicaitonUrl");
	}
	
	@Test
	public void WebDriverImplementationLatest() {
		/*Now in the latest version we no need to install any driver.. we just need
		to add dependecnies and good to go.*/

/*WebDriver is an Interface which extends SearchContext interface..So that those t
 * two methods which can also be accessed */
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com");//Invoke application url:
		driver.getPageSource();
		driver.getTitle();
		driver.getWindowHandle();
		driver.getWindowHandles();
		driver.getCurrentUrl();
		
		//Another methods available in WebDriver.To find elements
		driver.findElement(By.xpath(""));
		List<WebElement>allElememnts = driver.findElements(By.xpath(""));
		
	/*For Maximize & Minimize*/ 
	//Manage is coming from OPTIONS(Interface)
		driver.manage().window().maximize();
		driver.manage().window().minimize();
		driver.manage().window().fullscreen();
		driver.manage().window().getPosition();//Return type is Point.
		driver.manage().window().getSize();//Return type is Dimension.
		driver.manage().addCookie(null);
		driver.manage().getCookieNamed("");
		Set<Cookie> c = driver.manage().getCookies();
		
	/*Implicit timeout syntax*/
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		Duration d = driver.manage().timeouts().getImplicitWaitTimeout();
		d.getSeconds();
		driver.manage().timeouts().getPageLoadTimeout();
		driver.manage().timeouts().getScriptTimeout();
	/*For Browser Navigation.*/
	driver.navigate().to("");//pass url -- Navigation is an interface.
	driver.navigate().forward();//forward method
	driver.navigate().back();//go to backward
	driver.navigate().refresh();//will refresh the page.
	
	
	/*For browser handling*  SwitchTo is from TargetLocator-- interface*/
	WebElement s= driver.switchTo().activeElement();//return type is webelement.
	driver.switchTo().alert().getText();
	driver.switchTo().alert().accept();
	driver.switchTo().alert().dismiss();
	driver.switchTo().alert().sendKeys("");
	driver.switchTo().frame(0);//int,framename,
	driver.switchTo().frame("");//acceptsString
	driver.switchTo().frame(s);//Webelement
	driver.switchTo().defaultContent();//To come out of frame Window.
	driver.switchTo().parentFrame();
	driver.switchTo().newWindow(WindowType.TAB);
	driver.switchTo().newWindow(WindowType.WINDOW);
	
	
	driver.close();
	driver.quit();
	
	
		
		
		
		
		
	}
}
