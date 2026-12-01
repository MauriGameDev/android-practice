package com.example.wordroomapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

public class WordListAdapter
        extends ListAdapter<Word, WordListAdapter.WordViewHolder> {

    public WordListAdapter() {
        super(DIFF_CALLBACK);
    }

    private static final DiffUtil.ItemCallback<Word> DIFF_CALLBACK =
            new DiffUtil.ItemCallback<Word>() {

                @Override
                public boolean areItemsTheSame(
                        @NonNull Word oldItem,
                        @NonNull Word newItem) {
                    return oldItem.getWord().equals(newItem.getWord());
                }

                @Override
                public boolean areContentsTheSame(
                        @NonNull Word oldItem,
                        @NonNull Word newItem) {
                    return oldItem.getWord().equals(newItem.getWord());
                }
            };

    @NonNull
    @Override
    public WordViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.recyclerview_item, parent, false);

        return new WordViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(
            @NonNull WordViewHolder holder, int position) {

        Word current = getItem(position);
        holder.bind(current.getWord());
    }

    static class WordViewHolder extends RecyclerView.ViewHolder {

        private final TextView wordItemView;

        WordViewHolder(View itemView) {
            super(itemView);
            wordItemView = itemView.findViewById(R.id.textView);
        }

        void bind(String word) {
            wordItemView.setText(word);
        }
    }
}