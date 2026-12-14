package com.example.labb5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.regex.Pattern;

public class Signup extends AppCompatActivity {

    EditText username, pwd;
    Button signup;

    Pattern lowercase = Pattern.compile("^.*[a-z].*$");
    Pattern uppercase = Pattern.compile("^.*[A-Z].*$");
    Pattern number = Pattern.compile("^.*[0-9].*$");
    Pattern special = Pattern.compile("^.*[@#$%^&*(){},.;/].*$");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = (EditText) findViewById(R.id.username);
        pwd = (EditText) findViewById(R.id.password);
        signup = (Button) findViewById(R.id.signup);

        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = username.getText().toString().trim();
                String userpwd = pwd.getText().toString();

                if (email.length() == 0) {
                    Toast.makeText(Signup.this, "Username cannot be empty",
                            Toast.LENGTH_LONG).show();
                    return;
                }
                if (!isValidPassword(userpwd)) {
                    Toast.makeText(Signup.this,
                            "Invalid Password. It must have at least 8 characters, "
                                    + "an uppercase letter, a lowercase letter, a number "
                                    + "and a special character (@#$%^&*(){},.;/)",
                            Toast.LENGTH_LONG).show();
                    return;
                }

                Toast.makeText(Signup.this, "Signup Successful",
                        Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(Signup.this, Signin.class);
                intent.putExtra("email", email);
                intent.putExtra("userpwd", userpwd);
                startActivity(intent);
            }
        });
    }

    private boolean isValidPassword(String userpwd) {
        if (userpwd.length() < 8) {
            return false;
        }
        if (!lowercase.matcher(userpwd).matches()) {
            return false;
        }
        if (!uppercase.matcher(userpwd).matches()) {
            return false;
        }
        if (!number.matcher(userpwd).matches()) {
            return false;
        }
        if (!special.matcher(userpwd).matches()) {
            return false;
        }
        return true;
    }
}