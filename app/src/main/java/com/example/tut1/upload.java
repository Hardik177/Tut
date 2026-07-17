package com.example.tut1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class upload extends AppCompatActivity{

    private EditText nameEditText;
    private EditText feesEditText;
    private EditText dateEditText;
    private EditText stdEditText;


    private DatabaseReference mDatabaseRef;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate ( savedInstanceState );
        setContentView(R.layout.activity_uploads);
        Button uploadBtn = findViewById(R.id.uploadBtn);
        nameEditText = findViewById(R.id.nameEditText);
        feesEditText = findViewById ( R.id.feesEditText );
        dateEditText=findViewById(R.id.dateEditText);
        stdEditText=findViewById(R.id.stdEditText);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        uploadBtn =(Button)findViewById(R.id.uploadBtn);
        mDatabaseRef = FirebaseDatabase.getInstance().getReference("Student");

        uploadBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){
                DateFormat df=new SimpleDateFormat("yyyy/MM/dd");
                try {
                    uploadFile();
                } catch (ParseException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private void uploadFile() throws ParseException {

        student S = new student(nameEditText.getText().toString().trim(), Integer.parseInt(String.valueOf(feesEditText.getText ())),dateEditText.getText().toString().trim(),dateEditText.getText().toString().trim(), Integer.parseInt(String.valueOf(feesEditText.getText ())),Integer.parseInt(stdEditText.getText().toString().trim()));

        mDatabaseRef.push().setValue(S);
        Toast.makeText(upload.this,"Data inserted succesfully",Toast.LENGTH_LONG).show();
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);

    }

}
