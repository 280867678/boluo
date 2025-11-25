package com.seven.fenglizhibo;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.shuyu.gsyvideoplayer.GSYBaseActivityDetail;
import com.shuyu.gsyvideoplayer.builder.GSYVideoOptionBuilder;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;

/**
 * 简单详情实现模式1
 */
public class PlayerMainActivity2 extends GSYBaseActivityDetail<StandardGSYVideoPlayer> {
    LiveInfo liveInfo;
    StandardGSYVideoPlayer detailPlayer;
    private String url = "http://alvideo.ippzone.com/zyvd/98/90/b753-55fe-11e9-b0d8-00163e0c0248";
    int i = 0;
    int j = 0;
    int k = 0;
    int m = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player_main2);

        liveInfo = (LiveInfo) getIntent().getSerializableExtra("liveInfo");
        url = liveInfo.getPullStreamUrlList().get(0);
        detailPlayer = (StandardGSYVideoPlayer) findViewById(R.id.detail_player);
        //增加title
        detailPlayer.getTitleTextView().setVisibility(View.GONE);
        detailPlayer.getBackButton().setVisibility(View.GONE);

        initVideoBuilderMode();
        detailPlayer.startPlayLogic();
        findViewById(R.id.button2).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                if (i > liveInfo.getPullStreamUrlList().size()) {
                    if (j > liveInfo.getPullStreamUrlH265List().size()) {
                        if (k > liveInfo.getLowDefinitionPullStreamUrlList().size()) {
                            if (m > liveInfo.getLowDefinitionPullStreamUrlH265lList().size()) {
                                i = 0;
                                j = 0;
                                k = 0;
                                m = 0;
                                url = liveInfo.getPullStreamUrlList().get(i);
                                initVideoBuilderMode();
                                Toast.makeText(getApplicationContext(), url, Toast.LENGTH_SHORT).show();
                            } else {
                                url = liveInfo.getLowDefinitionPullStreamUrlH265lList().get(m);
                                initVideoBuilderMode();
                                Toast.makeText(getApplicationContext(), url, Toast.LENGTH_SHORT).show();
                            }
                            m++;
                        } else {
                            url = liveInfo.getLowDefinitionPullStreamUrlList().get(k);
                            initVideoBuilderMode();
                            Toast.makeText(getApplicationContext(), url, Toast.LENGTH_SHORT).show();
                        }
                        k++;
                    } else {
                        url = liveInfo.getPullStreamUrlH265List().get(j);
                        initVideoBuilderMode();
                        Toast.makeText(getApplicationContext(), url, Toast.LENGTH_SHORT).show();
                    }
                    j++;
                } else {
                    url = liveInfo.getPullStreamUrlList().get(i);
                    initVideoBuilderMode();
                    Toast.makeText(getApplicationContext(), url, Toast.LENGTH_SHORT).show();

                }
                i++;
                detailPlayer.startPlayLogic();
            }
        });
    }


    @Override
    public StandardGSYVideoPlayer getGSYVideoPlayer() {
        return detailPlayer;
    }

    @Override
    public GSYVideoOptionBuilder getGSYVideoOptionBuilder() {
        //内置封面可参考SampleCoverVideo
        ImageView imageView = new ImageView(this);
        //loadCover(imageView, url);
        return new GSYVideoOptionBuilder()
                .setThumbImageView(imageView)
                .setUrl(url.replaceAll("\\\\", ""))
                .setCacheWithPlay(true)
                .setVideoTitle("这里是一个竖直方向的视频")
                .setIsTouchWiget(true)
                //.setAutoFullWithSize(true)
                .setRotateViewAuto(false)
                .setLockLand(false)
                .setShowFullAnimation(false)//打开动画
                .setNeedLockFull(true)
                .setSeekRatio(1);
    }

    @Override
    public void clickForFullScreen() {

    }


    /**
     * 是否启动旋转横屏，true表示启动
     */
    @Override
    public boolean getDetailOrientationRotateAuto() {
        return true;
    }

    private void loadCover(ImageView imageView, String url) {
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setImageResource(R.mipmap.ic_launcher);
        Glide.with(this.getApplicationContext())
                .setDefaultRequestOptions(
                        new RequestOptions()
                                .frame(3000000)
                                .centerCrop()
                                .error(R.mipmap.ic_launcher)
                                .placeholder(R.mipmap.ic_launcher))
                .load(url)
                .into(imageView);
    }
}