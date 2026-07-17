package com.example.tut1;
import com.google.firebase.database.Exclude;

public class student {
    private String name;
    private String date;
    private String key;
    private String LastPayDate;
    private int DueFees;
    private int Fees;
    private int position;
    private int std;
    public student() {
        //empty constructor needed
    }
    public student( int position){
        this.position = position;
    }
    public student(String name,int Fees,String date1,String LastPayDate,int DueFees,int std) {

        this.name = name;
        this.date = date1;
        this.Fees = Fees;
        this.LastPayDate=LastPayDate;
        this.DueFees=DueFees;
        this.std=std;
    }


    public int getFees() {

        return Fees;
    }
    public void setFees(int Fees) {
        this.Fees = Fees;
    }
    public int getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

     public String getDate() {
        return date;
    }
    public void setDate(String date) {
        this.date = date;
    }

    public int getDueFees() {
        return DueFees;
    }
    public void setDueFees(int DueFees) {
        this.DueFees = DueFees;
    }

    public int getStd() {
        return std;
    }
    public void setStd(int std) {
        this.std = std;
    }


    public String getLastPayDate() {

        return LastPayDate;
    }
    public void setLastPayDate(String LastPayDate) {
        this.LastPayDate = LastPayDate;
    }


    @Exclude
    public String getKey() {
        return key;
    }
    @Exclude
    public void setKey(String key) {
        this.key = key;
    }
}
