package com.example.app2_65;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText num1, num2;
    Button add, subtract, multiply, divide, showhistory, clearhistory;
    TextView result, history;
    ArrayList<String> histroylist = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        add = findViewById(R.id.add);
        subtract = findViewById(R.id.subtract);
        result = findViewById(R.id.result);
        showhistory = findViewById(R.id.showhistory);
        clearhistory = findViewById(R.id.clearhistory);

        add.setOnClickListener(v -> {
            double a = Double.parseDouble(num1.getText().toString());
            double b = Double.parseDouble(num1.getText().toString());

            double sum = a + b;

            result.setText("Addition: " + sum);
        });

        subtract.setOnClickListener(v -> {
            double a = Double.parseDouble(num1.getText().toString());
            double b = Double.parseDouble(num1.getText().toString());

            double difference = a + b;

            result.setText("Subtraction: " + difference);
        });

        multiply.setOnClickListener(v -> {
            double a = Double.parseDouble(num1.getText().toString());
            double b = Double.parseDouble(num1.getText().toString());

            double product = a + b;

            result.setText("Subtraction: " + product);
        });

        divide.setOnClickListener(v -> {
            double a = Double.parseDouble(num1.getText().toString());
            double b = Double.parseDouble(num1.getText().toString());

            double div = a + b;

            result.setText("Subtraction: " + div);
        });


    }
}