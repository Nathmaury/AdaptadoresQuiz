package com.example.adaptadores.adaptadores;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.adaptadores.Clases.Auto;
import com.example.adaptadores.R;
import com.squareup.picasso.Picasso;

import java.util.List;

public class AutoAdaptador extends RecyclerView.Adapter<AutoAdaptador.ViewHolder> {

    private List<Auto> datos;

    public AutoAdaptador(List<Auto> datos) {
        this.datos = datos;
    }

    @NonNull
    @Override
    public AutoAdaptador.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_auto, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AutoAdaptador.ViewHolder holder, int position) {
        Auto dato = datos.get(position);
        holder.bind(dato);
    }

    @Override
    public int getItemCount() {
        return datos.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgAuto1, imgAuto2;
        TextView txtModelo, txtMarca, txtColor, txtPeso;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgAuto1 = itemView.findViewById(R.id.imgAuto1);
            imgAuto2 = itemView.findViewById(R.id.imgAuto2);
            txtModelo = itemView.findViewById(R.id.txtModelo);
            txtMarca = itemView.findViewById(R.id.txtMarca);
            txtColor = itemView.findViewById(R.id.txtColor);
            txtPeso = itemView.findViewById(R.id.txtPeso);
        }

        public void bind(Auto dato) {
            txtModelo.setText(dato.getModelo());
            txtMarca.setText("Marca: " + dato.getMarca());
            txtColor.setText("Color: " + dato.getColor());
            txtPeso.setText("Peso: " + dato.getPeso());
            Picasso.get()
                    .load(dato.getImagen1())
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .error(android.R.drawable.ic_menu_report_image)
                    .into(imgAuto1);
            Picasso.get()
                    .load(dato.getImagen2())
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .error(android.R.drawable.ic_menu_report_image)
                    .into(imgAuto2);
        }
    }
}
