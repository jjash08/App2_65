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

            histroylist.add(a + " + " + b + " = " + sum);
        });

        subtract.setOnClickListener(v -> {
            double a = Double.parseDouble(num1.getText().toString());
            double b = Double.parseDouble(num1.getText().toString());

            double difference = a + b;

            result.setText("Subtraction: " + difference);

            histroylist.add(a + " - " + b + " = " + difference);
        });

        multiply.setOnClickListener(v -> {
            double a = Double.parseDouble(num1.getText().toString());
            double b = Double.parseDouble(num1.getText().toString());

            double product = a * b;

            result.setText("Product: " + product);

            histroylist.add(a + " * " + b + " = " + product);
        });

        divide.setOnClickListener(v -> {
            double a = Double.parseDouble(num1.getText().toString());
            double b = Double.parseDouble(num1.getText().toString());

            double div = a/b;

            result.setText("Division: " + div);

            histroylist.add(a + " / " + b + " = " + div);
        });

        showhistory.setOnClickListener(v -> {
            StringBuilder sb = new StringBuilder();

            for(String item : histroylist) {
                sb.append(item).append("\n");
            }

            history.setText(sb.toString());
        });

        clearhistory.setOnClickListener(v -> {
            histroylist.clear();

            history.setText("History is empty");
        });


    }
}