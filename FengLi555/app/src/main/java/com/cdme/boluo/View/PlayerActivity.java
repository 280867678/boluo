package com.cdme.boluo.View;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.cdme.boluo.R;
import com.cdme.boluo.Utils.DownLoad;
import com.cdme.boluo.Utils.MyDefaultHttpDataSource;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.ui.AspectRatioFrameLayout;
import com.google.android.exoplayer2.ui.PlayerControlView;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.util.EventLogger;

import java.io.IOException;
import java.util.List;

public class PlayerActivity extends AppCompatActivity  implements View.OnClickListener, AnalyticsListener, PlayerControlView.VisibilityListener{
    ExoPlayer exoPlayer;
    PlayerView playerView;
    private boolean playWhenReady;
    private int currentWindow;
    private long playbackPosition;
    private Boolean isFullScreen = false;

    String playerUrl;//
    String name;//

    public TextView tvDownInfo;
    public TextView tvDownInfo2;
    public TextView tvInfo;
    public TextView names;
    public EditText url;
    Button btDownload;
    Button bthebing;
    List<String> listUrl;
    int i=0;
    static String path= Environment.getExternalStorageDirectory() + "/.cacheboluo/";

    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        playerUrl =  getIntent().getStringExtra("playerUrl");
        name =  getIntent().getStringExtra("name");
        listUrl = Api.listUrl;
        Button button = findViewById(R.id.button2);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(i<=listUrl.size()){
                    i++;
                }else {i=0;}
//                init(listUrl.get(i));
                Toast.makeText(getApplicationContext(),listUrl.get(i),Toast.LENGTH_LONG).show();
                DataSource.Factory m=new MyDefaultHttpDataSource.Factory();
                HlsMediaSource hlsMediaSource =
                        new HlsMediaSource.Factory(m)
                                .createMediaSource(MediaItem.fromUri(listUrl.get(i)));
                exoPlayer.setMediaSource(hlsMediaSource);
                exoPlayer.addAnalyticsListener(new EventLogger(/* trackSelector= */ null));
                exoPlayer.prepare();
                exoPlayer.play();


            }

        });
        init(playerUrl);

        System.out.println("#####################################"+playerUrl);
        Log.e("playerUrl:",playerUrl);
        tvDownInfo = findViewById(R.id.tvDownInfo);
        tvDownInfo2 = findViewById(R.id.tvDownInfo2);
        tvInfo = findViewById(R.id.tvInfo);
        names = findViewById(R.id.name);
        names.setText(name);
        url = findViewById(R.id.url);
        url.setText(playerUrl);


        btDownload = findViewById(R.id.btDownload);
        bthebing = findViewById(R.id.bthebing);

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

        ImageButton igFullScreen = playerView.findViewById(R.id.exo_fullscreen);
        igFullScreen.setOnClickListener(this);
        ImageButton bili = playerView.findViewById(R.id.bili);
        bili.setOnClickListener(this);
    }



    @Override
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.exo_fullscreen:

                setFullScreen();
                break;
            case R.id.bili:
//                qieHuan();
                qie();
                break;

