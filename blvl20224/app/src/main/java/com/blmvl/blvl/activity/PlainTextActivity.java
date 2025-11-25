package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.qcloud.core.util.IOUtils;
import e.c.a.k.v;
import e.f.a.d.k0;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class PlainTextActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public TextView f384b;

    public static void a(Context context, String str, String str2) {
        Intent intent = new Intent(context, PlainTextActivity.class);
        intent.putExtra("content", str);
        intent.putExtra("title", str2);
        context.startActivity(intent);
    }

    public final void G() {
        this.f384b = (TextView) findViewById(R.id.tv_content);
        k0.a(this.f384b);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_plain_text;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        try {
            String stringExtra = getIntent().getStringExtra("content");
            String stringExtra2 = getIntent().getStringExtra("title");
            if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(stringExtra2)) {
                G();
                d(stringExtra2);
                this.f384b.setText(stringExtra.replace("##", IOUtils.LINE_SEPARATOR_UNIX));
                v.a("BL_PLAIN_TEXT_PAGE");
                return;
            }
            finish();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
