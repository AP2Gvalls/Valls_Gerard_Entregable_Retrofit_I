package com.example.valls_gerard_entregable_retrofit_i;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface ApiService {
    @GET("posts")
    Call<List<Post>> getPosts();

    @GET("posts/{id}")
    Call<Post> getPost(@Path("id") int id);

    // Act2 – comentaris d'un post concret
    @GET("posts/{id}/comments")
    Call<List<Comment>> getComments(@Path("id") int id);
}
