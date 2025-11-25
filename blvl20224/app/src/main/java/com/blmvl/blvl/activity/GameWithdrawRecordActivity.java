package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.GameWithdrawRecordBean;
import com.comod.baselib.util.SpacesItemDecoration;
import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import e.c.a.e.m0;
import e.c.a.k.z;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.n;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class GameWithdrawRecordActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public z f309b;

    /* loaded from: classes.dex */
    public class a extends z {
        public a(Context context, Activity activity) {
            super(context, activity);
        }

        @Override // e.c.a.k.z
        public List a(String str) {
            return !TextUtils.isEmpty(str) ? JSON.parseArray(JSON.parseObject(str).getString(LitePalParser.NODE_LIST), GameWithdrawRecordBean.class) : new ArrayList();
        }

        @Override // e.c.a.k.z
        public d b(int i2) {
            return new m0();
        }

        @Override // e.c.a.k.z
        public String b() {
            return "/api/game/drawList";
        }

        @Override // e.c.a.k.z
        public RecyclerView.ItemDecoration e() {
            return new SpacesItemDecoration(n.a(GameWithdrawRecordActivity.this, 15));
        }

        @Override // e.c.a.k.z
        public String p() {
            return "getGameWithdrawRecord";
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        d(getString(R.string.str_withdraw_record));
        this.f309b = new a(this, this);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (a0.a(this.f309b)) {
            this.f309b.C();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.layout_abs_title_recyclerview_list;
    }
}
