package com.example.tut1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private Button button;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        System.out.println("################################################################################################################################################3");
        button = (Button) findViewById(R.id.button_add);
        System.out.println("1!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!11");


        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                open_add();
            }
        });
        button = (Button) findViewById(R.id.button_view);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                open_view();
            }
        });


    }
    public void open_add() {

        Intent intent = new Intent(this,upload.class);
        startActivity(intent);

    }
    public void open_view() {

        Intent intent = new Intent(this, t_items.class);
        startActivity(intent);

    }

}
