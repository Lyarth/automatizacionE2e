package com.co.screenplay.project.questions;

import com.co.screenplay.project.models.Product;
import com.co.screenplay.project.tasks.GoToEcommerce;
import io.cucumber.datatable.DataTable;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import org.checkerframework.checker.units.qual.C;

import java.util.List;
import java.util.Map;

import static com.co.screenplay.project.userinterface.CartPage.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class VerifyProducts implements Question {

    private DataTable data;
    private static double totalPrice = 0;

    public VerifyProducts(DataTable data) {
        this.data = data;
    }

    @Override
    public Object answeredBy(Actor actor) {
        boolean result = false;
        List<Map<String, String>> a = data.asMaps(String.class, String.class);
        Product[] products = new Product[]{
                new Product(
                        actor.recall("product_one"),
                        Integer.parseInt(a.get(0).get("price_product_one"))),
                new Product(
                        actor.recall("product_two"),
                        Integer.parseInt(a.get(0).get("price_product_two")))
        };
        for(Product product :products){
            actor.attemptsTo(
                    Ensure.that(PRODUCT_NAME.of(product.getName())).hasText(product.getName()),
                    Ensure.that(PRODUCT_PRICE.of(String.valueOf(product.getPrice()))).hasText(String.valueOf(product.getPrice()))
            );
            totalPrice += product.getPrice();
        }
        if(totalPrice ==  Integer.parseInt(Text.of(TOTAL_PRICE).answeredBy(actor))){

            actor.remember("total_price",totalPrice);
            result = true;
        }else{
            return false;
        }
        actor.attemptsTo(
                Click.on(BTN_PLACE_ORDER)
        );

        return result;
    }

    public static VerifyProducts InPage(DataTable data){
        return new VerifyProducts(data);
    }
}

