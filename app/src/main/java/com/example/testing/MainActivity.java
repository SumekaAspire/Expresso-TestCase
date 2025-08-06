package com.example.testing;


import android.os.Bundle;
import android.os.Handler;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;


import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;


public class MainActivity extends AppCompatActivity {

    EditText usernameField, emailField;
    Button submitButton;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_layout);

        usernameField = findViewById(R.id.usernameField);
        emailField = findViewById(R.id.emailField);
        submitButton = findViewById(R.id.submitButton);

        submitButton.setOnClickListener(v -> {

            String username = usernameField.getText().toString().trim();
            String email = emailField.getText().toString().trim();


            boolean isValid = true;

            // Username validation
            if (username.isEmpty()) {
                usernameField.setError("Required field");
                isValid = false;
            } else if (!username.matches("^[a-zA-Z]{3,15}$")) {
                usernameField.setError("Username must be 3-15 letters with no spaces/symbols");
                isValid = false;
            }

            // Email validation
            if (email.isEmpty()) {
                emailField.setError("Required field");
                isValid = false;
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                emailField.setError("Invalid email format");
                isValid = false;
            }

            if (!isValid) return;



            new Handler().postDelayed(() -> {
                Bundle bundle = new Bundle();
                bundle.putString("username", username);
                bundle.putString("email", email);

                DisplayFragment fragment = new DisplayFragment();
                fragment.setArguments(bundle);

                FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                transaction.replace(R.id.fragmentContainer, fragment);
                transaction.addToBackStack(null);
                transaction.commit();

                findViewById(R.id.formLayout).setVisibility(View.GONE);
                usernameField.setText("");
                emailField.setText("");



            }, 2000);
        });

    }
}

