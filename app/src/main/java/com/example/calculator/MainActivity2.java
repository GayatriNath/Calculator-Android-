package com.example.calculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity implements View.OnClickListener{
    Button basic,bsin,bcos,btan,blog;
    TextView result2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_main2);
        result2 = findViewById(R.id.result2);
        bsin = findViewById(R.id.sin);
        bcos = findViewById(R.id.cos);
        btan = findViewById(R.id.tan);
        blog = findViewById(R.id.log);

        basic = findViewById(R.id.basic);

        basic.setOnClickListener(this);
        bsin.setOnClickListener(this);
        bcos.setOnClickListener(this);
        btan.setOnClickListener(this);
        blog.setOnClickListener(this);

        try{
            Intent i = getIntent();
         String s2 =    i.getStringExtra("myvalue2");
         result2.setText(s2);

        }catch (Exception e){
            result2.setText("Error");

        }

    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if(id== R.id.basic){

            Intent newIntent = new Intent(MainActivity2.this,MainActivity.class);

            newIntent.putExtra("myvalue",result2.getText().toString());
            startActivity(newIntent);

        }
        if(id==R.id.sin){
            result2.setText(result2.getText()+"sin");


        }

        if(id==R.id.cos){
            result2.setText(result2.getText()+"cos");
        }

        if(id==R.id.tan){
            result2.setText(result2.getText()+"tan");
        }

        if(id==R.id.log){
            result2.setText(result2.getText()+"log");
        }

    }
}