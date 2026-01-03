package guru.qa.niffler.api;

import guru.qa.niffler.config.Config;
import guru.qa.niffler.model.CategoryJson;
import guru.qa.niffler.model.SpendJson;
import lombok.SneakyThrows;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

import java.io.IOException;
import java.util.Currency;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SpendApiClient {

    private final Retrofit retrofit = new Retrofit.Builder()
            .baseUrl(Config.getInstance().spendUrl())
            .addConverterFactory(JacksonConverterFactory.create())
            .build();

    private final SpendApi spendApi = retrofit.create(SpendApi.class);

    public SpendJson createSpend(SpendJson spend) {
        final Response<SpendJson> response;
        try {
            response = spendApi.createSpend(spend).execute();
        } catch (IOException e) {
            throw new AssertionError();
        }
        assertEquals(200, response.code());
        return response.body();
    }

    public SpendJson editSpend(SpendJson spend) {
        final Response<SpendJson> response;
        try {
            response = spendApi.editSpend(spend).execute();
        } catch (IOException e) {
            throw new AssertionError();
        }
        assertEquals(200, response.code());
        return response.body();
    }

    public List<SpendJson> getSpendById(String id, String userName) {
        final Response<List<SpendJson>> response;
        try {
            response = spendApi.getSpendById(id, userName).execute();
        } catch (IOException e) {
            throw new AssertionError();
        }
        assertEquals(200, response.code());
        return response.body();
    }

    public List<SpendJson> getAllSpends(String filterPeriod, Currency filterCurrency) {
        final Response<List<SpendJson>> response;
        try {
            response = spendApi.getAllSpends(filterPeriod, filterCurrency).execute();
        } catch (IOException e) {
            throw new AssertionError();
        }
        assertEquals(200, response.code());
        return response.body();
    }

    public void removeSpend( List<String> id, String userName){
        final Response<Void> response;
        try {
            response = spendApi.removeSpend(id, userName).execute();
        } catch (IOException e){
            throw new AssertionError(e);
        }
        assertEquals(201, response.code());
    }

    public CategoryJson createCategory (CategoryJson category) {
        final Response<CategoryJson> response;
        try {
            response = spendApi.createCategory(category).execute();
        } catch (IOException e){
            throw new AssertionError(e);
        }
        assertEquals(200, response.code());
        return response.body();
    }

    public CategoryJson updateCategory (CategoryJson category) {
        final Response<CategoryJson> response;
        try {
            response = spendApi.updateCategory(category).execute();
        } catch (IOException e){
            throw new AssertionError(e);
        }
        System.out.println(response);
        System.out.println("123");
        assertEquals(200, response.code());
        return response.body();
    }

    public List<CategoryJson> getAllCategories (String username, boolean excludeArchived) {
        final Response<List<CategoryJson>> response;
        try {
            response = spendApi.getAllCategories(username, excludeArchived).execute();
        } catch (IOException e){
            throw new AssertionError(e);
        }
        assertEquals(200, response.code());
        return response.body();
    }

}
