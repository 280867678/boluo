package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.UploadRuleAnswerActivity;
import com.blmvl.blvl.adapter.UploadRuleAnswerAdapter;
import com.blmvl.blvl.bean.UploadRuleAnswerItemBean;
import e.c.a.i.d;
import e.c.a.k.b0;
import e.f.a.d.s;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class UploadRuleAnswerActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public LinearLayout f535b;

    /* renamed from: c  reason: collision with root package name */
    public RecyclerView f536c;

    /* renamed from: d  reason: collision with root package name */
    public UploadRuleAnswerAdapter f537d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f538e;

    /* loaded from: classes.dex */
    public class a extends LinearLayoutManager {
        public a(UploadRuleAnswerActivity uploadRuleAnswerActivity, Context context) {
            super(context);
        }

        @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
        public boolean canScrollHorizontally() {
            return false;
        }

        @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
        public boolean canScrollVertically() {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {
        public b() {
        }

        public /* synthetic */ void a(String str, View view) {
            PlainTextActivity.a(UploadRuleAnswerActivity.this, str, "菠蘿直播上傳規範");
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            UploadRuleAnswerActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            UploadRuleAnswerActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            UploadRuleAnswerActivity.this.finish();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str)) {
                    JSONObject parseObject = JSON.parseObject(str);
                    if (parseObject != null) {
                        String string = parseObject.getString("answer");
                        final String string2 = parseObject.getString("rule_text");
                        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
                            UploadRuleAnswerActivity.this.finish();
                        } else {
                            List parseArray = JSON.parseArray(string, UploadRuleAnswerItemBean.class);
                            if (parseArray == null || parseArray.isEmpty()) {
                                UploadRuleAnswerActivity.this.finish();
                            } else {
                                UploadRuleAnswerActivity.this.f537d.refreshAddItems(parseArray);
                                UploadRuleAnswerActivity.this.f535b.setVisibility(0);
                                UploadRuleAnswerActivity.this.f535b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.t1
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        b.this.a(string2, view);
                                    }
                                });
                            }
                        }
                    } else {
                        UploadRuleAnswerActivity.this.finish();
                    }
                } else {
                    UploadRuleAnswerActivity.this.finish();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                UploadRuleAnswerActivity.this.finish();
            }
        }
    }

    public final void G() {
        d.s(new b());
    }

    public final void N() {
        this.f535b = (LinearLayout) findViewById(R.id.layout_rule);
        this.f535b.setVisibility(8);
        this.f536c = (RecyclerView) findViewById(R.id.recyclerView);
        this.f538e = (TextView) findViewById(R.id.tv_read_rule_hint);
        this.f538e.setText("答題前可先閱讀《菠蘿直播上傳規範》");
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_upload_rule_answer;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        N();
        d("菠蘿直播上傳規範答題");
        a aVar = new a(this, this);
        aVar.setOrientation(0);
        this.f536c.setLayoutManager(aVar);
        this.f537d = new UploadRuleAnswerAdapter();
        this.f536c.setAdapter(this.f537d);
        this.f537d.setOnNextClickListener(new UploadRuleAnswerAdapter.a() { // from class: e.c.a.c.u1
            @Override // com.blmvl.blvl.adapter.UploadRuleAnswerAdapter.a
            public final void a(View view, UploadRuleAnswerItemBean uploadRuleAnswerItemBean, int i2) {
                UploadRuleAnswerActivity.this.a(view, uploadRuleAnswerItemBean, i2);
            }
        });
        G();
    }

    public /* synthetic */ void a(View view, UploadRuleAnswerItemBean uploadRuleAnswerItemBean, int i2) {
        try {
            if (i2 < this.f537d.getItemCount() - 1) {
                this.f536c.scrollToPosition(i2 + 1);
            } else {
                b0.D().d(true);
                s.a(this, PostVideoActivity.class);
                finish();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
