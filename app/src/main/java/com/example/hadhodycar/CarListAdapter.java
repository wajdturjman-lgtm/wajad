package com.example.hadhodycar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CarListAdapter extends RecyclerView.Adapter<CarListAdapter.MyViewHolder> {

    Context context;
    ArrayList<CarItem> carList;
    private OnItemClickListener itemClickListener;
    private FirebaseServices fbs;

    public CarListAdapter(Context context, ArrayList<CarItem> carList) {
        this.context = context;
        this.carList = carList;
        this.fbs = FirebaseServices.getInstance();
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        CarItem car = carList.get(position);


        // ======== النصوص ===========
        holder.Color.setText(car.getColor());
        holder.Old.setText(car.getOld());
        holder.Type.setText(car.getType());
        holder.Horspower.setText(car.getHorsepower());







        // ======== النقر على العنصر ============
        holder.itemView.setOnClickListener(v -> {
            if (itemClickListener != null)
                itemClickListener.onItemClick(position);
        });
    }

    @Override
    public int getItemCount() {
        return carList.size();
    }

    // ========= المفضلة ========






    // ========= ViewHolder ===========
    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView Color, Old, Type, Horspower;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            Color = itemView.findViewById(R.id.tvColor);
            Old = itemView.findViewById(R.id.tvOld);
            Type = itemView.findViewById(R.id.tvType);
            Horspower = itemView.findViewById(R.id.tvType);

        }
    }

    // ========= Interface for onClick ========
    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.itemClickListener = listener;
    }
}