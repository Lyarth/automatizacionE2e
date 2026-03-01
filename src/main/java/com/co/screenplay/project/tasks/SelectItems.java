package com.co.screenplay.project.tasks;

import com.co.screenplay.project.models.Product;
import io.cucumber.datatable.DataTable;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Hit;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.Keys;

import java.util.List;
import java.util.Map;

import static com.co.screenplay.project.userinterface.CartPage.BTN_CART;
import static com.co.screenplay.project.userinterface.HomePage.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;

public class SelectItems implements Task {
    DataTable data;

    public SelectItems(DataTable data) {
        this.data = data;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        List<Map<String, String>> a = data.asMaps(String.class, String.class);
        Product[] products = new Product[]{new Product(a.get(0).get("product_one")), new Product(a.get(0).get("product_two"))};
        for (Product product : products) {
            do {
                if (SELECT_PRODUCT.of(product.getName()).isVisibleFor(actor)) {
                    actor.attemptsTo(
                            Click.on(SELECT_PRODUCT.of(product.getName())),
                            WaitUntil.the(BTN_ADD_TO_CART, isPresent()).forNoMoreThan(15).seconds(),
                            Click.on(BTN_ADD_TO_CART),
                            Hit.the(Keys.ENTER).into(BTN_HOME),
                            Click.on(BTN_HOME)
                    );
                    break;
                } else {
                    actor.attemptsTo(
                            Click.on(BTN_NEXT)
                    );
                }

            }while (BTN_NEXT.isVisibleFor(actor) || SELECT_PRODUCT.of(product.getName()).isVisibleFor(actor));
        }
        actor.attemptsTo(
                Click.on(BTN_CART)
        );
        actor.remember("product_one",products[0].getName());
        actor.remember("product_two",products[1].getName());
    }


    public static SelectItems ToBuy(DataTable data) {
        return Tasks.instrumented(SelectItems.class, data);
    }
}
