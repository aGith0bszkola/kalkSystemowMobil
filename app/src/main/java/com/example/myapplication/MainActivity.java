package com.example.myapplication;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class MainActivity extends AppCompatActivity {

    Button button1,button2,button3,button4,button5,button6,button7,button8,button9,buttonA,buttonB,buttonC,buttonD,buttonE,buttonF,buttonPolicz, buttonWyczysc;
    Spinner spinner1, spinner2;
    TextView textView;
    int zSystemu = 10, naSystem=10;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        button5 = findViewById(R.id.button5);
        button6 = findViewById(R.id.button6);
        button7 = findViewById(R.id.button7);
        button8 = findViewById(R.id.button8);
        button9 = findViewById(R.id.button9);
        buttonA = findViewById(R.id.button10);
        buttonB = findViewById(R.id.button11);
        buttonC = findViewById(R.id.button12);
        buttonD = findViewById(R.id.button13);
        buttonE = findViewById(R.id.button14);
        buttonF = findViewById(R.id.button15);
        buttonPolicz = findViewById(R.id.button26);
        buttonWyczysc = findViewById(R.id.button27);
        spinner1 = findViewById(R.id.spinner);
        spinner2 = findViewById(R.id.spinner3);
        textView = findViewById(R.id.textView);
        Button[] buttons = new Button[]{button1,button2,button3,button4,button5,button6,button7,button8,button9,buttonA,buttonB,buttonC,buttonD,buttonE,buttonF};
        spinner1.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                        zSystemu = i + 2;

                        for (int j = 0; j < buttons.length; j++) {
                            buttons[j].setEnabled(j < zSystemu);
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> adapterView) {
                    }
                }
        );
        spinner2.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                naSystem = i +2;
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });
        for (int i = 0; i < buttons.length; i++) {
            int finalI = i;
            buttons[i].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if(textView.getText().toString().equals("0")){
                        textView.setText("");
                    }
                    if(finalI<10){
                        textView.setText(textView.getText().toString()+finalI);

                    }else{
                        textView.setText(textView.getText().toString()+ (char)(finalI+55));
                    }
                }
            });
        }
        buttonPolicz.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        int liczbaDziesietnych = Kalkulator.przeliczNaSystemDziesietny(textView.getText().toString(),zSystemu);
                        String wynik = Kalkulator.przeliczZSystemuDziesietnego(liczbaDziesietnych, naSystem);
                        textView.setText(wynik);
                    }
                }
        );
    }

}