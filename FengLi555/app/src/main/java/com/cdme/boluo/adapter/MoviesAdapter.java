package com.cdme.boluo.adapter;


import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;


import com.cdme.boluo.GlideApp.ImgLoader;
import com.cdme.boluo.R;
import com.cdme.boluo.View.HVideoPlayer;
import com.cdme.boluo.View.MainActivity;
import com.cdme.boluo.entity.FilmInfo;


import java.util.ArrayList;
import java.util.List;


//https://www.jianshu.com/p/b4bb52cdbeb7
public class MoviesAdapter extends RecyclerView.Adapter<MoviesAdapter.NormalHolder> {


    private List<FilmInfo> mList;
    private Context context;

    class NormalHolder extends RecyclerView.ViewHolder {
        ImageView img_avatar;
        ImageView image_vip;
        ImageView img_cover;
        TextView tv_name;
        TextView tv_play_num;
        TextView tv_comment_num;
        TextView tv_like_num;
        TextView tv_duration;
        TextView tv_title;

        public NormalHolder(View view) {
            super(view);
            img_avatar = (ImageView) view.findViewById(R.id.img_avatar);
            image_vip = (ImageView) view.findViewById(R.id.image_vip);
            img_cover = (ImageView) view.findViewById(R.id.img_cover);

            tv_name = (TextView) view.findViewById(R.id.tv_name);
            tv_play_num = (TextView) view.findViewById(R.id.tv_play_num);
            tv_comment_num = (TextView) view.findViewById(R.id.tv_comment_num);
            tv_like_num = (TextView) view.findViewById(R.id.tv_like_num);
            tv_duration = (TextView) view.findViewById(R.id.tv_duration);
            tv_title = (TextView) view.findViewById(R.id.tv_title);
        }

    }

    public MoviesAdapter(Context context, List<FilmInfo> fruitList) {
        this.mList = fruitList;
        this.context = context;

    }

    @Override

    public NormalHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_video_big_cover, parent, false);
        NormalHolder holder = new NormalHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(NormalHolder holder, int position) {
//        ImageView img_avatar;
//        ImageView image_vip;
//        ImageView img_cover;
//        TextView tv_name;
//        TextView tv_play_num;
//        TextView tv_comment_num;
//        TextView tv_like_num;
//        TextView tv_duration;
//        TextView tv_title;

        FilmInfo fruit = mList.get(position);
        //holder.mImage.setImageResource(fruit.getPicUrl());
        //加载网络图片 需要导入Glide依赖库
        MainActivity blmvMainActivity = (MainActivity) this.context;


        //
        ImgLoader.m15403b(fruit.getCover_thumb_url(), holder.img_cover, R.drawable.bg_cover_default_horizontal);
        ImgLoader.m15399a(fruit.getAvatar_url(), holder.img_avatar);

//        Glide.with(context).load( fruit.getCover_thumb_url()).into(holder.img_cover);
//        Glide.with(context).load( fruit.getAvatar_url()).into(holder.img_avatar);


        holder.tv_name.setText(fruit.getNickname());
        holder.tv_title.setText(fruit.getTitle());
        holder.tv_duration.setText(fruit.getDuration_str());
        holder.tv_play_num.setText(fruit.getDuration()+"次播放");
        holder.tv_like_num.setText(fruit.getLike());
        holder.img_cover.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onClick(View view) {
                //Toast.makeText(blmvMainActivity,fruit.play_url,Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(blmvMainActivity.getApplicationContext(), HVideoPlayer.class);//启动播放页面
                intent.putExtra("playerUrl", fruit.play_url);//把播放链接传过去
                intent.putExtra("name", fruit.title);
                intent.putExtra("isLong", fruit.getHasLongVideo());

                blmvMainActivity.startActivity(intent);
            }
        });

    }

    @Override
    public int getItemCount() {
        return mList.size();
    }

    @Override
    public long getItemId(int position) {
        return position;
    }


    public void setData(List<FilmInfo> mList) {
        this.mList = mList;
        // 刷新数据
        notifyDataSetChanged();
    }

    //为相应逻辑添加数据
    public void addData(List<FilmInfo> mList) {
        if (mList == null) {
            mList = new ArrayList<>();
        }
        this.mList.addAll(mList);
//        notifyDataSetChanged();
        notifyItemRangeChanged(0, this.mList.size());
//        notifyItemRangeChanged();

    }
//————————————————
//    版权声明：本文为CSDN博主「奔跑中的小猿」的原创文章，遵循CC 4.0 BY-SA版权协议，转载请附上原文出处链接及本声明。
//    原文链接：https://blog.csdn.net/weixin_42230348/article/details/103069707
//
//
}

