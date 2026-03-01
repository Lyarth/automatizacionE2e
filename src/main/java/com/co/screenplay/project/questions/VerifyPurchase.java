package com.co.screenplay.project.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.ensure.Ensure;

import static com.co.screenplay.project.userinterface.CartPage.*;

public class VerifyPurchase implements Question {
    @Override
    public Object answeredBy(Actor actor) {
        String confirmationData =CONFIRMATION_DATA.resolveFor(actor).getText();
        return (CONFIRMATION_TEXT.resolveFor(actor).getText().equals( "Thank you for your purchase!") &&
                confirmationData.contains(actor.recall("card")) &&
                confirmationData.contains(actor.recall("name")) &&
                confirmationData.contains(actor.recall("total_price").toString().substring(0,actor.recall("total_price").toString().length()-2)));
    }

    public static Question Succesfully(){
        return new VerifyPurchase();
    }
}
