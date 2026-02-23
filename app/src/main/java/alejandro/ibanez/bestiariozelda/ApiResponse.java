package alejandro.ibanez.bestiariozelda;

import com.google.gson.annotations.SerializedName;
import java.util.List;

// Esta clase representa el objeto raíz que devuelve la API
// La respuesta JSON tiene esta estructura:
// {
//    "data": [ { id, name, description... }, { ... }, ... ]
// }
public class ApiResponse {

    // @SerializedName indica a Gson que el campo "data" del JSON
    // se mapea a esta variable Java
    // Sin esta anotación Gson no sabría que "data" del JSON
    // corresponde a esta variable
    @SerializedName("data")
    private List<Monster> data;

    // Getter para que Retrofit/Gson pueda acceder a la lista
    // En MainActivity lo usamos así: response.body().getData()
    public List<Monster> getData() { return data; }
}
