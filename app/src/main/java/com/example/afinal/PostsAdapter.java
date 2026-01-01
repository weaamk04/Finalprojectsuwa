package com.example.afinal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PostsAdapter extends RecyclerView.Adapter<PostsAdapter.VH> {

    public interface OnStoryClickListener {
        void onStoryClick(String userName, int userImage);
    }

    private final List<PostModel> posts;
    private final OnStoryClickListener listener;

    public PostsAdapter(List<PostModel> posts, OnStoryClickListener listener) {
        this.posts = posts;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_post, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        PostModel p = posts.get(position);

        holder.txtUserName.setText(p.userName);
        holder.imgUser.setImageResource(p.userImage);
        holder.imgPost.setImageResource(p.postImage);

        holder.imgUser.setOnClickListener(v -> {
            if (listener != null) {
                listener.onStoryClick(p.userName, p.userImage);
            }
        });
    }

    @Override
    public int getItemCount() {
        return posts.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        ImageView imgUser, imgPost;
        TextView txtUserName;

        VH(@NonNull View itemView) {
            super(itemView);
            imgUser = itemView.findViewById(R.id.imgUser);
            imgPost = itemView.findViewById(R.id.imgPost);
            txtUserName = itemView.findViewById(R.id.txtUserName);
        }
    }
}
