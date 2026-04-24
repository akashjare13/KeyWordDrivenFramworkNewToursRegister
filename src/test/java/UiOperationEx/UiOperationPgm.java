package UiOperationEx;

import java.util.Properties;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class UiOperationPgm {

	WebDriver driver;

	public UiOperationPgm(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
	}

	public void perform(Properties p, String Operation, String objectName, String objecType, String value)
			throws Exception {
		System.out.println("");
		switch (Operation) {
		case "gotourl":
			driver.get(p.getProperty(value));
			break;
		case "click":
			driver.findElement(this.getObject(p, objectName, objecType)).click();
			break;
		case "settext":
			driver.findElement(this.getObject(p, objectName, objecType)).sendKeys(p.getProperty(value));
			break;
		case "gettext":
			String actualText =driver.findElement(this.getObject(p, objectName, objecType)).getText();
			Assert.assertEquals(actualText, value, "Text is not matched");
			break;
		default:
			break;
		}

	}

	private By getObject(Properties p, String objectName, String objectType) throws Exception {
		// find By xpath
		if (objectType.equalsIgnoreCase("xpath")) {
			return By.xpath(p.getProperty(objectName));
		}
		// find By id
		else if (objectType.equalsIgnoreCase("id")) {
			return By.id(p.getProperty(objectName));
		}
		// find By name
		else if (objectType.equalsIgnoreCase("name")) {
			return By.name(p.getProperty(objectName));
		}
		// Find by link
		else if (objectType.equalsIgnoreCase("link")) {
			return By.linkText(p.getProperty(objectName));
		}
		// Find by PartialLink
		else if (objectType.equalsIgnoreCase("partialLink")) {
			return By.partialLinkText(p.getProperty(objectName));
		} else {
			throw new Exception("Wrong Object Type");
		}

	}

}
