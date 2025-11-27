package com.example.exam;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class BookDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_detail);

        // Get references to the views
        TextView titleTextView = findViewById(R.id.bookTitle);
        TextView authorTextView = findViewById(R.id.bookAuthor);
        TextView typeTextView = findViewById(R.id.bookType);
        TextView dateTextView = findViewById(R.id.bookDate);
        ImageView coverImageView = findViewById(R.id.bookCover);

        // Get the data from the Intent
        Intent intent = getIntent();
        String title = intent.getStringExtra("title");
        String author = intent.getStringExtra("author");
        String type = intent.getStringExtra("type");
        String publishDate = intent.getStringExtra("publishDate");
        int imageResource = intent.getIntExtra("imageResource", 0);

        // Set the data to the views
        titleTextView.setText(title);
        authorTextView.setText(author);
        typeTextView.setText(type);
        dateTextView.setText(publishDate);
        coverImageView.setImageResource(imageResource);
    }
}