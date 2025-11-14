package com.example.ac_dbapis_13_11.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.ac_dbapis_13_11.R;
import com.example.ac_dbapis_13_11.model.Character;

import java.util.List;

public class CharacterAdapter extends RecyclerView.Adapter<CharacterAdapter.ViewHolder> {

    private Context context;
    private List<Character> characters;
    private OnItemClickListener listener;
    private boolean isSavedScreen = false;

    public interface OnItemClickListener {
        void onItemClick(Character character);
        void onSaveClick(Character character);
    }

    public CharacterAdapter(Context context, List<Character> characters, OnItemClickListener listener) {
        this.context = context;
        this.characters = characters;
        this.listener = listener;
    }

    public CharacterAdapter(Context context, List<Character> characters, OnItemClickListener listener, boolean isSavedScreen) {
        this.context = context;
        this.characters = characters;
        this.listener = listener;
        this.isSavedScreen = isSavedScreen;
    }

    public void updateList(List<Character> newList) {
        this.characters = newList;
        notifyDataSetChanged();
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_character, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Character c = characters.get(position);
        holder.tvName.setText(c.getName());
        holder.tvRace.setText(c.getRace() != null ? c.getRace() : "N/A");

        Glide.with(context)
                .load(c.getImage())
                .placeholder(R.drawable.ic_launcher_foreground)
                .error(R.drawable.ic_launcher_foreground)
                .into(holder.imgCharacter);

        holder.itemView.setOnClickListener(v -> listener.onItemClick(c));
        
        // Configurar el botón según si es pantalla de guardados o no
        if (isSavedScreen) {
            holder.btnAction.setText("Eliminar");
            holder.btnAction.setOnClickListener(v -> listener.onSaveClick(c));
        } else {
            holder.btnAction.setText("Guardar");
            holder.btnAction.setOnClickListener(v -> listener.onSaveClick(c));
        }
    }

    @Override
    public int getItemCount() {
        return characters.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgCharacter;
        TextView tvName, tvRace;
        Button btnAction;
        
        public ViewHolder(View itemView) {
            super(itemView);
            imgCharacter = itemView.findViewById(R.id.imgCharacter);
            tvName = itemView.findViewById(R.id.tvName);
            tvRace = itemView.findViewById(R.id.tvRace);
            btnAction = itemView.findViewById(R.id.btnAction);
        }
    }
}