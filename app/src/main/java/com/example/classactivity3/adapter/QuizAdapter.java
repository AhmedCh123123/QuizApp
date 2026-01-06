package com.example.classactivity3.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.classactivity3.R;
import com.example.classactivity3.TakeQuizActivity;
import com.example.classactivity3.model.QuizWithQuestions;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class QuizAdapter extends RecyclerView.Adapter<QuizAdapter.QuizViewHolder> {

    public static final String EXTRA_QUIZ = "com.example.classactivity3.EXTRA_QUIZ";
    private List<QuizWithQuestions> quizzes = new ArrayList<>();

    @NonNull
    @Override
    public QuizViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_quiz, parent, false);
        return new QuizViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull QuizViewHolder holder, int position) {
        QuizWithQuestions currentQuiz = quizzes.get(position);
        holder.textViewTitle.setText(currentQuiz.quiz.getTitle());

        int questionCount = currentQuiz.questions != null ? currentQuiz.questions.size() : 0;
        holder.textViewQuestionCount.setText(String.format(Locale.getDefault(), "%d Questions", questionCount));
    }

    @Override
    public int getItemCount() {
        return quizzes.size();
    }

    public void setQuizzes(List<QuizWithQuestions> quizzes) {
        this.quizzes = quizzes;
        notifyDataSetChanged();
    }

    // VVV --- VIEW HOLDER SUB-CLASS (MODIFIED) --- VVV
    class QuizViewHolder extends RecyclerView.ViewHolder {
        private final TextView textViewTitle;
        private final TextView textViewQuestionCount;

        public QuizViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewTitle = itemView.findViewById(R.id.text_view_quiz_title);
            textViewQuestionCount = itemView.findViewById(R.id.text_view_question_count);

            // Set the click listener on the item view
            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    QuizWithQuestions clickedQuiz = quizzes.get(position);
                    Context context = v.getContext();
                    Intent intent = new Intent(context, TakeQuizActivity.class);
                    // Pass the entire QuizWithQuestions object to the new activity
                    intent.putExtra(EXTRA_QUIZ, clickedQuiz);
                    context.startActivity(intent);
                }
            });
        }
    }
}
