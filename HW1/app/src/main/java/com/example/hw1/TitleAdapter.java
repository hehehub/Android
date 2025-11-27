package com.example.hw1;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TitleAdapter extends RecyclerView.Adapter<TitleAdapter.TitleViewHolder> {
    private List<String> titleList;
    private Context context;

    // 构造函数，传入标题列表数据
    public TitleAdapter(Context context, List<String> titleList) {
        this.context = context;
        this.titleList = titleList;
    }

    // 创建视图项（ViewHolder）
    @Override
    public TitleViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        // 创建一个TextView视图项
        TextView textView = new TextView(parent.getContext());
        textView.setPadding(16, 16, 16, 16);
        textView.setTextSize(18);
        return new TitleViewHolder(textView);
    }

    // 绑定数据到视图项
    @Override
    public void onBindViewHolder(TitleViewHolder holder, int position) {
        // 设置TextView的文本为动态标题
        String title = titleList.get(position);
        holder.textView.setText(title);

        holder.itemView.setOnClickListener(v->{
            Intent intent = new Intent(context, SecondActivity.class);
            intent.putExtra("item_position", position);
            context.startActivity(intent);
        });
    }

    // 获取总项数
    @Override
    public int getItemCount() {
        return titleList.size();
    }

    // ViewHolder类，持有视图组件
    public static class TitleViewHolder extends RecyclerView.ViewHolder {
        TextView textView;

        public TitleViewHolder(View itemView) {
            super(itemView);
            textView = (TextView) itemView;
        }
    }
}
