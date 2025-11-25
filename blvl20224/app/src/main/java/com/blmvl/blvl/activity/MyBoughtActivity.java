package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.bean.VideoBean;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import e.c.a.e.g1;
import e.c.a.k.z;
import e.f.a.b.d;
import e.f.a.d.a0;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class MyBoughtActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public z f367b;

    /* loaded from: classes.dex */
    public class a extends z {
        public a(MyBoughtActivity myBoughtActivity, Context context, Activity activity) {
            super(context, activity);
        }

        @Override // e.c.a.k.z
        public List a(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    JSONObject parseObject = JSON.parseObject(str);
                    if (parseObject.containsKey(LitePalParser.NODE_LIST)) {
                        String string = parseObject.getString(LitePalParser.NODE_LIST);
                        if (!TextUtils.isEmpty(string)) {
                            return JSON.parseArray(string, VideoBean.class);
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return new ArrayList();
        }

        @Override // e.c.a.k.z
        public d b(int i2) {
            return new g1();
        }

        @Override // e.c.a.k.z
        public String b() {
            return "/api/ChargeVideo/maiguo";
        }

        @Override // e.c.a.k.z
        public int c() {
            return R.layout.item_video_mid_video_default;
        }

        @Override // e.c.a.k.z
        public String p() {
            return "getBoughtVideoData";
        }
    }

    public final void G() {
        this.f367b = new a(this, this, this);
        this.f367b.E();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_my_bought));
        G();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (a0.a(this.f367b)) {
            this.f367b.C();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.layout_abs_title_recyclerview_list;
    }
}
