package com.example.ac_dbapis_13_11.api;
import com.example.ac_dbapis_13_11.model.Character;
import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiService {

    @GET("characters")
    Call<List<Character>> getCharacters();

    @GET("characters/{id}")
    Call<Character> getCharacterById(@Path("id") int id);

    @GET("characters")
    Call<List<Character>> searchCharacterByName(@Query("name") String name);
}