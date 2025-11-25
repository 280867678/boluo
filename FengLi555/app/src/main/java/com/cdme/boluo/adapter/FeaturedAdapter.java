package com.cdme.boluo.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.cdme.boluo.GlideApp.ImgLoader;
import com.cdme.boluo.R;
import com.cdme.boluo.View.HVideoPlayer;
import com.cdme.boluo.View.MainActivity;
import com.cdme.boluo.activity.VideoHotRankActivity;
import com.cdme.boluo.entity.FeaturedBin;

import java.util.ArrayList;
import java.util.List;

public class FeaturedAdapter  extends RecyclerView.Adapter<FeaturedAdapter.NormalHolder> {


    private List<FeaturedBin> mList;
    private Context context;
    RecyclerView recyclerView;
    GridLayoutManager layoutManager;
    class NormalHolder extends RecyclerView.ViewHolder {
//        ImageView img_avatar;
//        ImageView image_vip;
//        ImageView img_cover;
//        TextView tv_name;
//        TextView tv_play_num;
//        TextView tv_comment_num;
//        TextView tv_like_num;
//        TextView tv_duration;
//        TextView tv_title;



        ImageView img_type;
        TextView tv_titles;
        TextView tv_sub_title;
        TextView tv_more;
        ImageView img_more;

        public NormalHolder(View view) {
            super(view);
//            img_avatar = (ImageView) view.findViewById(R.id.img_avatar);
//            image_vip = (ImageView) view.findViewById(R.id.image_vip);
//            img_cover = (ImageView) view.findViewById(R.id.img_cover);
//
//            tv_name = (TextView) view.findViewById(R.id.tv_name);
//            tv_play_num = (TextView) view.findViewById(R.id.tv_play_num);
//            tv_comment_num = (TextView) view.findViewById(R.id.tv_comment_num);
//            tv_like_num = (TextView) view.findViewById(R.id.tv_like_num);
//            tv_duration = (TextView) view.findViewById(R.id.tv_duration);
//            tv_title = (TextView) view.findViewById(R.id.tv_title);





            img_type = (ImageView) view.findViewById(R.id.img_type);
            img_more = (ImageView) view.findViewById(R.id.img_more);
            tv_titles = (TextView) view.findViewById(R.id.tv_titles);
            tv_sub_title = (TextView) view.findViewById(R.id.tv_sub_title);
            tv_more = (TextView) view.findViewById(R.id.tv_more);
            recyclerView = view.findViewById(R.id.rv);

        }

    }

    public FeaturedAdapter(Context context, List<FeaturedBin> fruitList) {
        this.mList = fruitList;
        this.context = context;

    }

    @Override

    public FeaturedAdapter.NormalHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_main_video_feature, parent, false);
        FeaturedAdapter.NormalHolder holder = new FeaturedAdapter.NormalHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(FeaturedAdapter.NormalHolder holder, @SuppressLint("RecyclerView") int position) {
//        ImageView img_avatar;
//        ImageView image_vip;
//        ImageView img_cover;
//        TextView tv_name;
//        TextView tv_play_num;
//        TextView tv_comment_num;
//        TextView tv_like_num;
//        TextView tv_duration;
//        TextView tv_title;

        FeaturedBin fruit = mList.get(position);
        //holder.mImage.setImageResource(fruit.getPicUrl());
        //加载网络图片 需要导入Glide依赖库
        MainActivity blmvMainActivity = (MainActivity) this.context;

//        img_type = (ImageView) view.findViewById(R.id.img_type);
//        img_more = (ImageView) view.findViewById(R.id.img_more);
//        tv_titles = (TextView) view.findViewById(R.id.tv_titles);
//        tv_sub_title = (TextView) view.findViewById(R.id.tv_sub_title);
//        tv_more = (TextView) view.findViewById(R.id.tv_more);

        ImgLoader.m15399a(fruit.getIcon(), holder.img_type);
//        ImgLoader.m15399a(fruit.getIcon(), holder.img_more);

        holder.tv_titles.setText(fruit.getName());
        holder.tv_sub_title.setText(fruit.getSubName());
//        holder.tv_more.setText(fruit.get);

        FeaturedItemAdapter adapter;
        layoutManager = new GridLayoutManager(context, 2);
        recyclerView.setLayoutManager(layoutManager);
        adapter = new FeaturedItemAdapter(context, fruit.getListFilm(),fruit.getName());
        recyclerView.setAdapter(adapter);

        //
//        ImgLoader.m15403b(fruit.getListFilm().get(position).getCover_thumb_url(), holder.img_cover, R.drawable.bg_cover_default_horizontal);
//        ImgLoader.m15399a(fruit.getListFilm().get(position).getAvatar_url(), holder.img_avatar);

//        Glide.with(context).load( fruit.getCover_thumb_url()).into(holder.img_cover);
//        Glide.with(context).load( fruit.getAvatar_url()).into(holder.img_avatar);


//        holder.tv_name.setText(fruit.getListFilm().get(position).getNickname());
//        holder.tv_title.setText(fruit.getListFilm().get(position).getTitle());
//        holder.tv_duration.setText(fruit.getListFilm().get(position).getDuration_str());
//        holder.tv_play_num.setText(fruit.getListFilm().get(position).getDuration()+"次播放");
//        holder.tv_like_num.setText(fruit.getListFilm().get(position).getLike());
        holder.tv_more.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                if(fruit.getName().equals("每日推荐")){

                }else {
                    Toast.makeText(context,fruit.getName(),Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(context, VideoHotRankActivity.class);//启动播放页面
//                intent.putExtra("playerUrl", fruit.getListFilm().get(position).play_url);//把播放链接传过去
                    intent.putExtra("name", fruit.getName());
                    context.startActivity(intent);
                }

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


    public void setData(List<FeaturedBin> mList) {
        this.mList = mList;
        // 刷新数据
        notifyDataSetChanged();
    }

    //为相应逻辑添加数据
    public void addData(List<FeaturedBin> mList) {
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
