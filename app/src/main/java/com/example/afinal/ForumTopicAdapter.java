package com.example.afinal;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class ForumTopicAdapter extends ArrayAdapter<String> {

    public ForumTopicAdapter(@NonNull Context context, @NonNull List<String> titles) {
        super(context, 0, titles);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.item_forum_topic, parent, false);
        }

        TextView txtTitle = view.findViewById(R.id.txtTitle);
        TextView txtSubtitle = view.findViewById(R.id.txtSubtitle);

        String title = getItem(position);
        txtTitle.setText(title);
        txtSubtitle.setText("Brief description of the topic.");

        return view;
    }
}
