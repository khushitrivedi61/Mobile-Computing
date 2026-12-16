package com.example.katy;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class ToastActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_toast);


        TextView txt1 = findViewById(R.id.txt1);
        TextView txt2 = findViewById(R.id.txt2);
        Button btn = findViewById(R.id.btn);

        btn.setOnClickListener(v -> {

            txt1.setText("Hiii");
            txt2.setText("behenoo");
            Toast.makeText(this, "Button clicked Successfully", Toast.LENGTH_LONG).show();
        });

    }
}