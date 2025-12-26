package com.example.week2assignment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        Button androidbut=findViewById(R.id.androinbut);
        Button iosbut=findViewById(R.id.iosbut);
        Button fullstackbut=findViewById(R.id.fullstackbut);

        androidbut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent button=new Intent(MainActivity.this,androidtest.class);
                startActivity(button);
            }
        });
  iosbut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent iosbut=new Intent(MainActivity.this,ios.class);
                startActivity(iosbut);
            }
        });
  fullstackbut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent fullstack=new Intent(MainActivity.this,fullstack.class);
                startActivity(fullstack);
            }
        });



}}