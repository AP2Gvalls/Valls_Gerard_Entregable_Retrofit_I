package com.example.valls_gerard_entregable_retrofit_i;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class act2 extends AppCompatActivity {

    private EditText etPostId;
    private Button btnFetch;
    private TextView tvPostMeta, tvPostTitle, tvPostBody;
    private View cardPost;
    private TextView tvCommentsHeader;
    private RecyclerView recyclerComments;
    private CommentAdapter adapter;
    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.act2);

        etPostId         = findViewById(R.id.etPostId);
        btnFetch         = findViewById(R.id.btnFetch);
        tvPostMeta       = findViewById(R.id.tvPostMeta);
        tvPostTitle      = findViewById(R.id.tvPostTitle);
        tvPostBody       = findViewById(R.id.tvPostBody);
        cardPost         = findViewById(R.id.cardPost);
        tvCommentsHeader = findViewById(R.id.tvCommentsHeader);
        recyclerComments = findViewById(R.id.recyclerComments);

        recyclerComments.setLayoutManager(new LinearLayoutManager(this));

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(ApiService.class);

        btnFetch.setOnClickListener(v -> {
            String input = etPostId.getText().toString().trim();
            if (input.isEmpty()) {
                Toast.makeText(this, "Introdueix un número", Toast.LENGTH_SHORT).show();
                return;
            }
            int postId = Integer.parseInt(input);
            if (postId < 1 || postId > 100) {
                Toast.makeText(this, "L'ID ha d'estar entre 1 i 100", Toast.LENGTH_SHORT).show();
                return;
            }
            // Amaguem contingut anterior
            cardPost.setVisibility(View.GONE);
            tvCommentsHeader.setVisibility(View.GONE);

            fetchPostAndComments(postId);
        });
    }

    private void fetchPostAndComments(int postId) {
        // 1) Carregar el post
        apiService.getPost(postId).enqueue(new Callback<Post>() {
            @Override
            public void onResponse(Call<Post> call, Response<Post> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Post post = response.body();
                    tvPostMeta.setText("POST #" + post.getId() + "  ·  usuari " + post.getUserId());
                    tvPostTitle.setText(post.getTitle());
                    tvPostBody.setText(post.getBody());
                    cardPost.setVisibility(View.VISIBLE);

                    // 2) Carregar els comentaris un cop tenim el post
                    fetchComments(postId);
                } else {
                    Toast.makeText(act2.this, "Post no trobat", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Post> call, Throwable t) {
                Toast.makeText(act2.this, "Error de xarxa: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void fetchComments(int postId) {
        apiService.getComments(postId).enqueue(new Callback<List<Comment>>() {
            @Override
            public void onResponse(Call<List<Comment>> call, Response<List<Comment>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Comment> comments = response.body();
                    tvCommentsHeader.setText("Comentaris (" + comments.size() + ")");
                    tvCommentsHeader.setVisibility(View.VISIBLE);
                    adapter = new CommentAdapter(comments);
                    recyclerComments.setAdapter(adapter);
                } else {
                    Toast.makeText(act2.this, "Error carregant comentaris", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Comment>> call, Throwable t) {
                Toast.makeText(act2.this, "Error de xarxa: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}