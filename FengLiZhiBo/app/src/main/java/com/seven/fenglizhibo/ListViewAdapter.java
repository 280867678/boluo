package com.seven.fenglizhibo;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;


import com.bumptech.glide.Glide;
import com.seven.fenglizhibo.glide.DptLoadImage;

import java.util.List;

public class ListViewAdapter extends BaseAdapter {
    List<LiveInfo> list;
    private Context context;



    //构造函数，给集合赋值
    public ListViewAdapter(Context context, List<LiveInfo> list){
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

        ImageView img_icon = (ImageView) convertView.findViewById(R.id.imageview);
        ImageView userIcon = (ImageView) convertView.findViewById(R.id.userIcon);
        TextView txt_aName = (TextView) convertView.findViewById(R.id.title);
        TextView txt_aSpeak = (TextView) convertView.findViewById(R.id.content);

//        img_icon.setBackgroundResource(list.get(position).getAvatar_url());
//        DptLoadImage.load(list.get(position).getCover_thumb_url(), img_icon); //显示图片
//        DptLoadImage.load(list.get(position).getAvatar_url(), userIcon);//用户头像
        Glide.with(context).load(list.get(position).getLiveCoverUrl()).into(img_icon);
//        Glide.with(context).load(list.get(position).getCover_thumb_url()).into(img_icon);
        txt_aName.setText(list.get(position).getNickname());
        txt_aSpeak.setText(list.get(position).getNickname()+list.get(position).getTag()+list.get(position).getTopic());

        img_icon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.e("LIVEID数据: ",list.get(position).getLiveId());
                Intent intent =new Intent(context, PlayerMainActivity2.class);//启动播放页面
//                intent.putExtra("liveId", list.get(position).getLiveId());
                intent.putExtra("liveInfo", list.get(position));
//                intent.putExtra("playerUrl", list.get(position).play_url);//把播放链接传过去
//                intent.putExtra("name", list.get(position).title);
//                intent.putExtra("listUrl", list.get(position).getListUrl());
//                Api.listUrl=list.get(position).getListUrl();
//                if(list.get(position).getLiveId().isEmpty() || list.get(position).getLiveId()==null || list.get(position).getLiveId().equals("")){
//                    Toast.makeText(context,"LIVEID没获取到",Toast.LENGTH_LONG).show();
//                }else {
//                    context.startActivity(intent);
//                }
                context.startActivity(intent);
            }
        });
        txt_aSpeak.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.e("LIVEID数据: ",list.get(position).getLiveId());
                Intent intent =new Intent(context, PlayerMainActivity2.class);//启动播放页面
                intent.putExtra("liveInfo", list.get(position));
//                intent.putExtra("playerUrl", list.get(position).play_url);//把播放链接传过去
//                intent.putExtra("name", list.get(position).title);
//                intent.putExtra("liveId", list.get(position).getLiveId());
//                if(list.get(position).getLiveId().isEmpty() || list.get(position).getLiveId()==null || list.get(position).getLiveId().equals("")){
//                    Toast.makeText(context,"LIVEID没获取到",Toast.LENGTH_LONG).show();
//                }else {
//                    context.startActivity(intent);
//                }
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

















}
