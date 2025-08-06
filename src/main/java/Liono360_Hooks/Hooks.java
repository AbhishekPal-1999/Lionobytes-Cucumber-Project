package Liono360_Hooks;

import Liono360_Base.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BaseClass{
	
	
	@Before(order = 0)
    public void launchBrowserAndLogin() throws Exception {
        setup(); 
        System.out.println("Browser launched and user logged In");
    }

    @After(order = 0)
    public void closeBrowser() throws InterruptedException {
        teardown();
        System.out.println("Browser closed after scenario");
    }
	

}
