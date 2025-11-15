package objectrepositary;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Contacts {
	@FindBy(xpath = "//img[@alt='Create Contact...']")
	private WebElement Create_Contacts;
	
	@FindBy(name="firstname")
	private WebElement first_name;
	
	@FindBy(name="lastname")
	private WebElement last_name;
	
	@FindBy(name="button")
	private WebElement Save_Button;
	
	@FindBy(xpath="//span[@class='dvHeaderText']")
	private WebElement Header_Link;

	public WebElement getCreate_Contacts() {
		return Create_Contacts;
	}

	public void setCreate_Contacts(WebElement create_Contacts) {
		Create_Contacts = create_Contacts;
	}

	public WebElement getFirst_name() {
		return first_name;
	}

	public void setFirst_name(WebElement first_name) {
		this.first_name = first_name;
	}

	public WebElement getLast_name() {
		return last_name;
	}

	public void setLast_name(WebElement last_name) {
		this.last_name = last_name;
	}

	public WebElement getSave_Button() {
		return Save_Button;
	}

	public void setSave_Button(WebElement save_Button) {
		Save_Button = save_Button;
	}
	
}
