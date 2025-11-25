package com.cdme.boluo.adapter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.app.Person;

import com.bumptech.glide.Glide;
import com.cdme.boluo.R;
import com.cdme.boluo.View.Api;
import com.cdme.boluo.View.HVideoPlayer;
import com.cdme.boluo.View.PlayerActivity;
import com.cdme.boluo.View.SearchActivity;

import com.cdme.boluo.entity.FilmInfo;


import java.util.ArrayList;
import java.util.List;

public class ListViewAdapter extends BaseAdapter {
    private List<FilmInfo> list;
    private Context context;



    //构造函数，给集合赋值
    public ListViewAdapter(Context context,List<FilmInfo> list){
        this.context=context;
        this.list=list;
    }

    private class ViewHolder{
        ImageView imageView;
        ImageView userIcon;
        TextView title;
        TextView content;
    }

    @Override
    public int getCount() {
        //listview中显示的个数
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if(convertView == null){
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item,parent,false);
        }

//        ImageView img_icon = (ImageView) convertView.findViewById(R.id.imageview);
//        ImageView userIcon = (ImageView) convertView.findViewById(R.id.userIcon);
//        TextView txt_aName = (TextView) convertView.findViewById(R.id.title);
//        TextView txt_aSpeak = (TextView) convertView.findViewById(R.id.content);

        ImageView img_cover = (ImageView) convertView.findViewById(R.id.img_cover);
        ImageView img_avatar = (ImageView) convertView.findViewById(R.id.img_avatar);

        TextView tv_video_duration = (TextView) convertView.findViewById(R.id.tv_video_duration);
        TextView tv_title = (TextView) convertView.findViewById(R.id.tv_title);
        TextView tv_name = (TextView) convertView.findViewById(R.id.tv_name);
        TextView tv_play_num = (TextView) convertView.findViewById(R.id.tv_play_num);




//        img_icon.setBackgroundResource(list.get(position).getAvatar_url());
//        DptLoadImage.load(list.get(position).getCover_thumb_url(), img_cover); //显示图片
//        DptLoadImage.load(list.get(position).getAvatar_url(), img_avatar);//用户头像

        Glide.with(context).load(list.get(position).getCover_thumb_url()).into(img_cover);
        Glide.with(context).load(list.get(position).getAvatar_url()).into(img_avatar);


        tv_name.setText(list.get(position).getNickname());
        tv_title.setText(list.get(position).getTitle());
        tv_video_duration.setText(list.get(position).getDuration());
        tv_play_num.setText(list.get(position).getDuration()+"次播放");

        tv_title.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent =new Intent(context, HVideoPlayer.class);//启动播放页面
                intent.putExtra("playerUrl", list.get(position).play_url);//把播放链接传过去
                intent.putExtra("name", list.get(position).title);
                Api.listUrl=list.get(position).getListUrl();
                context.startActivity(intent);
            }
        });
        img_cover.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent =new Intent(context, HVideoPlayer.class);//启动播放页面
                intent.putExtra("playerUrl", list.get(position).play_url);//把播放链接传过去
                intent.putExtra("name", list.get(position).title);
                Api.listUrl=list.get(position).getListUrl();
                context.startActivity(intent);
            }
        });

//        ViewHolder viewHolder;
//        //判断界面是否有缓存
//        if(convertView==null){
//            viewHolder= new ViewHolder();
//            //初始化item的控件
////            convertView= LinearLayout.inflate(parent.getContext(), R.layout.list_item, null);
//            convertView= LayoutInflater.from(context).inflate(R.layout.list_item,parent,false);
//            viewHolder.imageView=convertView.findViewById(R.id.imageview);
//            viewHolder.title=convertView.findViewById(R.id.title);
//            viewHolder.content=convertView.findViewById(R.id.content);
//            convertView.setTag(viewHolder);
//        }else{
//            viewHolder=(ViewHolder)convertView.getTag();
//        }
//        //给item控件赋值
//        FilmInfo filmInfo = list.get(position);
////        viewHolder.imageView.setBackgroundResource(person.mPicture);
//        viewHolder.title.setText("filmInfo.getTitle()");
//        viewHolder.content.setText("filmInfo.getNickname()");
//        Log.e("AAAAAAAAAAAAAAAAAAAAA:",filmInfo.getNickname());
        return convertView;
    }
//————————————————
//    版权声明：本文为CSDN博主「Skyshine951206」的原创文章，遵循CC 4.0 BY-SA版权协议，转载请附上原文出处链接及本声明。
//    原文链接：https://blog.csdn.net/qq_41659081/article/details/88593674












    public void setData(List<FilmInfo> mList) {
        this.list = mList;
        // 刷新数据
        notifyDataSetChanged();
    }

    //为相应逻辑添加数据
    public void addData(List<FilmInfo> mList) {
        if (mList == null) {
            mList = new ArrayList<>();
        }
        this.list.addAll(mList);
//        notifyDataSetChanged();
        notifyDataSetChanged();
//        notifyItemRangeChanged();

    }




}
