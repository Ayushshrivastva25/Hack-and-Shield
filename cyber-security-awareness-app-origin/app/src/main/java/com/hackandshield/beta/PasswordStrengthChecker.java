package com.hackandshield.beta;

import android.os.Bundle;
import android.text.InputType;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PasswordStrengthChecker extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pasword_strength_checker);

        EditText passwordEditText = findViewById(R.id.passwordEditText);
        CheckBox showPasswordCheckBox = findViewById(R.id.showPasswordCheckBox);
        TextView strengthTextView = findViewById(R.id.strengthTextView);

        // **Set default input type to password hidden**
        passwordEditText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);

        // Toggle Password Visibility
        showPasswordCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                passwordEditText.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            } else {
                passwordEditText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            }
            passwordEditText.setSelection(passwordEditText.getText().length()); // Keep cursor at end
        });

        // Detect Password Strength
        passwordEditText.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String password = s.toString();
                String strength = checkPasswordStrength(password);
                strengthTextView.setText(strength);
            }

            @Override
            public void afterTextChanged(android.text.Editable s) { }
        });
    }

    private String checkPasswordStrength(String password) {
        int length = password.length();
        boolean hasUpperCase = !password.equals(password.toLowerCase());
        boolean hasLowerCase = !password.equals(password.toUpperCase());
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecialChar = password.matches(".*[!@#$%^&*+=?-].*");
        if(length>=15){
            return " Bro ! Are you able to remember this long password?";
        }
        else if (length >= 8 && hasUpperCase && hasLowerCase && hasDigit && hasSpecialChar) {
            return "Strong";
        } else if (length >= 6 && ((hasUpperCase && hasLowerCase) || (hasDigit && hasSpecialChar))) {
            return "Medium";
        } else {
            return "Weak";
        }

    }
}
