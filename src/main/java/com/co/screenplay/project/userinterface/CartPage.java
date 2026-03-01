package com.co.screenplay.project.userinterface;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CartPage {

    public static final Target BTN_CART = Target.the("Button cart")
            .locatedBy("//a[@class='nav-link' and contains(text(), 'Cart')]");
    public static final Target PRODUCT_NAME = Target.the("Product name")
            .locatedBy("//td[contains(text(),'{0}')]");
    public static final Target PRODUCT_PRICE = Target.the("Product price")
            .locatedBy("//td[contains(text(),'{0}')]");
    public static final Target BTN_PLACE_ORDER = Target.the("Button cart")
            .located(By.cssSelector("button.btn.btn-success"));
    public static final Target TOTAL_PRICE = Target.the("Total price")
            .located(By.cssSelector("h3#totalp"));
    public static final Target INPUT_NAME = Target.the("Input name")
            .located(By.cssSelector("input#name"));
        public static final Target INPUT_COUNTRY= Target.the("Input country")
            .located(By.cssSelector("input#country"));
    public static final Target INPUT_CITY = Target.the("Input city")
            .located(By.cssSelector("input#city"));
    public static final Target INPUT_CARD = Target.the("Input card")
            .located(By.cssSelector("input#card"));
    public static final Target INPUT_MONTH = Target.the("Input month")
            .located(By.cssSelector("input#month"));
    public static final Target INPUT_YEAR = Target.the("Input year")
            .located(By.cssSelector("input#year"));
    public static final Target BTN_PURCHASE = Target.the("Modal fill form")
            .locatedBy("//button[@class='btn btn-primary' and contains(text(),'Purchase')]");
    public static final Target CONFIRMATION_TEXT = Target.the("Confirmation text")
            .located(By.xpath("//h2[text()='Thank you for your purchase!']"));
    public static final Target BTN_OK = Target.the("Button ok")
            .located(By.cssSelector("button.confirm.btn.btn-lg.btn-primary"));
    public static final Target CONFIRMATION_DATA = Target.the("Confirmation data")
            .located(By.cssSelector("p.lead.text-muted "));


}
