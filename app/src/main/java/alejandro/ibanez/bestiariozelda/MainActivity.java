package alejandro.ibanez.bestiariozelda;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.j256.ormlite.dao.Dao;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    // Variables globales para usarlas en todos los métodos
    private MonsterAdapter adapter;
    private List<Monster> listaMonsters;
    private DatabaseHelper dbHelper;    // Gestor de la BD local ORMLite

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inicializamos la BD local, la lista y el adapter
        dbHelper = new DatabaseHelper(this);
        listaMonsters = new ArrayList<>();
        adapter = new MonsterAdapter(listaMonsters);

        // Configuramos el RecyclerView
        RecyclerView rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

        // Lanzamos la carga de datos
        cargarDatos();
    }

    private void cargarDatos() {
        // Singleton de Retrofit → llama al endpoint → respuesta asíncrona
        RetrofitClient.getInstance()
                .getMonsters()
                .enqueue(new Callback<ApiResponse>() {

                    // SE LLAMA cuando la API responde correctamente
                    @Override
                    public void onResponse(Call<ApiResponse> call,
                                           Response<ApiResponse> response) {
                        // Comprobamos que la respuesta es exitosa y no es null
                        if (response.isSuccessful() && response.body() != null) {
                            List<Monster> monstruos = response.body().getData();

                            // Actualizamos el RecyclerView en el hilo principal
                            // onResponse() ya se ejecuta en el hilo principal
                            listaMonsters.clear();
                            listaMonsters.addAll(monstruos);
                            adapter.notifyDataSetChanged();

                            // Guardamos en ORMLite en un hilo secundario
                            // NUNCA hacemos operaciones de BD en el hilo principal
                            new Thread(() -> {
                                try {
                                    Dao<Monster, Integer> dao = dbHelper.getMonsterDao();
                                    for (Monster m : monstruos) {
                                        // createOrUpdate: si existe lo actualiza,
                                        // si no existe lo crea
                                        dao.createOrUpdate(m);
                                    }
                                } catch (SQLException e) {
                                    e.printStackTrace();
                                }
                            }).start();
                        }
                    }

                    // SE LLAMA cuando no hay conexión o falla la petición
                    @Override
                    public void onFailure(Call<ApiResponse> call, Throwable t) {
                        // Sin red: cargamos los datos guardados en ORMLite
                        new Thread(() -> {
                            try {
                                // queryForAll() = SELECT * FROM monsters
                                List<Monster> locales =
                                        dbHelper.getMonsterDao().queryForAll();

                                // runOnUiThread porque estamos en un Thread manual
                                // y no podemos tocar la UI desde un hilo secundario
                                runOnUiThread(() -> {
                                    listaMonsters.clear();
                                    listaMonsters.addAll(locales);
                                    adapter.notifyDataSetChanged();
                                });
                            } catch (SQLException e) {
                                e.printStackTrace();
                            }
                        }).start();
                    }
                });
    }
}