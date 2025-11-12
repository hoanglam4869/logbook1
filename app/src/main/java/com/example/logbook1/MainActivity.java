package com.example.logbook1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etInput = findViewById(R.id.etInput);
        etInput.setEnabled(false);

        int[] numBtns = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};

        View.OnClickListener numClick = v -> {
            Button b = (Button) v;
            etInput.append(b.getText());
        };

        for (int id : numBtns) findViewById(id).setOnClickListener(numClick);

        findViewById(R.id.btnAdd).setOnClickListener(v -> addOp("+"));
        findViewById(R.id.btnSub).setOnClickListener(v -> addOp("-"));
        findViewById(R.id.btnMul).setOnClickListener(v -> addOp("*"));
        findViewById(R.id.btnDiv).setOnClickListener(v -> addOp("/"));
        findViewById(R.id.btnClear).setOnClickListener(v -> etInput.setText(""));
        findViewById(R.id.btnEqual).setOnClickListener(v -> calc());
    }

    void addOp(String op) {
        String s = etInput.getText().toString();
        if (s.isEmpty()) {
            Toast.makeText(this, "Enter a number first", Toast.LENGTH_SHORT).show();
            return;
        }
        char last = s.charAt(s.length() - 1);
        if ("+-*/".indexOf(last) != -1)
            etInput.setText(s.substring(0, s.length() - 1) + op);
        else etInput.append(op);
    }

    void calc() {
        String s = etInput.getText().toString();
        if (s.isEmpty()) return;
        try {
            etInput.setText(String.valueOf(eval(s)));
        } catch (Exception e) {
            Toast.makeText(this, "Invalid Expression", Toast.LENGTH_SHORT).show();
        }
    }

    double eval(String s) {
        if (s.contains("+")) {
            String[] p = s.split("\\+");
            return Double.parseDouble(p[0]) + Double.parseDouble(p[1]);
        } else if (s.contains("-")) {
            String[] p = s.split("-");
            return Double.parseDouble(p[0]) - Double.parseDouble(p[1]);
        } else if (s.contains("*")) {
            String[] p = s.split("\\*");
            return Double.parseDouble(p[0]) * Double.parseDouble(p[1]);
        } else if (s.contains("/")) {
            String[] p = s.split("/");
            double b = Double.parseDouble(p[1]);
            if (b == 0) throw new ArithmeticException();
            return Double.parseDouble(p[0]) / b;
        }
        throw new IllegalArgumentException();
    }
}