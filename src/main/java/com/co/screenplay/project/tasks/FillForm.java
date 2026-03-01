package com.co.screenplay.project.tasks;

import com.co.screenplay.project.models.UserInformation;
import io.cucumber.datatable.DataTable;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Switch;

import javax.xml.crypto.Data;
import java.util.List;
import java.util.Map;

import static com.co.screenplay.project.userinterface.CartPage.*;

public class FillForm implements Task {
    private DataTable data;

    public FillForm(DataTable data) {
        this.data = data;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        List<Map<String, String>> a = data.asMaps(String.class, String.class);
        UserInformation ui = new UserInformation(a.get(0).get("name"),a.get(0).get("country"),a.get(0).get("city"),a.get(0).get("credit_card"),a.get(0).get("month"),a.get(0).get("year"));

        actor.attemptsTo(
                Enter.theValue(ui.getName()).into(INPUT_NAME),
                Enter.theValue(ui.getCountry()).into(INPUT_COUNTRY),
                Enter.theValue(ui.getCity()).into(INPUT_CITY),
                Enter.theValue(ui.getCard()).into(INPUT_CARD),
                Enter.theValue(ui.getMonth()).into(INPUT_MONTH),
                Enter.theValue(ui.getYear()).into(INPUT_YEAR),
                Click.on(BTN_PURCHASE)
        );
        actor.remember("card",ui.getCard());
        actor.remember("name",ui.getName());
    }

    public static FillForm WithData(DataTable data) {
        return Tasks.instrumented(FillForm.class, data);
    }

}
