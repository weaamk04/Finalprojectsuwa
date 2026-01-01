package com.example.afinal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class NotificationsAdapter extends RecyclerView.Adapter<NotificationsAdapter.VH> {

    private final ArrayList<String> notifications;

    public NotificationsAdapter(ArrayList<String> notifications) {
        this.notifications = notifications;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_notification, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        holder.tvNotificationText.setText(notifications.get(position));
    }

    @Override
    public int getItemCount() {
        return notifications.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvNotificationText;

        VH(@NonNull View itemView) {
            super(itemView);
            tvNotificationText = itemView.findViewById(R.id.tvNotificationText);
        }
    }
}
