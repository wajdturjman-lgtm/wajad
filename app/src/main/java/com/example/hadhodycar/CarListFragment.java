package com.example.hadhodycar;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;
import android.widget.Toast;

import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;


public class CarListFragment extends Fragment {
    private RecyclerView recyclerView;
    private SearchView searchView;
    private CarListAdapter adapter;
    private FirebaseServices fbs;

    private ArrayList<CarItem> carList = new ArrayList<>();
    private ArrayList<CarItem> filteredList = new ArrayList<>();

    public CarListFragment() { }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_car_list, container, false);
    }

    @Override
    public void onStart() {
        super.onStart();
        init();
        loadCarFromFirebase();
    }

    private void init() {
        recyclerView = getView().findViewById(R.id.rvCarlist);
        searchView = getView().findViewById(R.id.srchViewCar);

        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setHasFixedSize(true);

        fbs = FirebaseServices.getInstance();

        adapter = new CarListAdapter(getActivity(), carList);
        recyclerView.setAdapter(adapter);

        adapter.setOnItemClickListener(position -> {
            Toast.makeText(getActivity(),
                    "Clicked: " + carList.get(position).getColor(),
                    Toast.LENGTH_SHORT).show();
        });

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                applyFilter(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                applyFilter(newText);
                return true;
            }
        });
    }

    private void loadCarFromFirebase() {
        fbs.getFirestore().collection("color" )

                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        carList.clear();
                        for (QueryDocumentSnapshot doc : task.getResult()) {
                            CarItem sm = doc.toObject(CarItem.class);
                            carList.add(sm);
                        }
                        adapter.notifyDataSetChanged();
                    }
                });
    }

    private void applyFilter(String query) {
        if (query.trim().isEmpty()) {
            adapter = new CarListAdapter(getActivity(), carList);
            recyclerView.setAdapter(adapter);
            return;
        }

        filteredList.clear();

        for (CarItem sm : carList) {
            if (sm.getColor().toLowerCase().contains(query.toLowerCase()) ||
                    sm.getOld().toLowerCase().contains(query.toLowerCase()) ||
                    sm.getType().toLowerCase().contains(query.toLowerCase()) ||
                    sm.getHorsepower().toLowerCase().contains(query.toLowerCase())
            ) {
                filteredList.add(sm);
            }
        }

        adapter = new CarListAdapter(getActivity(), filteredList);
        recyclerView.setAdapter(adapter);
    }

}

