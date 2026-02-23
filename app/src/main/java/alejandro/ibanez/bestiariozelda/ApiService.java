package alejandro.ibanez.bestiariozelda;

import retrofit2.Call;
import retrofit2.http.GET;

// Es una INTERFAZ, no una clase
// Retrofit genera automáticamente el código de red a partir de ella
// Nosotros solo definimos QUÉ queremos pedir, Retrofit decide CÓMO
public interface ApiService {

    // @GET indica que es una petición HTTP GET
    // La URL completa = BASE_URL + este endpoint =
    // "https://botw-compendium.herokuapp.com/api/v3/" + "compendium/category/monsters"
    @GET("compendium/category/monsters")

    // Call<ApiResponse> significa que la respuesta se convertirá
    // automáticamente en un objeto ApiResponse gracias a Gson
    // Si la API devolviera una sola nota sería Call<Nota>
    // Si devolviera una lista directa sería Call<List<Monster>>
    Call<ApiResponse> getMonsters();
}
