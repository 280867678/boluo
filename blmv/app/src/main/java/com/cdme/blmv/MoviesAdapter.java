package com.cdme.blmv;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;


import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.cdme.blmv.Glide.DptLoadImage;
import com.cdme.blmv.Userbin.FilmInfo;
import com.cdme.blmv.Utils.Constant;
import com.cdme.blmv.Utils.M3u8DownloadFactory;

import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.util.List;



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
        BlmvMainActivity blmvMainActivity= (BlmvMainActivity) this.context;

        DptLoadImage.load(fruit.getCover_thumb_url(),holder.mImage);
        holder.mName.setText(fruit.title);
        holder.mXiangqing.setText(fruit.created_str);

        holder.mImage.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onClick(View view) {
                Toast.makeText(blmvMainActivity,fruit.play_url,Toast.LENGTH_SHORT).show();

                Intent intent =new Intent(blmvMainActivity.getApplicationContext(),PlayerActivity.class);//启动播放页面
                intent.putExtra("playerUrl", fruit.play_url);//把播放链接传过去
                intent.putExtra("name", fruit.title);
                blmvMainActivity.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount(){
        return mList.size();
    }




}
