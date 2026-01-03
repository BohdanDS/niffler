package guru.qa.niffler.test.web;

import guru.qa.niffler.model.CategoryJson;
import guru.qa.niffler.model.CurrencyValues;
import guru.qa.niffler.model.SpendJson;
import guru.qa.niffler.service.SpendDBClient;
import org.junit.jupiter.api.Test;

import java.util.Date;

public class TestBD {
    @Test
    void daoTest() {
        SpendDBClient spendDbClient = new SpendDBClient();

        SpendJson spendJson = spendDbClient.createSpend(
                new SpendJson(
                        null,
                        new Date(),
                        new CategoryJson(
                                null,
                                "testJDBC",
                                "bohdan",
                                false
                        ),
                        CurrencyValues.EUR,
                        100.0,
                        "description-JDBC",
                        "bohdan"
                )
        );
        System.out.println(spendJson);
    }
}
