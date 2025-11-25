package com.slzhibo.library.ui.activity.home;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductDetailEntity;
import com.slzhibo.library.model.HJProductUrlEntity;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener;
import com.slzhibo.library.utils.live.vod.widget.PlayerView;
import e.t.a.h.e.j1;
import e.t.a.h.f.g.b1;
import e.t.a.i.i;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class VodPlayerActivity extends BaseActivity<j1> implements b1 {
    public PlayerView n;
    public String o;
    public String p;
    public boolean q;
    public String r;

    /* loaded from: classes2.dex */
    public class a implements OnPlayVodListener {
        public a() {
        }

        @Override // com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener
        public void onLineUrlError() {
            VodPlayerActivity.this.j(R$string.fq_hj_can_not_play);
            ((j1) VodPlayerActivity.this.f3101d).a(VodPlayerActivity.this.o, true);
        }

        @Override // com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener
        public void onProgressChange(int i2) {
            if (i2 >= 500 && !VodPlayerActivity.this.q) {
                VodPlayerActivity.this.q = true;
                ((j1) VodPlayerActivity.this.f3101d).a(VodPlayerActivity.this.o);
            }
        }

        @Override // com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener
        public void onShowThumbnail(ImageView imageView) {
            GlideUtils.loadImage(VodPlayerActivity.this.f3100c, imageView, VodPlayerActivity.this.r, R$drawable.fq_hj_video_default_bg, true);
        }

        @Override // com.slzhibo.library.utils.live.vod.listener.OnPlayVodListener
        public void onSubmitReport(View view, String str) {
            ((j1) VodPlayerActivity.this.f3101d).a(view, VodPlayerActivity.this.p, VodPlayerActivity.this.o, str);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_hj_simple_player_view_player;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void C() {
        super.C();
        this.f3102e.statusBarDarkFont(false).init();
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        String str;
        TextView textView = (TextView) this.l.findViewById(R$id.tv_video_name);
        TextView textView2 = (TextView) this.l.findViewById(R$id.tv_video_time);
        HJProductDetailEntity hJProductDetailEntity = (HJProductDetailEntity) getIntent().getParcelableExtra(ConstantUtils.RESULT_ITEM);
        String str2 = "";
        if (hJProductDetailEntity != null) {
            this.o = hJProductDetailEntity.id;
            this.p = hJProductDetailEntity.productId;
            str2 = hJProductDetailEntity.fileName;
            str = hJProductDetailEntity.createTime;
            this.r = hJProductDetailEntity.imgUrl;
        } else {
            str = str2;
        }
        textView.setText(str2);
        textView2.setText(i.a(str, "yyyy-MM-dd HH:mm:ss"));
        ((j1) this.f3101d).a(this.o, true);
        this.n = new PlayerView(this.f3099b, this.l, 1).setTitle(str2).setScaleType(2).showThumbnail(new a());
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        PlayerView playerView = this.n;
        if (playerView == null || !playerView.onBackPressed()) {
            super.onBackPressed();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        PlayerView playerView = this.n;
        if (playerView != null) {
            playerView.onConfigurationChanged(configuration);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        PlayerView playerView = this.n;
        if (playerView != null) {
            playerView.onDestroy();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        PlayerView playerView = this.n;
        if (playerView != null) {
            playerView.onPause();
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity, com.slzhibo.library.utils.rxlifecycle2.components.support.RxAppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        PlayerView playerView = this.n;
        if (playerView != null) {
            playerView.onResume();
        }
    }

    @Override // e.t.a.h.f.g.b1
    public void b(List<HJProductUrlEntity> list, boolean z) {
        this.n.setPlaySource(list);
        ((j1) this.f3101d).b(this.o);
        ArrayList arrayList = new ArrayList();
        String[] stringArray = getResources().getStringArray(R$array.fq_hj_report_type_names);
        for (int i2 = 0; i2 < stringArray.length; i2++) {
            ReportTypeEntity reportTypeEntity = new ReportTypeEntity();
            reportTypeEntity.code = String.valueOf(i2 + 2);
            reportTypeEntity.desc = stringArray[i2];
            arrayList.add(reportTypeEntity);
        }
        this.n.setReportData(arrayList);
    }

    @Override // e.t.a.h.f.g.b1
    public void g() {
        finish();
    }

    @Override // e.t.a.h.f.g.b1
    public void h() {
        PlayerView playerView = this.n;
        if (playerView != null) {
            playerView.setReportEnable(false);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public j1 z() {
        return new j1(this.f3100c, this);
    }
}
