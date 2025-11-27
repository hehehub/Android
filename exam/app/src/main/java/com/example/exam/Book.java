package com.example.exam;

public class Book {
    private String title;
    private String author;
    private String type;
    private String publishDate;
    private int imageResource; // Resource ID for the book image

    public Book(String title, String author, String type, String publishDate, int imageResource) {
        this.title = title;
        this.author = author;
        this.type = type;
        this.publishDate = publishDate;
        this.imageResource = imageResource;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getType() {
        return type;
    }

    public String getPublishDate() {
        return publishDate;
    }

    public int getImageResource() {
        return imageResource;
    }
}