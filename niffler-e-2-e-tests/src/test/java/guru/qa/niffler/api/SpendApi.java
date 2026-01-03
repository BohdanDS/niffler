package guru.qa.niffler.api;

import guru.qa.niffler.model.CategoryJson;
import guru.qa.niffler.model.SpendJson;
import retrofit2.Call;
import retrofit2.http.*;

import java.util.Currency;
import java.util.List;

public interface SpendApi {

    @POST("internal/spends/add")
    Call<SpendJson> createSpend(@Body SpendJson spend);

    @PATCH("internal/spends/edit")
    Call<SpendJson> editSpend(@Body SpendJson spend);

    @GET("internal/spends/{id}")
    Call<List<SpendJson>> getSpendById(
            @Path("id") String id,
            @Query("username") String userName);

    @GET("internal/spends/all")
    Call<List<SpendJson>> getAllSpends(
            @Query("filterPeriod") String filterPeriod,
            @Query("filterCurrency") Currency currency);

    @DELETE("internal/spends/remove")
    Call<Void> removeSpend(
            @Query("id") List<String> id,
            @Query("username") String username);

    @POST("internal/categories/add")
    Call<CategoryJson> createCategory(@Body CategoryJson category);

    @PATCH("internal/categories/update")
    Call<CategoryJson> updateCategory(@Body CategoryJson category);

    @POST("internal/categories/all")
    Call<List<CategoryJson>> getAllCategories(
            @Query("username") String username,
            @Query("excludeArchived") boolean excludeArchived);

}
