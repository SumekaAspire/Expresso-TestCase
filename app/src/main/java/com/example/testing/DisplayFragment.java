package com.example.testing;


import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.example.testing.R;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentTransaction;

public class DisplayFragment extends Fragment {

    TextView outputText;
    Button button, navigationButton;

    @SuppressLint("MissingInflatedId")
    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        View view = inflater.inflate(R.layout.fragment_display, container, false);

        outputText = view.findViewById(R.id.outputText);
        button = view.findViewById(R.id.dummyButton);
        navigationButton = view.findViewById(R.id.navigateFromFragmentToFragment);

        Bundle args = getArguments();
        if (args != null) {
            String username = args.getString("username");
            String email = args.getString("email");

            outputText.setText("Username: " + username + "\nEmail: " + email);
            Toast.makeText(requireContext(), "Submission Successful", Toast.LENGTH_SHORT).show();
        }

        button.setOnClickListener(v -> {
            Toast.makeText(requireContext(), "Button is clicked", Toast.LENGTH_SHORT).show();
        });

        navigationButton.setOnClickListener(v -> {


            new Handler().postDelayed(()->{

                AnotherFragment anotherFragment = new AnotherFragment();
                FragmentTransaction transaction = requireActivity().getSupportFragmentManager().beginTransaction();
                transaction.replace(R.id.fragmentContainer, anotherFragment);
                transaction.addToBackStack(null);
                transaction.commit();


            },2000);
        });
        return view;
    }
}
