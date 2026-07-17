package com.example.tut1;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;

import com.example.tut1.student;

public  class RecyclerAdapter extends RecyclerView.Adapter<RecyclerAdapter.RecyclerViewHolder>{
    private Context mContext;
    private List<student> students;
    private OnItemClickListener mListener;

    public RecyclerAdapter(Context context, List<student> uploads) {
        mContext = context;
        students = uploads;
    }

    @Override
    public RecyclerViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(mContext).inflate(R.layout.activity_row, parent, false);
        return new RecyclerViewHolder(v);
    }

    @Override
    public void onBindViewHolder(RecyclerViewHolder holder, int position) {
        student currentTeacher = students.get(position);
        holder.nameTextView.setText(currentTeacher.getName());
        holder.stdTextView.setText("STD : "+Integer.toString(currentTeacher.getStd()));
        holder.dateTextView.setText(currentTeacher.getDate());
    }

    @Override
    public int getItemCount() {
        return students.size();
    }

    public class RecyclerViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        public TextView nameTextView,stdTextView,dateTextView;

        public RecyclerViewHolder(View itemView) {

            super(itemView);

            nameTextView =itemView.findViewById ( R.id.nameTextView );
            stdTextView = itemView.findViewById(R.id.stdTextView);
           dateTextView = itemView.findViewById(R.id.dateTextView);

            itemView.setOnClickListener(this);
        }

        @Override
        public void onClick(View v) {

            if (mListener != null) {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    mListener.onItemClick(position);
                }
            }
        }
    }

    public interface OnItemClickListener {

        void onItemClick(int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {

        mListener = listener;
    }

}
