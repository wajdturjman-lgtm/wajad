package com.example.hadhodycar;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;


public class SingupFragment extends Fragment {
    private EditText etUsername,etPassword;
    private Button btnSignup;
    private  FirebaseServices fbs;





    public SingupFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_singup, container, false);
    }

    @Override
    public void onStart() {
        super.onStart();
        // connecting components
        fbs = FirebaseServices.getInstance();
        etUsername = getView().findViewById(R.id.etUsernameSignup);
        etPassword = getView().findViewById(R.id.etPasswordSignup);
        btnSignup =  getView().findViewById(R.id.btnSignupSignup);
        btnSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Data Validation
                String username = etUsername.getText().toString();
                String password = etPassword.getText().toString();
                if (username.trim() .isEmpty() && password.trim() .isEmpty()) {
                    Toast.makeText(getActivity(), "some fields are empty!", Toast.LENGTH_SHORT).show();
                    return;
                }
                // Signup procedure
                fbs.getAuth().createUserWithEmailAndPassword(username ,password).addOnCompleteListener(getActivity(), new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if(task.isSuccessful()){

                            Toast.makeText(getActivity(), "you have successfully signup!", Toast.LENGTH_SHORT).show();
                        }
                        else {

                            Toast.makeText(getActivity(), "failed to signup!check user or password!", Toast.LENGTH_SHORT).show();

                        }
                    }
                });
            }
        });
    }
}