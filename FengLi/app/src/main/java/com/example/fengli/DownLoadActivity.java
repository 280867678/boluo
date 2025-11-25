package com.example.fengli;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import net.m3u8.Constant;
import net.m3u8.DownloadListener;
import net.m3u8.M3u8DownloadFactory;

public class DownLoadActivity extends AppCompatActivity {
    private static final String M3U8URL = "https://m3u8.ihunl.com/watch4/7190db6277f98c874d25cdac3f554eef/7190db6277f98c874d25cdac3f554eef.m3u8?auth_key=1643185905-0-0-63bcfe96e4e0e0ff8648a6b58cbacce4";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_down_load);

        Button button = findViewById(R.id.down);
        TextView tv = findViewById(R.id.textView);
        TextView tv2 = findViewById(R.id.textView2);
        TextView tv3 = findViewById(R.id.textView3);

        button.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onClick(View view) {
                M3u8DownloadFactory.M3u8Download m3u8Download = M3u8DownloadFactory.getInstance(M3U8URL);
                //设置生成目录
                m3u8Download.setDir("/sdcard/.boluocache");
                //设置视频名称
                m3u8Download.setFileName("test1");
                //设置线程数
                m3u8Download.setThreadCount(100);
                //设置重试次数
                m3u8Download.setRetryCount(100);
                //设置连接超时时间（单位：毫秒）
                m3u8Download.setTimeoutMillisecond(10000L);
        /*
        设置日志级别
        可选值：NONE INFO DEBUG ERROR
        */
                m3u8Download.setLogLevel(Constant.INFO);
                //设置监听器间隔（单位：毫秒）
                m3u8Download.setInterval(500L);
                //添加额外请求头
      /*  Map<String, Object> headersMap = new HashMap<>();
        headersMap.put("Content-Type", "text/html;charset=utf-8");
        m3u8Download.addRequestHeaderMap(headersMap);*/
                //如果需要的话设置http代理
                //m3u8Download.setProxy("172.50.60.3",8090);
                //添加监听器
                m3u8Download.addListener(new DownloadListener() {
                    @Override
                    public void start() {
                        System.out.println("开始下载！");
                    }

                    @Override
                    public void process(String downloadUrl, int finished, int sum, float percent) {
                        //System.out.println("下载网址：" + downloadUrl + "\t已下载" + finished + "个\t一共" + sum + "个\t已完成" + percent + "%");
                        tv.setText(downloadUrl + "\t已下载" + finished + "个\t一共" + sum + "个\t已完成" + percent + "%");
                    }

                    @Override
                    public void speed(String speedPerSecond) {
                        //System.out.println("下载速度：" + speedPerSecond);
                        tv2.setText("下载速度：" + speedPerSecond);
                    }

                    @Override
                    public void end() {
                        //System.out.println("下载完毕");
                        tv3.setText("下载完毕");
                    }
                });
                //开始下载
                m3u8Download.start();



            }
        });




    }
}