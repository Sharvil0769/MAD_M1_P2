package com.example.mad_m1_p1;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private TextView num1, num2;
    private Spinner spinner2;
    private Button button2;
    private TextView result;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        spinner2 = findViewById(R.id.spinner2);
        result =  findViewById(R.id.result);
        button2 = findViewById(R.id.button2);

        ArrayList<String> oplist = new ArrayList<>();
        oplist.add("+");
        oplist.add("-");
        oplist.add("/");
        oplist.add("*");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,R.layout.dropdown,R.id.textView,oplist);
        spinner2.setAdapter(adapter);
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String num3 = num1.getText().toString();
                String num4 = num2.getText().toString();
                String operator = spinner2.getSelectedItem().toString();
                double n1 = Double.parseDouble(num3);
                double n2 = Double.parseDouble(num4);
                double r = 0.0;
                switch (operator)
                {

                    case"+":
                        r= n1+n2;
                        break;
                    case"-":
                        r= n1-n2;
                        break;
                    case"*":
                        r= n1*n2;
                        break;
                    case"/":
                        r=n1/n2;
                        break;

                }
                result.setText(String.valueOf(r));
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}