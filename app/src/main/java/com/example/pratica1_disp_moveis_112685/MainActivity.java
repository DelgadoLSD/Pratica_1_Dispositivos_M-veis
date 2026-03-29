package com.example.pratica1_disp_moveis_112685;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btnSoma, btnSub, btnProd, btnDiv;
    private TextView resultText;
    private EditText editTextNum1, editTextNum2;

    protected void calcular(String op){

        String num1Text = editTextNum1.getText().toString();
        String num2Text = editTextNum2.getText().toString();

        if(num1Text.isEmpty() || num2Text.isEmpty()){
            return;
        }

        double num1 = Double.parseDouble(num1Text);
        double num2 = Double.parseDouble(num2Text);
        double resp = 0;

        if(op.equals("+")) resp = num1+num2;
        else if(op.equals("-")) resp = num1-num2;
        else if(op.equals("*")) resp = num1*num2;
        else if(op.equals("/")){
            if(num2 == 0){
                resultText.setText(getString(R.string.error));
                return;
            }
            resp = num1/num2;
        }

        resultText.setText(getString(R.string.result) + " " + resp);

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btnSoma = findViewById(R.id.btnSoma);
        btnSub = findViewById(R.id.btnSub);
        btnProd = findViewById(R.id.btnProd);
        btnDiv = findViewById(R.id.btnDiv);
        editTextNum1 = findViewById(R.id.editTextNum1);
        editTextNum2 = findViewById(R.id.editTextNum2);
        resultText = findViewById(R.id.resultText);

        btnSoma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcular("+");
            }
        });

        btnSub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcular("-");
            }
        });

        btnProd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcular("*");
            }
        });

        btnDiv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcular("/");
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}