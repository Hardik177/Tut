package com.example.tut1;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;


public class detail extends AppCompatActivity implements d.ExampleDialogListener{

    TextView nameDetailTextView,feesDetailTextView,dateDetailTextView,lastpaydateDetailTextView,duefeesDetailTextView,stdDetailTextView;
    private Button button_pay;
    private DatabaseReference mDatabaseRef;

    private void initializeWidgets(){
        nameDetailTextView= findViewById(R.id.nameDetailTextView);
        feesDetailTextView= findViewById(R.id.feesDetailTextView);
        dateDetailTextView= findViewById(R.id.dateDetailTextView);
        lastpaydateDetailTextView=findViewById(R.id.lastpaydateDetailTextView);
        duefeesDetailTextView=findViewById(R.id.duefeesDetailTextView);
        stdDetailTextView=findViewById(R.id.stdDetailTextView);
    }



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        button_pay= (Button) findViewById(R.id.button_pay);
        button_pay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDialog();
            }
        });
        initializeWidgets();
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        //RECEIVE DATA FROM ITEMSACTIVITY VIA INTENT
        Intent i=this.getIntent();
        String name=i.getExtras().getString("NAME_KEY");
        int fees=i.getExtras().getInt("FEES_KEY");
        String date =i.getExtras().getString("DATE_KEY");
        String lastpaydate =i.getExtras().getString("LASTPAYDATE_KEY");

        int duefees=i.getExtras().getInt("DUEFEES_KEY");
        int std=i.getExtras().getInt("STD_KEY");

        //SET RECEIVED DATA TO TEXTVIEWS AND IMAGEVIEWS
        nameDetailTextView.setText(name);
        feesDetailTextView.setText("Fees  :  "+Integer.toString(fees));
        dateDetailTextView.setText("Admission Date  :  "+date);
        lastpaydateDetailTextView.setText("Last Payment Date  :   "+lastpaydate);
        duefeesDetailTextView.setText("Amount Due  :   "+Integer.toString(duefees));
        stdDetailTextView.setText("Current Standard  :   "+Integer.toString(std));


    }
    public void openDialog() {
        d exampleDialog = new d();
        exampleDialog.show(getSupportFragmentManager(), "example dialog");
    }


    @Override
    public void applyTexts(int AmountPaid,int AmountAdd) {
        Intent i=this.getIntent();
        String name=i.getExtras().getString("NAME_KEY");
        int fees=i.getExtras().getInt("FEES_KEY");
        String date =i.getExtras().getString("DATE_KEY");
        String lastpaydate =getDateToday();
        int duefees=i.getExtras().getInt("DUEFEES_KEY");
        duefees=duefees-AmountPaid+AmountAdd;
        int std=i.getExtras().getInt("STD_KEY");
        String Key=i.getExtras().getString("KEY_KEY");
        mDatabaseRef = FirebaseDatabase.getInstance().getReference("Student").child(Key);
        student s=new student(name,fees,date,lastpaydate,duefees,std);
        mDatabaseRef.setValue(s);
        lastpaydateDetailTextView.setText("Last Payment Date  :   "+getDateToday());
        duefeesDetailTextView.setText("Amount Due  :   "+duefees);
        Intent intent = new Intent(this,detail.class);
        intent.putExtra("NAME_KEY",name);
        intent.putExtra("FEES_KEY",fees);
        intent.putExtra("DATE_KEY",date);
        intent.putExtra("LASTPAYDATE_KEY",lastpaydate);
        intent.putExtra("DUEFEES_KEY",duefees);
        intent.putExtra("STD_KEY",std);
        intent.putExtra("KEY_KEY",Key);

        startActivity(intent);

    }
    private String getDateToday(){
        DateFormat dateFormat=new SimpleDateFormat("dd/MM/yyyy");
        Date date=new Date();
        String today= dateFormat.format(date);
        return today;
    }
}
