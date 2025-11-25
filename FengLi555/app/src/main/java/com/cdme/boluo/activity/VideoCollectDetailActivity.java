package com.cdme.boluo.activity;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import com.cdme.boluo.R;
import com.cdme.boluo.Utils.IntentUtil;
import com.cdme.boluo.fragment.VideoCollectDetailFragment;

//合集詳情
public class VideoCollectDetailActivity extends AppCompatActivity {
    String id;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_collect_detail);
         id = getIntent().getStringExtra("id");
        m20750G();
    }

    public static void m20749a(Context context, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("VIDEO_COLLECT_ID", i);
        IntentUtil.m9080a(context, VideoCollectDetailActivity.class, bundle);
    }


    public final void m20750G() {
        try {
//            int i = getIntent().getExtras().getInt("VIDEO_COLLECT_ID", -1);
//            if (i == -1) {
//                finish();
//                return;
//            }

            m21291d(getString(R.string.str_video_collect_detail));
            FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
            beginTransaction.add(R.id.container, VideoCollectDetailFragment.newInstance(id));
            beginTransaction.commitAllowingStateLoss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void m21291d(String str) {
        try {
            TextView textView = (TextView) findViewById(R.id.tv_title);
            if (textView != null) {
                textView.setText(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}