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

public class act1 extends AppCompatActivity {

    private EditText etNumber;
    private Button btnFetch;
    private TextView tvInfo;
    private RecyclerView recyclerView;
    private PostAdapter adapter;

    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.act1);//aqui escollim el xml q volem utilitzar (per name)

        etNumber = findViewById(R.id.etNumber);
        btnFetch = findViewById(R.id.btnFetch);
        tvInfo = findViewById(R.id.tvInfo);
        recyclerView = findViewById(R.id.recyclerView);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        apiService = retrofit.create(ApiService.class);

        btnFetch.setOnClickListener(v -> {
            String input = etNumber.getText().toString().trim();
            if (input.isEmpty()) {
                Toast.makeText(this, "Introdueix un número", Toast.LENGTH_SHORT).show();
                return;
            }
            int numero = Integer.parseInt(input);
            tvInfo.setText("Número introduït: " + numero + " · Carregant posts...");
            fetchPosts();
        });
    }

    private void fetchPosts() {
        apiService.getPosts().enqueue(new Callback<List<Post>>() {
            @Override
            public void onResponse(Call<List<Post>> call, Response<List<Post>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Post> posts = response.body();
                    tvInfo.setText("Número introduït: " + etNumber.getText().toString().trim()
                            + " · " + posts.size() + " posts carregats");
                    adapter = new PostAdapter(posts);
                    recyclerView.setAdapter(adapter);
                } else {//per si falla
                    Toast.makeText(act1.this, "Error en la resposta", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Post>> call, Throwable t) {//per si fala
                Toast.makeText(act1.this, "Error de xarxa: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
