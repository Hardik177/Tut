package com.example.tut1;

import com.google.firebase.firestore.Exclude;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Note {
    private String documentId;
    private String Name;
    private Date date;
    private int Fees;

    public Note() {
        //public no-arg constructor needed
    }

    @Exclude
    public String getDocumentId() {
        return documentId;
    }

    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }

    public Note(String Name, Date date,int Fees) throws ParseException {
        this.Name = Name;
        this.date = date;
        this.Fees=Fees;

    }

    public String getName() {
        return Name;
    }

    public Date getDate() {
        return date;
    }

    public int getFees() {
        return Fees;
    }
}