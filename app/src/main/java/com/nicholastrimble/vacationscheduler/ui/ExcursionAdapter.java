package com.nicholastrimble.vacationscheduler.ui;

<<<<<<< HEAD
import android.content.Context;
import android.content.Intent;
=======
>>>>>>> 66c4918b0bb086b344e6febdbc1a0d367e71602b
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

<<<<<<< HEAD
import com.wgu.pa.R;
import com.wgu.pa.entities.Excursion;

import java.util.List;

//sets up the RecyclerView list
public class ExcursionAdapter extends RecyclerView.Adapter<ExcursionAdapter.ExcursionViewHolder> {
    private List<Excursion> mExcursions;
    private final Context context;
    private final LayoutInflater mInflater;
    class ExcursionViewHolder extends RecyclerView.ViewHolder {

        private final TextView excursionItemView;
//        private final TextView excurstionItemView2;

        private ExcursionViewHolder(View itemView) {
            super(itemView);
            excursionItemView = itemView.findViewById(R.id.textView3);
//            excurstionItemView2 = itemView.findViewById(R.id.textView4);
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int position = getAdapterPosition();
                    final Excursion current = mExcursions.get(position);
                    Intent intent = new Intent(context, ExcursionDetails.class);
                    intent.putExtra("id", current.getExcursionID());
                    intent.putExtra("title", current.getExcursionTitle());
                    intent.putExtra("vacationID", current.getVacationID());
                    intent.putExtra("excursionDate", current.getExcursionDate());
                    context.startActivity(intent);
=======
import com.nicholastrimble.vacationscheduler.entities.Excursion;

import java.util.ArrayList;
import java.util.List;

public class ExcursionAdapter extends RecyclerView.Adapter<ExcursionAdapter.ExcursionHolder> {
    private List<Excursion> excursions = new ArrayList<>();
    private OnItemClickListener listener;

    @NonNull
    @Override
    public ExcursionHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.excursion_item, parent, false);
        return new ExcursionHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ExcursionHolder holder, int position) {
        Excursion current = excursions.get(position);
        holder.textViewTitle.setText(current.title);
        holder.textViewDate.setText(current.date);
    }

    @Override
    public int getItemCount() {
        return excursions.size();
    }

    public void setExcursions(List<Excursion> excursions) {
        this.excursions = excursions;
        notifyDataSetChanged();
    }

    class ExcursionHolder extends RecyclerView.ViewHolder {
        private TextView textViewTitle;
        private TextView textViewDate;

        public ExcursionHolder(View itemView) {
            super(itemView);
            textViewTitle = itemView.findViewById(R.id.text_view_excursion_title);
            textViewDate = itemView.findViewById(R.id.text_view_excursion_date);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (listener != null && position != RecyclerView.NO_POSITION) {
                    listener.onItemClick(excursions.get(position));
>>>>>>> 66c4918b0bb086b344e6febdbc1a0d367e71602b
                }
            });
        }
    }

<<<<<<< HEAD
    public ExcursionAdapter(Context context) {
        mInflater = LayoutInflater.from(context);
        this.context = context;
    }

    @Override
    public ExcursionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = mInflater.inflate(R.layout.excursion_list_item, parent, false);
        return new ExcursionViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ExcursionViewHolder holder, int position) {
        if (mExcursions != null) {
            Excursion current = mExcursions.get(position);
            String title = current.getExcursionTitle();
            int vacationID = current.getVacationID();
            holder.excursionItemView.setText(title);
//            holder.excurstionItemView2.setText(Integer.toString(vacationID));
        } else {
            holder.excursionItemView.setText("No excursion title");
//            holder.excurstionItemView2.setText("No excursion id");
        }
    }

    public void setmExcursions(List<Excursion> excursions) {
        mExcursions = excursions;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        if (mExcursions != null) return mExcursions.size();
        else return 0;
    }
}
=======
    public interface OnItemClickListener {
        void onItemClick(Excursion excursion);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }
}

>>>>>>> 66c4918b0bb086b344e6febdbc1a0d367e71602b
