package alejandro.ibanez.bestiariozelda;

import com.google.gson.annotations.SerializedName;
import com.j256.ormlite.field.DataType;
import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

// @DatabaseTable indica a ORMLite que esta clase es una tabla en SQLite
// tableName = nombre de la tabla en la BD
@DatabaseTable(tableName = "monsters")
public class Monster {

    // @DatabaseField(id = true) → esta es la clave primaria, no puede repetirse
    // @SerializedName("id") → Gson mapea el campo "id" del JSON a esta variable
    // Ambas anotaciones conviven sin problema
    @DatabaseField(id = true)
    @SerializedName("id")
    private int id;

    // @DatabaseField sin parámetros → columna normal en la tabla
    @DatabaseField
    @SerializedName("name")
    private String name;

    // DataType.LONG_STRING → para textos largos como descripciones
    // Sin esto ORMLite podría truncar el texto
    @DatabaseField(dataType = DataType.LONG_STRING)
    @SerializedName("description")
    private String description;

    @DatabaseField
    @SerializedName("image")
    private String image;

    @DatabaseField
    @SerializedName("dlc")
    private boolean dlc;

    @DatabaseField
    @SerializedName("category")
    private String category;

    // OBLIGATORIO para ORMLite - sin este constructor vacío
    // ORMLite no puede reconstruir objetos al leer de la BD
    public Monster() {}

    // Getters - Gson los usa para deserializar el JSON
    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getImage() { return image; }
    public boolean isDlc() { return dlc; }
    public String getCategory() { return category; }

    // Setters - ORMLite los usa para reconstruir objetos
    public void setId(int id) { this.id = id; }
    public void setName(String n) { this.name = n; }
    public void setDescription(String d) { this.description = d; }
    public void setImage(String i) { this.image = i; }
    public void setDlc(boolean dlc) { this.dlc = dlc; }
    public void setCategory(String c) { this.category = c; }
}
