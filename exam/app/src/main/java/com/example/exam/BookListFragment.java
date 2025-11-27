package com.example.exam;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Arrays;
import java.util.List;

public class BookListFragment extends Fragment {

    public BookListFragment() {
        // 必须有一个空构造函数
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_book_list, container, false);

        RecyclerView recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // 创建书籍列表
        List<Book> books = Arrays.asList(
                new Book("呐喊", "鲁迅", "现代短篇小说集", "1923-08", R.drawable.na_han),
                new Book("平凡的世界", "路遥", "当代长篇小说", "1989", R.drawable.ping_fan_de_shi_jie),
                new Book("哈姆雷特", "威廉·莎士比亚", "戏剧", "1603", R.drawable.ha_mu_lei_te)
        );

        // 设置适配器
        TitleAdapter adapter = new TitleAdapter(getContext(), books, book -> {
            // 点击每本书时，跳转到 BookDetailActivity
            Intent intent = new Intent(getContext(), BookDetailActivity.class);
            intent.putExtra("title", book.getTitle());
            intent.putExtra("author", book.getAuthor());
            intent.putExtra("type", book.getType());
            intent.putExtra("publishDate", book.getPublishDate());
            intent.putExtra("imageResource", book.getImageResource());
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);

        return view;
    }
}