package com.ParaBank.Test;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseClass;
import Page.CustomerPage;

public class CustomerCare extends BaseClass {

	protected CustomerPage custpage;
	
	@BeforeMethod
	public void setup() {
		custpage = new CustomerPage(getDriver());
	}
	@Test
	public void validCustomerTest() {
		custpage.CustomerDetails("shabirkhan", "khan@gmail.com", "8987678678", "hi shabir billionaire");
	}
}
