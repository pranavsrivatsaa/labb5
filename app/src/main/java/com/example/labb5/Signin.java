package com.example.labb5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Signin extends AppCompatActivity {

    EditText eusername, epwd;
    Button login;
    int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signin);

        eusername = (EditText) findViewById(R.id.username);
        epwd = (EditText) findViewById(R.id.password);
        login = (Button) findViewById(R.id.login);

        String e = getIntent().getStringExtra("email");
        String p = getIntent().getStringExtra("userpwd");
        final String regemail = (e == null) ? "" : e;
        final String regpwd = (p == null) ? "" : p;

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String newemail = eusername.getText().toString().trim();
                String newpwd = epwd.getText().toString();

                if (regemail.length() > 0 && regemail.equals(newemail) && regpwd.equals(newpwd)) {
                    Toast.makeText(Signin.this, "Login Successful",
                            Toast.LENGTH_LONG).show();
                    Intent intent = new Intent(Signin.this, Welcome.class);
                    startActivity(intent);
                    eusername.setText("");
                    epwd.setText("");
                } else {
                    count++;
                    if (count >= 3) {
                        login.setEnabled(false);
                        Toast.makeText(Signin.this,
                                "Login Failed 3 times. Login button disabled.",
                                Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(Signin.this, "Login Failed " + count,
                                Toast.LENGTH_LONG).show();
                    }
                }
            }
        });
    }
}