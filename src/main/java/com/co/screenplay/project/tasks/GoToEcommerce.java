package com.co.screenplay.project.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

import static org.bouncycastle.asn1.cmp.PKIStatus.waiting;


public class GoToEcommerce implements Task{

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url("https://www.demoblaze.com/")

        );
    }
    public static GoToEcommerce Page() {
        return Tasks.instrumented(GoToEcommerce.class);
    }
}
