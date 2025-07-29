package com.nicholastrimble.vacationscheduler.ui;

import android.content.Context;
import android.content.Intent;
import android.view.*;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.nicholastrimble.vacationscheduler.R;
import com.nicholastrimble.vacationscheduler.entities.Vacation;
import java.util.List;

public class VacationAdapter extends RecyclerView.Adapter<VacationAdapter.VacationViewHolder> {

    private final Context context;
    private final List<Vacation> vacationList;

    public VacationAdapter(Context context, List<Vacation> vacationList) {
        this.context = context;
        this.vacationList = vacationList;
    }

    @NonNull
    @Override
    public VacationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(context).inflate(R.layout.vacation_list_item, parent, false);
        return new VacationViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull VacationViewHolder holder, int position) {
        Vacation vacation = vacationList.get(position);
        holder.vacationItemView.setText(vacation.getTitle());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, VacationDetailActivity.class);
            intent.putExtra("id", vacation.getId());
            intent.putExtra("title", vacation.getTitle());
            intent.putExtra("hotel", vacation.getHotel());
            intent.putExtra("start", vacation.getStartDate());
            intent.putExtra("end", vacation.getEndDate());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return vacationList.size();
    }

    public static class VacationViewHolder extends RecyclerView.ViewHolder {
        public final TextView vacationItemView;

        public VacationViewHolder(View itemView) {
            super(itemView);
            vacationItemView = itemView.findViewById(R.id.vacationItemTextView);
        }
    }
}