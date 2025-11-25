package com.cdme.blmv;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import android.icu.math.BigDecimal;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;


import com.cdme.blmv.Utils.Constant;
import com.cdme.blmv.Utils.DownLoad;
import com.cdme.blmv.Utils.DownloadListener;
import com.cdme.blmv.Utils.M3u8DownloadFactory;

import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;


public class PlayerActivity extends AppCompatActivity {

    String playerUrl;//
    String name;//
    M3u8DownloadFactory.M3u8Download m3u8Download;
    public TextView tvDownInfo;
    public TextView tvDownInfo2;
    public TextView tvInfo;


    static String path= Environment.getExternalStorageDirectory() + "/.cacheboluo/";

    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        playerUrl =  getIntent().getStringExtra("playerUrl");
        name =  getIntent().getStringExtra("name");
        //System.out.println("#####################################"+playerUrl);
        tvDownInfo = findViewById(R.id.tvDownInfo);
        tvDownInfo2 = findViewById(R.id.tvDownInfo2);
        tvInfo = findViewById(R.id.tvInfo);


        Button btDownload = findViewById(R.id.btDownload);
        Button bthebing = findViewById(R.id.bthebing);

        btDownload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String url = playerUrl;
                DownLoad.filName=name;
                if(url.isEmpty() || url.equals("") || url == null){
                    Toast.makeText(PlayerActivity.this,"请输入链接地址！",Toast.LENGTH_LONG).show();
                }else{

                    new Thread(new Runnable() {
                        @RequiresApi(api = Build.VERSION_CODES.N)
                        @Override
                        public void run() {
                            try {
                                StringBuffer sb = DownLoad.getM3u8TxT(url);
                                runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        //tvInfo.setText("sb.toString()");
                                    }
                                });
                                Message message = new Message();
                                message.what=001;
                                message.obj=sb;
                                handler.sendMessage(message);

                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                    }).start();
                }




            }
        });
        bthebing.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


            }
        });





    }







    Handler handler = new Handler(new Handler.Callback() {
        @RequiresApi(api = Build.VERSION_CODES.N)
        @Override
        public boolean handleMessage(@NonNull Message msg) {

            //当收到更新视图消息时，计算已完成下载百分比，同时更新进度条信息
            //System.out.println("############################");
            if(msg.what == 001){
                //Toast.makeText(MainActivity.this,"11",Toast.LENGTH_LONG).show();
                //tvInfo.setText(msg.obj.toString());
                loadM3u8(msg.obj.toString());
            }



            return false;
        }
    });


    /**
     * 获取解析m3u8
     */
    StringBuffer sb = new StringBuffer();
    String keyUrl;
    @RequiresApi(api = Build.VERSION_CODES.N)
    public void loadM3u8(String str){
        String[] split =str.split("\n");

        for (String s:split) {
            if(s.contains("http")){
                if(s.contains("#EXT-X-KEY")){

                    //截取IV
                    String[] split1 = s.split(",");
                    for (String s1 : split1) {
                        if (s1.contains("URI")) {
                            s = s1.split("=", 2)[1];
                            //DownLoad.tslist.add(s+"\n");
                            keyUrl=s.replaceAll("\"","");
                            sb.append(s).append("\n");
                        }
                        if (s1.contains("IV")){
                            DownLoad.iv = s1.split("=", 2)[1];
                        }
                    }

                }else{
                    DownLoad.tslist.add(s.trim().replaceAll("\"",""));
                    sb.append(s).append("\n");
                }

            }

        }

        tvDownInfo.setText(DownLoad.iv);
//    for (String s:DownLoad.tslist) {
//        tvInfo.setText(tvInfo.getText()+"                         "+s);
//    }

        //tvInfo.setText(keyUrl);
        //DownLoad.startDownload(MainActivity.this);




        new Thread(new Runnable() {
            @Override
            public void run() {
                tvDownInfo2.setText("*******");
                byte[] b= new byte[0];
                try {
                    b = DownLoad.getKeyByte(keyUrl);
                    DownLoad.startDownload(PlayerActivity.this);
                    StringBuilder sbs = new StringBuilder();
                    for (int i = 0; i < b.length; i++) {
                        int v = b[i] & 0xff;
                        String hv = Integer.toHexString(v);
                        if (hv.length() < 2) {
                            sbs.append("0");
                        }
                        sbs.append(hv);
                    }

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            tvDownInfo2.setText(sbs);
                        }
                    });


                } catch (IOException e) {
                    e.printStackTrace();
                }



            }
        }).start();

    }










}