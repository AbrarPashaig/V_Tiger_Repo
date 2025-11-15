package Organizations;


import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericutility.BaseClass;
import genericutility.ListenersUtility;
import objectrepositary.HomePage;
@Listeners(ListenersUtility.class)
public class TC_VT_001_Organizations_Tets extends BaseClass{
	@Test
	public void clickOnOrgabization() {
		HomePage hp=new HomePage();
		hp.getOrganizationsLink().click();
		Assert.assertTrue(driver.getTitle().contains("Organizations"),"Organizations Page is not displayed");
		test.log(Status.PASS, "Organization Page is displayed");
	}
	

	
	
}
