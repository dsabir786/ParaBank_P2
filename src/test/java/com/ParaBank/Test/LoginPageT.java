package com.ParaBank.Test;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import ActionDriver.ActionDriver;
import Base.BaseClass;
import Page.Pages;

public class LoginPageT  extends BaseClass{

	protected Pages loginp;

	@BeforeMethod
	public void setup() {
		loginp = new Pages(getDriver());
	}
	
	@Test
	public void ValidLoginT() {
		loginp.logine("anas@786", "anas@007");
	}
}
