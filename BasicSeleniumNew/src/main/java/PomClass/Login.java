package PomClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {

	public Login(WebDriver driver) {
		// TODO Auto-generated method stub
       PageFactory.initElements(driver , this);
	}  
       @FindBy(name="username")
       private WebElement un;
       @FindBy(name="password")
       private WebElement pass;
       @FindBy(xpath="//button[@type='submit']")
       private WebElement log;
       
       public WebElement getun() {
    	   return un;
       }
       public WebElement getpass() {
    	   return pass;
       }
       public WebElement getlog() {
    	   return log;
       }
	}

