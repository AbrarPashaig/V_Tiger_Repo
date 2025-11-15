package objectrepositary;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage {
	@FindBy(linkText = "Sign Out")
	 private WebElement logoutLink;
	
	@FindBy(linkText = "Organizations")
	private WebElement organizationsLink;
	
	@FindBy(linkText = "Contacts")
	private WebElement contactsLink;
	
	@FindBy(xpath = "//img[contains(@src,'0user')]")
	private WebElement profileLink;

	public WebElement getProfileLink() {
		return profileLink;
	}

	public void setProfileLink(WebElement profileLink) {
		this.profileLink = profileLink;
	}

	public WebElement getLogoutLink() {
		return logoutLink;
	}

	public void setLogoutLink(WebElement logoutLink) {
		this.logoutLink = logoutLink;
	}

	public WebElement getOrganizationsLink() {
		return organizationsLink;
	}

	public void setOrganizationsLink(WebElement organizationsLink) {
		this.organizationsLink = organizationsLink;
	}

	public WebElement getContactsLink() {
		return contactsLink;
	}

	public void setContactsLink(WebElement contactsLink) {
		this.contactsLink = contactsLink;
	}

	
}
