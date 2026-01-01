package com.example.afinal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class StoriesAdapter extends RecyclerView.Adapter<StoriesAdapter.StoryVH> {
    private final List<Story> stories;

    public StoriesAdapter(List<Story> stories) { this.stories = stories; }

    @NonNull
    @Override
    public StoryVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_story, parent, false);
        return new StoryVH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull StoryVH holder, int position) {
        Story s = stories.get(position);
        holder.txtName.setText(s.userName);
        holder.imgAvatar.setImageResource(s.userImageRes);
    }

    @Override
    public int getItemCount() { return stories.size(); }

    static class StoryVH extends RecyclerView.ViewHolder {
        ImageView imgAvatar; TextView txtName;
        StoryVH(@NonNull View itemView) {
            super(itemView);
            imgAvatar = itemView.findViewById(R.id.imgAvatar);
            txtName = itemView.findViewById(R.id.txtName);
        }
    }
}
