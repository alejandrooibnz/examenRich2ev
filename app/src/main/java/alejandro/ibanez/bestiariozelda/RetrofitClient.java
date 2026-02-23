package alejandro.ibanez.bestiariozelda;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

// Patrón Singleton: garantiza que solo existe UNA instancia de Retrofit en toda la app
// Crear un objeto Retrofit es costoso, no tiene sentido crearlo cada vez
public class RetrofitClient {

    // URL base de la API - todos los endpoints se añaden a partir de aquí
    // MUY IMPORTANTE: debe terminar siempre en "/"
    private static final String BASE_URL =
            "https://botw-compendium.herokuapp.com/api/v3/";

    // La instancia estática - es null hasta que se llama por primera vez
    private static ApiService instance;

    public static ApiService getInstance() {
        // Si es null la creamos, si ya existe devolvemos la misma
        // Así nunca creamos más de una instancia
        if (instance == null) {
            instance = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    // GsonConverterFactory convierte automáticamente
                    // JSON → objetos Java y objetos Java → JSON
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
                    // Genera automáticamente el código de red
                    // a partir de la interfaz ApiService
                    .create(ApiService.class);
        }
        return instance;
    }
}
