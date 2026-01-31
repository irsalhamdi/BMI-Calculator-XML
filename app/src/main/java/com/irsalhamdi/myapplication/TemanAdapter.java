package com.irsalhamdi.myapplication;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TemanAdapter extends RecyclerView.Adapter<TemanAdapter.TemanViewHolder> {
    private List<Teman> listTeman;

    public TemanAdapter(List<Teman> listTeman) {
        this.listTeman = listTeman;
    }

    @Override
    public TemanViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_teman, parent, false);
        return new TemanViewHolder(view);
    }

    @Override
    public void onBindViewHolder(TemanViewHolder holder, int position) {
        Teman teman = listTeman.get(position);
        holder.nama.setText(teman.getNama());
        holder.status.setText(teman.getStatus());

        // Menambahkan aksi klik pada setiap baris/item
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(v.getContext(), "Anda mengklik: " + teman.getNama(), Toast.LENGTH_SHORT).show();

//                 Intent intent = new Intent(v.getContext(), DetailActivity.class);
//                 v.getContext().startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() { return listTeman.size(); }

    class TemanViewHolder extends RecyclerView.ViewHolder {
        TextView nama, status;
        public TemanViewHolder(View itemView) {
            super(itemView);
            nama = itemView.findViewById(R.id.txtNamaTeman);
            status = itemView.findViewById(R.id.txtStatusTeman);
        }
    }
}
