package com.example.tut1;




import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatDialogFragment;


public class d extends AppCompatDialogFragment {
    private EditText editTextAmountPaid,editTextAmountAdd;
    private ExampleDialogListener listener;

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());

        LayoutInflater inflater = getActivity().getLayoutInflater();
        View view = inflater.inflate(R.layout.activity_d, null);

        builder.setView(view)
                .setTitle("Payment")
                .setNegativeButton("cancel", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {

                    }
                })
                .setPositiveButton("ok", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        int AmountPaid=0,AmountAdd=0;

                        try {
                            AmountPaid=0;
                            AmountAdd=0;
                            AmountPaid = Integer.parseInt(editTextAmountPaid.getText().toString());
                        } catch (NumberFormatException nfe) {
                            AmountPaid=0;
                            nfe.printStackTrace();
                        }
                        try {AmountAdd=0;
                            AmountAdd = Integer.parseInt(editTextAmountAdd.getText().toString());
                        } catch (NumberFormatException nfe) {
                            AmountAdd=0;
                            nfe.printStackTrace();
                        }
                        listener.applyTexts(AmountPaid,AmountAdd);
                    }
                });

        editTextAmountPaid = view.findViewById(R.id.edit_AmountPaid);
        editTextAmountAdd = view.findViewById(R.id.edit_AmountAdd);


        return builder.create();
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);

        try {
            listener = (ExampleDialogListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() +
                    "must implement ExampleDialogListener");
        }
    }

    public interface ExampleDialogListener {
        void applyTexts(int AmountPaid,int AmountAdd);
    }
}