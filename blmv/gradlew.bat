package com.example.downloadtest;


import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;

import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.Executors;

import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class ConActivity extends AppCompatActivity {

    String url="https://m3u8.ihunl.com/watch4/7190db6277f98c874d25cdac3f554eef/7190db6277f98c874d25cdac3f554eef.m3u8?auth_key=1643185905-0-0-63bcfe96e4e0e0ff8648a6b58cbacce4";
    TextView tv;
    String tsList;
    String path= Environment.getExternalStorageDirectory() + "/.cacheboluo/";
    private ProgressBar mProgDownload;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_con);
        Button bt = findViewById(R.id.button2);
        Button bt3 = findViewById(R.id.button3);
        Button bt4 = findViewById(R.id.button4);
        Button bt5 = findViewById(R.id.button5);
        Button bt6 = findViewById(R.id.button6);
        mProgDownload = findViewById(R.id.prog_download);


         tv=findViewById(R.id.textView);
         String b=Utils.m15313b(url);
        Log.e("MMMMMMMMMMMMMMMMMMMMD5",CustomWordUtil.m15358a(b));

        bt3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String[] split = tsList.split("\\n");
                int i=0;
                String fileName;
                for (String s : split) {
                    //如果含有此字段，则获取加密算法以及获取密钥的链接
//                    System.out.println(s+" !!!!!!!!!!!!!!!!!! "+i);
//                    i++;
                    fileName=s.substring(s.indexOf("watch4/")+7,s.indexOf("watch4/")+39)+"_"+i+".ts";
                    try {
                        HttpConStr.down(ConActivity.this,s,path+fileName);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

            }
        });


        bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {



                    new Thread(new Runnable() {
                        @Override
        