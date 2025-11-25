package com.example.fengli;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;



import java.util.List;

import bin.FilmInfo;

//https://www.jianshu.com/p/b4bb52cdbeb7
public class MoviesAdapter extends RecyclerView.Adapter<MoviesAdapter.ViewHolder>{



    private List<FilmInfo> mList;
    private Context context;

    static class ViewHolder extends RecyclerView.ViewHolder{
        ImageView mImage;
        TextView mName;
        TextView mXiangqing;

        public ViewHolder (View view)
        {
            super(view);
            mImage = (ImageView) view.findViewById(R.id.pic);
            mName = (TextView) view.findViewById(R.id.name);
            mXiangqing = (TextView) view.findViewById(R.id.xiangqing);
        }

    }

    public MoviesAdapter(Context context, List <FilmInfo> fruitList){
        this.mList = fruitList;
        this.context= context;
    }

    @Override

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.movies_recyclerview_item,parent,false);
        ViewHolder holder = new ViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position){

        FilmInfo fruit = mList.get(position);
        //holder.mImage.setImageResource(fruit.getPicUrl());
        //加载网络图片 需要导入Glide依赖库
        //Glide.with(context).load(fruit.getPicUrl()).into(holder.mImage);
        HomeActivity homeActivity= (HomeActivity) this.context;
        homeActivity.loadImage(holder.mImage,fruit.getCover_thumb_url());
        holder.mName.setText(fruit.title);
        holder.mXiangqing.setText(fruit.created_str);

        holder.mImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(context,fruit.play_url,Toast.LENGTH_SHORT).show();
            }
        });

    }

    @Override
    public int getItemCount(){
        return mList.size();
    }




}
