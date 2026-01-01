package com.example.afinal;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class QuizListActivity extends AppCompatActivity {

    private RecyclerView rvQuizList;
    private QuizAdapter adapter;

    // بيانات بسيطة بدون أي كلاس جديد
    private final String[] quizTitles = {"Dart Basics", "Flutter UI", "OOP Quick"};
    private final boolean[] completed = {false, false, false};

    private final ActivityResultLauncher<Intent> quizLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    int index = result.getData().getIntExtra("quizIndex", -1);
                    boolean isCompleted = result.getData().getBooleanExtra("isCompleted", false);

                    if (index >= 0 && index < completed.length && isCompleted) {
                        completed[index] = true;
                        adapter.notifyItemChanged(index);
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_list);

        Toolbar toolbar = findViewById(R.id.toolbarQuizList);
        setSupportActionBar(toolbar);

        rvQuizList = findViewById(R.id.rvQuizList);
        rvQuizList.setLayoutManager(new LinearLayoutManager(this));

        adapter = new QuizAdapter();
        rvQuizList.setAdapter(adapter);
    }

    class QuizAdapter extends RecyclerView.Adapter<QuizAdapter.VH> {

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_quiz, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            holder.txtTitle.setText(quizTitles[position]);

            // status icon
            holder.imgStatus.setImageResource(
                    completed[position] ? android.R.drawable.presence_online : android.R.drawable.presence_invisible
            );

            holder.itemView.setOnClickListener(v -> {
                Intent i = new Intent(QuizListActivity.this, QuizActivity.class);
                i.putExtra("quizIndex", position);
                i.putExtra("quizTitle", quizTitles[position]);
                quizLauncher.launch(i);
            });
        }

        @Override
        public int getItemCount() {
            return quizTitles.length;
        }

        class VH extends RecyclerView.ViewHolder {
            TextView txtTitle;
            ImageView imgStatus;

            VH(@NonNull View itemView) {
                super(itemView);
                txtTitle = itemView.findViewById(R.id.txtQuizTitle);
                imgStatus = itemView.findViewById(R.id.imgQuizStatus);
            }
        }
    }
}