package com.example.studentrecordapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.ViewHolder> {

    ArrayList<Student> list;
    OnItemClick listener;

    // Interface
    public interface OnItemClick {
        void onClick(Student s);
        void onLongClick(Student s);
    }

    public StudentAdapter(ArrayList<Student> list, OnItemClick listener) {
        this.list = list;
        this.listener = listener;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_student, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder h, int position) {
        Student s = list.get(position);

        h.tvName.setText("Name: " + s.getName());
        h.tvFather.setText("Father: " + s.getFather());
        h.tvDob.setText("DOB: " + s.getDob());
        h.tvRoll.setText("Roll: " + s.getRoll());

        // Click → Update
        h.itemView.setOnClickListener(v -> listener.onClick(s));

        // Long Click → Delete
        h.itemView.setOnLongClickListener(v -> {
            listener.onLongClick(s);
            return true; // 🔴 VERY IMPORTANT
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvName, tvFather, tvDob, tvRoll;

        ViewHolder(View v) {
            super(v);
            tvName = v.findViewById(R.id.tvName);
            tvFather = v.findViewById(R.id.tvFather);
            tvDob = v.findViewById(R.id.tvDob);
            tvRoll = v.findViewById(R.id.tvRoll);
        }
    }
}
