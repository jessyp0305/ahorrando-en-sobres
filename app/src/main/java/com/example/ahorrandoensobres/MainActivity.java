package com.example.ahorrandoensobres;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView tv = new TextView(this);
        tv.setText("Ahorrando en sobres — v0.1");
        tv.setTextSize(22f);
        tv.setPadding(40, 200, 40, 200);

        setContentView(tv);
    }
}