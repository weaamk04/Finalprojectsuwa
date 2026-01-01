package com.example.afinal;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class QuizListAdapter extends RecyclerView.Adapter<QuizListAdapter.VH> {

    interface OnQuizClickListener {
        void onQuizClick(int position);
    }

    private final List<QuizItem> quizzes;
    private final OnQuizClickListener listener;

    public QuizListAdapter(List<QuizItem> quizzes, OnQuizClickListener listener) {
        this.quizzes = quizzes;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_quiz, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        QuizItem item = quizzes.get(position);

        holder.txtTitle.setText(item.title);
        holder.imgStatus.setImageResource(
                item.isCompleted ? android.R.drawable.checkbox_on_background : android.R.drawable.presence_invisible
        );

        holder.itemView.setOnClickListener(v -> listener.onQuizClick(position));
    }

    @Override
    public int getItemCount() {
        return quizzes.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView txtTitle;
        ImageView imgStatus;

        VH(@NonNull View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.txtQuizTitle);
            imgStatus = itemView.findViewById(R.id.imgQuizStatus);
        }
    }
}
