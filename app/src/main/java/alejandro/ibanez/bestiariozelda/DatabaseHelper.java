package alejandro.ibanez.bestiariozelda;

import android.content.Context;
import com.j256.ormlite.android.apptools.OrmLiteSqliteOpenHelper;
import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;
import android.database.sqlite.SQLiteDatabase;
import java.sql.SQLException;


// Extiende OrmLiteSqliteOpenHelper que es la clase base de ORMLite
// para gestionar la base de datos SQLite
public class DatabaseHelper extends OrmLiteSqliteOpenHelper {

    // Nombre del archivo .db que se crea en el dispositivo
    private static final String DB_NAME = "zelda.db";

    // Versión de la BD - si la subes ORMLite llama a onUpgrade()
    // automáticamente para recrear las tablas
    private static final int DB_VERSION = 1;

    // Constructor: le pasamos el contexto y los datos de la BD
    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    // Se llama SOLO la primera vez que se instala la app
    // Aquí creamos todas las tablas
    @Override
    public void onCreate(SQLiteDatabase db, ConnectionSource cs) {
        try {
            // ORMLite lee las anotaciones de Monster.class
            // y genera el SQL para crear la tabla automáticamente
            TableUtils.createTable(cs, Monster.class);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Se llama cuando DB_VERSION aumenta
    // Borra la tabla antigua y la vuelve a crear
    @Override
    public void onUpgrade(SQLiteDatabase db, ConnectionSource cs,
                          int oldV, int newV) {
        try {
            // true = no lanza error si la tabla no existe
            TableUtils.dropTable(cs, Monster.class, true);
            onCreate(db, cs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Devuelve el DAO para hacer operaciones CRUD con Monster
    // Dao<Monster, Integer> → Monster es el modelo, Integer es el tipo de la clave primaria
    // En MainActivity lo usamos para createOrUpdate() y queryForAll()
    public Dao<Monster, Integer> getMonsterDao() throws SQLException {
        return getDao(Monster.class);
    }
}