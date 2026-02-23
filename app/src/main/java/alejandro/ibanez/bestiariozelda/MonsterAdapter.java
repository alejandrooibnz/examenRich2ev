package alejandro.ibanez.bestiariozelda;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

// Igual que NotaAdapter pero para Monster
// El genérico <MonsterAdapter.MonsterViewHolder> indica qué ViewHolder usa
public class MonsterAdapter extends RecyclerView.Adapter<MonsterAdapter.MonsterViewHolder> {

    private List<Monster> lista;

    // Constructor: recibe la lista desde MainActivity
    public MonsterAdapter(List<Monster> lista) {
        this.lista = lista;
    }

    // PASO 1: Infla el XML item_monster y crea el ViewHolder
    @NonNull
    @Override
    public MonsterViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_monster, parent, false);
        return new MonsterViewHolder(v);
    }

    // PASO 2: Rellena cada fila con los datos del monster correspondiente
    @Override
    public void onBindViewHolder(@NonNull MonsterViewHolder h, int position) {
        Monster m = lista.get(position);
        h.tvName.setText(m.getName());
        h.tvDescription.setText(m.getDescription());
        // Operador ternario: si dlc es true muestra "Sí", si es false muestra "No"
        h.tvDlc.setText(m.isDlc() ? "DLC: Sí" : "DLC: No");
    }

    // PASO 3: Devuelve el número de elementos de la lista
    @Override
    public int getItemCount() { return lista.size(); }

    // ViewHolder: guarda referencias a las vistas de cada fila
    // Se reutiliza al hacer scroll para no crear vistas nuevas continuamente
    public static class MonsterViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDescription, tvDlc;

        public MonsterViewHolder(@NonNull View v) {
            super(v);
            // Los ids deben coincidir exactamente con los del item_monster.xml
            tvName = v.findViewById(R.id.tvName);
            tvDescription = v.findViewById(R.id.tvDescription);
            tvDlc = v.findViewById(R.id.tvDlc);
        }
    }
}
