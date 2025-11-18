package com.example.hadhodycar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.ViewHolder> {

    Context context;
    ArrayList<CarItem> list;
    private OnItemClickListener listener;

    public MyAdapter(Context context, ArrayList<CarItem> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CarItem item = list.get(position);

        holder.color.setText(item.getColor());
        holder.old.setText(item.getOld());
        holder.type.setText(item.getType());
        holder.horspower.setText(item.getHorsepower());
        // إذا أردت عرض الصورة لاحقاً
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView color, old, type, horspower;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            color = itemView.findViewById(R.id.tvColor);
            old = itemView.findViewById(R.id.tvOld);
            type = itemView.findViewById(R.id.tvType);
            horspower = itemView.findViewById(R.id.tvType);
        }
    }

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }
}