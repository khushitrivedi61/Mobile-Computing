package com.example.program9;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText first, second;
    private TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        first = findViewById(R.id.etFirst);
        second = findViewById(R.id.etSecond);
        result = findViewById(R.id.tvResult);

        findViewById(R.id.btnAdd).setOnClickListener(v -> calculate("+"));
        findViewById(R.id.btnSubtract).setOnClickListener(v -> calculate("-"));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> calculate("*"));
        findViewById(R.id.btnDivide).setOnClickListener(v -> calculate("/"));
        findViewById(R.id.btnMod).setOnClickListener(v -> calculate("%"));

        Button clear = findViewById(R.id.btnClear);
        clear.setOnClickListener(v -> {
            first.setText("");
            second.setText("");
            result.setText("Result: ");
        });
    }

    private void calculate(String operator) {
        String a = first.getText().toString().trim();
        String b = second.getText().toString().trim();

        if (a.isEmpty() || b.isEmpty()) {
            Toast.makeText(this, "Enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double num1 = Double.parseDouble(a);
            double num2 = Double.parseDouble(b);
            double answer;

            switch (operator) {
                case "+":
                    answer = num1 + num2;
                    break;
                case "-":
                    answer = num1 - num2;
                    break;
                case "*":
                    answer = num1 * num2;
                    break;
                case "/":
                    if (num2 == 0) {
                        Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    answer = num1 / num2;
                    break;
                default:
                    if (num2 == 0) {
                        Toast.makeText(this, "Cannot find remainder with zero", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    answer = num1 % num2;
                    break;
            }

            result.setText("Result: " + answer);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }
}