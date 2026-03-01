package com.co.screenplay.project.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;


public class HomePage {
    public static final Target SELECT_PRODUCT = Target.the("Products Selector")
            .locatedBy("//a[contains(text(), '{0}')   and @class='hrefch']");
    public static final Target BTN_HOME = Target.the("Button Home")
            .locatedBy("//a[@class='nav-link' and contains(text(), 'Home')]");
    public static final Target BTN_NEXT = Target.the("Products Selector")
            .located(By.cssSelector("button#next2"));
    public static final Target BTN_ADD_TO_CART = Target.the("Products Selector")
            .located(By.cssSelector("a.btn.btn-success.btn-lg"));


}
