package Contacts;

import com.aventstack.extentreports.Status;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericutility.BaseClass;
import genericutility.ListenersUtility;
import objectrepositary.HomePage;

@Listeners(ListenersUtility.class)
public class TC_VT_001_Contacts_Test extends BaseClass{
	@Test
	public void clickOnContacts() {
		HomePage hp = new HomePage();
		hp.getContactsLink().click();
		Assert.assertTrue(driver.getTitle().contains("Contacts"),"Contacts page is not displayed");
		test.log(Status.PASS, "Contacts Page is displayed");
	}
}
