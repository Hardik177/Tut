package com.example.tut1;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class t_items extends AppCompatActivity implements RecyclerAdapter.OnItemClickListener{

    private RecyclerView mRecyclerView;
    private RecyclerAdapter mAdapter;
    private DatabaseReference mDatabaseRef;
    private ValueEventListener mDBListener;
    private List<student> mS;
    private void openDetailActivity(String name,int fees,String date,String LastPayDate,int DueFees,int std,String Key){
        System.out.println("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");

        Intent intent = new Intent(this, detail.class);
        intent.putExtra("NAME_KEY",name);
        intent.putExtra("FEES_KEY",fees);
        intent.putExtra("DATE_KEY",date);
        intent.putExtra("LASTPAYDATE_KEY",LastPayDate);
        intent.putExtra("DUEFEES_KEY",DueFees);
        intent.putExtra("STD_KEY",std);
        intent.putExtra("KEY_KEY",Key);


        startActivity(intent);
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        System.out.println("bbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbbb");

        super.onCreate ( savedInstanceState );
        setContentView ( R.layout.activity_items );

        mRecyclerView = findViewById(R.id.mRecyclerView);
        mRecyclerView.setHasFixedSize(true);
        mRecyclerView.setLayoutManager(new LinearLayoutManager (this));



        mS = new ArrayList<> ();
        mAdapter = new RecyclerAdapter (t_items.this, mS);
        mRecyclerView.setAdapter(mAdapter);
        mAdapter.setOnItemClickListener(t_items.this);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        mDatabaseRef = FirebaseDatabase.getInstance().getReference("Student");
        mDBListener = mDatabaseRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {

                mS.clear();
                System.out.println("ccccccccccccccccccccccccccccccccccccccccccccccccc");

                for (DataSnapshot teacherSnapshot : dataSnapshot.getChildren()) {
                    student upload = teacherSnapshot.getValue(student.class);
                    Log.v("E_VALUE","Data"+dataSnapshot.getValue());
                    upload.setKey(teacherSnapshot.getKey());

                    mS.add(upload);
                }

                mAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {

                Toast.makeText(t_items.this, databaseError.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

    }
    public void onItemClick(int position) {
        student clickedTeacher=mS.get(position);
        String sname=clickedTeacher.getName();
        int sfees = clickedTeacher.getFees();
        String sdate = clickedTeacher.getDate();
        String slastpaydate = clickedTeacher.getLastPayDate();
        int sduefees = clickedTeacher.getDueFees();
        int sstd = clickedTeacher.getStd();
        String skey=clickedTeacher.getKey();
        System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@");

        openDetailActivity(sname,sfees,sdate,slastpaydate,sduefees,sstd,skey);
    }



    protected void onDestroy() {
        super.onDestroy();
        mDatabaseRef.removeEventListener(mDBListener);
    }

}
