package com.example.contactsapp;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ViewHolder> {

    List<Contact> list;
    OnLongClick listener;

    public interface OnLongClick {
        void onLong(Contact c);
    }

    public ContactAdapter(List<Contact> list, OnLongClick listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup p, int v) {
        View view = LayoutInflater.from(p.getContext())
                .inflate(R.layout.item_contact, p, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int i) {
        Contact c = list.get(i);
        h.name.setText(c.getFullname());
        h.phone.setText(c.getPhone());

        h.itemView.setOnClickListener(v -> {
            Intent it = new Intent(v.getContext(), EditContactActivity.class);
            it.putExtra("id", c.getId());
            it.putExtra("name", c.getFullname());
            it.putExtra("phone", c.getPhone());
            it.putExtra("email", c.getEmail());
            it.putExtra("company", c.getCompany());
            v.getContext().startActivity(it);
        });

        h.itemView.setOnLongClickListener(v -> {
            listener.onLong(c);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, phone;
        ViewHolder(View v) {
            super(v);
            name = v.findViewById(R.id.tvName);
            phone = v.findViewById(R.id.tvPhone);
        }
    }
}
