package Contacts;


import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericutility.ListenersUtility;
import objectrepositary.Contacts;
import objectrepositary.HomePage;

@Listeners(ListenersUtility.class)
public class TC_VT_002_Create_Contact_Test {
	@Test
	public void ClickOnCreateContacts() {
		HomePage hp= new HomePage();
		hp.getContactsLink().click();
		Contacts cs=new Contacts();
		cs.getCreate_Contacts().click();
		cs.getFirst_name().click();
		cs.getLast_name().click();
		cs.getSave_Button().click();
	}
}
