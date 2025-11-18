package com.example.hadhodycar;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.firestore.FirebaseFirestore;


public class AddCarFragment extends Fragment {

    private EditText etColor, etOld, etType, etHorsepower;
    private Button btnSubmit;
    private FirebaseFirestore db;

    public AddCarFragment() {
        // Required empty public constructor
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_add_car, container, false);
    }

    @Override
    public void onStart() {
        super.onStart();
        etColor = getActivity().findViewById(R.id.etColor);
        etOld = getActivity().findViewById(R.id.etOld);
        etType = getActivity().findViewById(R.id.etType);
        etHorsepower = getActivity().findViewById(R.id.etHorsepower);
        btnSubmit = getActivity().findViewById(R.id.btnSubmit);

        db = FirebaseFirestore.getInstance();

        btnSubmit.setOnClickListener(v -> addCarToFirestore());
    }

    private void addCarToFirestore() {
        String color = etColor.getText().toString().trim();
        String oldStr = etOld.getText().toString().trim();
        String type = etType.getText().toString().trim();
        String horsepowerStr = etHorsepower.getText().toString().trim();

        if (color.isEmpty() || oldStr.isEmpty() || type.isEmpty() || horsepowerStr.isEmpty()) {
            Toast.makeText(btnSubmit.getContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int old, horsepower;

        try {
            old = Integer.parseInt(oldStr);
            horsepower = Integer.parseInt(horsepowerStr);
        } catch (NumberFormatException e) {
            Toast.makeText(btnSubmit.getContext(), "Invalid number format", Toast.LENGTH_SHORT).show();
            return;
        }

        Car car = new Car(color,old,type,horsepower);

        db.collection("cars")
                .add(car)
                .addOnSuccessListener(documentReference ->
                        Toast.makeText(etColor.getContext(), "com.example.addfragment2.Car added!", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e ->
                        Toast.makeText(etColor.getContext(), "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}