//            case R.id.button:
//                qie();
//                break;
            default:
                break;

        }
    }



    private void qie() {
//        simpleExoPlayer.setVideoScalingMode(C.VIDEO_SCALING_MODE_SCALE_TO_FIT_WITH_CROPPING);
//        Bellow line will ensure that aspect ratio is correctly maintained even for 4:3 videos.
        playerView.setResizeMode(i);
        i++;
        if(i == 10){
            i=-1;
        }
    }

    /***
     *
     * 切换比例
     */
    int size= AspectRatioFrameLayout.RESIZE_MODE_FILL;
    private void qieHuan() {

        if(size==AspectRatioFrameLayout.RESIZE_MODE_FILL){
            playerView.setResizeMode(AspectRatioFrameLayout.RESIZE_MODE_FIT);
            size = AspectRatioFrameLayout.RESIZE_MODE_FIT;
        }else {
            playerView.setResizeMode(AspectRatioFrameLayout.RESIZE_MODE_FILL);
            size = AspectRatioFrameLayout.RESIZE_MODE_FILL;
        }

        //        AspectRatioFrameLayout.RESIZE_MODE_FIT



    }


    /***
     *
     * 全屏 功能
     */
    private void setFullScreen() {
        if (isFullScreen) {
            // 取消全屏
            getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_VISIBLE);
            if (getSupportActionBar() != null) {
                getSupportActionBar().show();
            }
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) playerView.getLayoutParams();
            params.width = params.MATCH_PARENT;
            params.height = (int) (200 * getApplicationContext().getResources().getDisplayMetrics().density);
            playerView.setLayoutParams(params);
            isFullScreen = false;
            tvDownInfo.setVisibility(View.VISIBLE);
            tvDownInfo2.setVisibility(View.VISIBLE);
            tvInfo.setVisibility(View.VISIBLE);
            names.setVisibility(View.VISIBLE);
            url.setVisibility(View.VISIBLE);
            btDownload.setVisibility(View.VISIBLE);
            bthebing.setVisibility(View.VISIBLE);
        } else {
            tvDownInfo.setVisibility(View.INVISIBLE);
            tvDownInfo2.setVisibility(View.INVISIBLE);
            tvInfo.setVisibility(View.INVISIBLE);
            names.setVisibility(View.INVISIBLE);
            url.setVisibility(View.INVISIBLE);
            btDownload.setVisibility(View.INVISIBLE);
            bthebing.setVisibility(View.INVISIBLE);

            //设置全屏
            getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN
                    | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                    | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION);
            if (getSupportActionBar() != null) {
                getSupportActionBar().hide();
            }
            setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) playerView.getLayoutParams();
            params.width = params.MATCH_PARENT;
            params.height = params.MATCH_PARENT;
            playerView.setLayoutParams(params);
            isFullScreen = true;
        }


    }


    @Override
    public void onPlaybackStateChanged(EventTime eventTime, int state) {

        switch (state) {
            case Player.STATE_IDLE:
                //播放器没有可播放的媒体。
                Toast.makeText(getApplicationContext(),"播放器没有可播放的媒体",Toast.LENGTH_LONG).show();
                break;
            case Player.STATE_BUFFERING:
                //播放器无法立即从当前位置开始播放。这种状态通常需要加载更多数据时发生。
                Toast.makeText(getApplicationContext(),"播放器无法立即从当前位置开始播放。这种状态通常需要加载更多数据时发生",Toast.LENGTH_LONG).show();
                break;
            case Player.STATE_READY:
                //播放器可以立即从当前位置开始播放。如果{@link#getPlayWhenReady（）}为true，否则暂停。
                //当点击暂停或者播放时都会调用此方法
                //当跳转进度时，进度加载完成后调用此方法
                Toast.makeText(getApplicationContext(),"当点击暂停或者播放时都会调用此方法 当跳转进度时，进度加载完成后调用此方法 播放器可以立即从当前位置开始播放。如果{@link#getPlayWhenReady（）}为true，否则暂停。",Toast.LENGTH_LONG).show();
                break;
            case Player.STATE_ENDED:
                //播放器完成了播放
                Toast.makeText(this, "播放器完成了播放", Toast.LENGTH_SHORT).show();
                break;
            default:
                break;
        }
    }

    //    @Override
    public void onPlayerError(EventTime eventTime, ExoPlaybackException error) {
        switch (error.type) {

            case ExoPlaybackException.TYPE_SOURCE:
                // 播放器加载数据源异常
                Toast.makeText(getApplicationContext(),"播放器加载数据源异常",Toast.LENGTH_LONG).show();
                break;
            case ExoPlaybackException.TYPE_RENDERER:
                // 渲染器异常
                Toast.makeText(getApplicationContext(),"渲染器异常",Toast.LENGTH_LONG).show();
                break;
            case ExoPlaybackException.TYPE_UNEXPECTED:
                // 不被期望的异常
                Toast.makeText(getApplicationContext(),"不被期望的异常",Toast.LENGTH_LONG).show();
                break;
            case ExoPlaybackException.TYPE_REMOTE:
                // 远程组件异常
                Toast.makeText(getApplicationContext(),"远程组件异常",Toast.LENGTH_LONG).show();
                break;
            default:
                break;

        }
    }



    @Override
    public void onVisibilityChange(int visibility) {
        //当你点击视频时，视频的控制器(即播放按钮，快进按钮等)被显示/隐藏时，调用此方法
//        Toast.makeText(getApplicationContext(),"当你点击视频时，视频的控制器(即播放按钮，快进按钮等)被显示/隐藏时，调用此方法",Toast.LENGTH_LONG).show();
//        if(visibility != 0){
//            Toast.makeText(getApplicationContext(),visibility,Toast.LENGTH_LONG).show();
//        }
        System.out.println("FFFFFFFFFFFFFFFFFFFFFFFFFF:"+visibility);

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




























    private void init(String uri) {
        playerView = findViewById(R.id.video_view);
        exoPlayer = new ExoPlayer.Builder(getApplication()).build();
        playerView.setPlayer(exoPlayer);

//        mPlayerView = findViewById(R.id.video_view);
//        exoPlayer = new SimpleExoPlayer.Builder(this).build();

        exoPlayer.setPlayWhenReady(playWhenReady);
        exoPlayer.seekTo(currentWindow, playbackPosition);
        Uri playUri = Uri.parse("https://stream7.iqilu.com/10339/upload_transcode/202002/18/20200218114723HDu3hhxqIT.mp4");


        DataSource.Factory m=new MyDefaultHttpDataSource.Factory();

        HlsMediaSource hlsMediaSource =
                new HlsMediaSource.Factory(m)
                        .createMediaSource(MediaItem.fromUri(uri));




        exoPlayer.setMediaSource(hlsMediaSource);
//        player.addAnalyticsListener(new EventLogger());
        exoPlayer.addAnalyticsListener(new EventLogger(/* trackSelector= */ null));

        //MediaItem y=MediaItem.fromUri(AES128);
        // player.setMediaItem(y);
// Prepare the player.
        exoPlayer.prepare();
// Start the playback.
        exoPlayer.play();




//        MediaSource mediaSource = buildMediaSource(playUri);
//        exoPlayer.prepare(mediaSource, true, false);

//        mPlayerView.setPlayer(exoPlayer);
    }

//    private MediaSource buildMediaSource(Uri uri) {
//
//        DataSource.Factory m=new MyDefaultHttpDataSource.Factory();
//
//        HlsMediaSource hlsMediaSource =
//                new HlsMediaSource.Factory(m)
//                        .createMediaSource(MediaItem.fromUri(uri));
//
//
//
//
//        player.setMediaSource(hlsMediaSource);
////        player.addAnalyticsListener(new EventLogger());
//        player.addAnalyticsListener(new EventLogger(/* trackSelector= */ null));
//
//        //MediaItem y=MediaItem.fromUri(AES128);
//        // player.setMediaItem(y);
//// Prepare the player.
//        player.prepare();
//// Start the playback.
//        player.play();
//
//
////        DefaultDataSourceFactory dataSourceFactory = new DefaultDataSourceFactory(this, "com.example.exoplayerdemo");
////        MediaSource videoSource = new ExtractorMediaSource.Factory(dataSourceFactory).createMediaSource(uri);
//        return hlsMediaSource;
//    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        exoPlayer.release();
    }



}