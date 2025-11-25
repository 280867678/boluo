package com.example.fengli;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


import bin.FilmInfo;
import jiami.imageJiaJieMi;

public class HomeActivity extends AppCompatActivity {
    List<FilmInfo> list=new ArrayList<>();
    Bitmap bitmap;
    LinearLayout l;
    ImageView imageView;
    String pic;
    public ImageView imageViewsss;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        list = (List<FilmInfo>) getIntent().getSerializableExtra("list");
        Button button = findViewById(R.id.button3);
        imageView = findViewById(R.id.imageView);
        l= findViewById(R.id.HomeLinearLayout);



        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rv);
        //LayoutManager用于指定RecyclerView的布局方式。LinearLayoutManager指的是线性布局。
        //LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        GridLayoutManager layoutManager = new GridLayoutManager(this,1);
        recyclerView.setLayoutManager(layoutManager);
        MoviesAdapter adapter = new MoviesAdapter(this,list);
        recyclerView.setAdapter(adapter);



        //上滑加载更多
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {


                //#####################################################################################
                //方法1
//                GridLayoutManager lm = (GridLayoutManager) recyclerView.getLayoutManager();
//                int totalItemCount = recyclerView.getAdapter().getItemCount();
//                int lastVisibleItemPosition = lm.findLastVisibleItemPosition();
//                int visibleItemCount = recyclerView.getChildCount();
//                if (newState == RecyclerView.SCROLL_STATE_IDLE
//                        && lastVisibleItemPosition == totalItemCount - 1
//                        && visibleItemCount > 0) {
//                    //加载更多
//                    initFruits();
//                    //adapter.notifyDataSetChanged();
//                    adapter.notifyItemInserted(adapter.getItemCount());
//                }

                //#####################################################################################

                //方法2
                GridLayoutManager gm = (GridLayoutManager) recyclerView.getLayoutManager();
                int lastItem = gm.findLastVisibleItemPosition();
                if (newState == RecyclerView.SCROLL_STATE_IDLE && adapter.getItemCount() > lastItem){
                    //initFruits();
                    adapter.notifyItemInserted(adapter.getItemCount());
                }
                //#####################################################################################
            }
        });


//        /**
//         * 线程池加载图片
//         */
//        final ExecutorService threadPoolExecutorPic = Executors.newCachedThreadPool();
//        for (FilmInfo filmInfo:list) {
//            threadPoolExecutorPic.execute(loadPic(filmInfo.getCover_thumb_url()));
//        }
//
//        threadPoolExecutorPic.shutdown();












        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                for (int i=0;i<list.size();i++){
                    Log.e("播放链接：",list.get(i).getPlay_url());

                    pic=list.get(i).getCover_thumb_url();
                    new MyThread().start();
                    Log.e("pppppppppp",pic);
                }
            }
        });


    }

    public void loadImage(View view,String pic){

//        final ExecutorService threadPoolExecutorPic = Executors.newCachedThreadPool();
//        threadPoolExecutorPic.execute();
//        threadPoolExecutorPic.shutdown();
        new Thread(new Runnable() {
            @Override
            public void run() {

                try {

                    byte []   bytes = imageJiaJieMi.GetData.getImage(pic);
                    bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);;
                } catch (Exception e) {
                    e.printStackTrace();
                }

//                                imageView.setImageBitmap(bitmap);
                //handler.sendEmptyMessage(0x002);
            }
        });
    }

//    /**
//     * 加载图片线程
//     * @param picUrl 图片链接地址
//     * @return 加载图片线程
//     */
//    public Thread loadPic(String picUrl){
//        return new Thread(new Runnable() {
//            @Override
//            public void run() {
//                try {
//                    byte [] bytes = imageJiaJieMi.GetData.getImage(picUrl);
//                    bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
//                    runOnUiThread(new Runnable() {
//                        @Override
//                        public void run() {
//                            imageView.setImageBitmap(bitmap);
//                        }
//                    });
//                } catch (Exception e) {
//                    e.printStackTrace();
//                }
//            }
//        });
//    }

    public class MyThread extends Thread{
        @Override
        public void run() {
            super.run();
            byte [] bytes = new byte[1024*4];
            try {

                bytes = imageJiaJieMi.GetData.getImage(pic);
            } catch (Exception e) {
                e.printStackTrace();
            }
            bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);;
//                                imageView.setImageBitmap(bitmap);
            handler.sendEmptyMessage(0x001);
        }
    }


    // 用于刷新界面
    private Handler handler = new Handler() {
        public void handleMessage(android.os.Message msg) {
            switch (msg.what) {
                case 0x001:
                    //hideAllWidget();
                    ImageView imageViews = new ImageView(HomeActivity.this);
                    //imageView.setLayoutParams(new LayoutParams(LayoutParams.WRAP_CONTENT,LayoutParams.WRAP_CONTENT));
                    imageViews.setVisibility(View.VISIBLE);
                    imageViews.setImageBitmap(bitmap);
                    //Toast.makeText(HomeActivity.this, "图片加载完毕", Toast.LENGTH_SHORT).show();
                    l.addView(imageViews);

                    break;
                case 0x002:

                    imageViewsss.setImageBitmap(bitmap);
                    //Toast.makeText(HomeActivity.this, "图片加载完毕", Toast.LENGTH_SHORT).show();


                    //hideAllWidget();
//                    ImageView imageViews = new ImageView(HomeActivity.this);
//                    //imageView.setLayoutParams(new LayoutParams(LayoutParams.WRAP_CONTENT,LayoutParams.WRAP_CONTENT));
//                    imageViews.setVisibility(View.VISIBLE);
//                    imageViews.setImageBitmap(bitmap);
//                    Toast.makeText(HomeActivity.this, "图片加载完毕", Toast.LENGTH_SHORT).show();
//                    l.addView(imageViews);

                    break;

                default:
                    break;
            }
        }

        ;
    };



}