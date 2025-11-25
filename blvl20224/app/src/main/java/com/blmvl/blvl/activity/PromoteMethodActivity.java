package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.activity.PromoteMethodActivity;
import com.blmvl.blvl.adapter.PromoteMethodAdapter;
import com.blmvl.blvl.bean.PromoteMethodItem;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import e.c.a.k.v;
import e.k.a.g;
import java.util.ArrayList;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class PromoteMethodActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f405b;

    /* renamed from: c  reason: collision with root package name */
    public LinearLayout f406c;

    public static void a(Context context) {
        context.startActivity(new Intent(context, PromoteMethodActivity.class));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        g b2 = g.b(this);
        b2.D();
        b2.c(false);
        b2.c(R.color.white);
        b2.w();
    }

    public final void G() {
        try {
            this.f405b = (RecyclerView) findViewById(R.id.recyclerView);
            SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
            linearLayoutManager.setOrientation(1);
            this.f405b.setLayoutManager(linearLayoutManager);
            PromoteMethodAdapter promoteMethodAdapter = new PromoteMethodAdapter();
            this.f405b.setAdapter(promoteMethodAdapter);
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < 6; i2++) {
                PromoteMethodItem promoteMethodItem = new PromoteMethodItem();
                if (i2 == 0) {
                    promoteMethodItem.setTitle("通過微信群分享");
                    promoteMethodItem.setDesc("把推廣二維碼或者邀請鏈接分享到微信基友群通過微信群分享");
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(Integer.valueOf((int) R.mipmap.ic_wechat));
                    promoteMethodItem.setIcons(arrayList2);
                } else if (i2 == 1) {
                    promoteMethodItem.setTitle("通過QQ群分享");
                    promoteMethodItem.setDesc("把推廣二維碼或者邀請鏈接分享到QQ基友群");
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(Integer.valueOf((int) R.mipmap.ic_qq));
                    promoteMethodItem.setIcons(arrayList3);
                } else if (i2 == 2) {
                    promoteMethodItem.setTitle("通過微信、QQ好友分享");
                    promoteMethodItem.setDesc("把推廣二維碼或者邀請鏈接發送給好基友分享");
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(Integer.valueOf((int) R.mipmap.ic_wechat));
                    arrayList4.add(Integer.valueOf((int) R.mipmap.ic_qq));
                    promoteMethodItem.setIcons(arrayList4);
                } else if (i2 == 3) {
                    promoteMethodItem.setTitle("通過附近的人分享");
                    promoteMethodItem.setDesc("可以通過QQ附近的人、陌陌、探探、Soul等推廣");
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(Integer.valueOf((int) R.mipmap.ic_soul));
                    arrayList5.add(Integer.valueOf((int) R.mipmap.ic_momo));
                    arrayList5.add(Integer.valueOf((int) R.mipmap.ic_tantan));
                    arrayList5.add(Integer.valueOf((int) R.mipmap.ic_qq));
                    promoteMethodItem.setIcons(arrayList5);
                } else if (i2 == 4) {
                    promoteMethodItem.setTitle("通過百度貼吧、各大論壇推廣");
                    promoteMethodItem.setDesc("把二維碼圖片分享到貼吧及各大論壇社區");
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(Integer.valueOf((int) R.mipmap.ic_tieba));
                    promoteMethodItem.setIcons(arrayList6);
                } else {
                    promoteMethodItem.setTitle("通過新聞APP推廣");
                    promoteMethodItem.setDesc("可以通過網易新聞、今日頭條、皮皮蝦等新聞APP評論區推廣您的二維碼或鏈接");
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(Integer.valueOf((int) R.mipmap.ic_wangyi));
                    promoteMethodItem.setIcons(arrayList7);
                }
                arrayList.add(promoteMethodItem);
            }
            promoteMethodAdapter.addItems(arrayList);
            ImageView imageView = (ImageView) findViewById(R.id.img_back);
            TextView textView = (TextView) findViewById(R.id.tv_title);
            this.f406c = (LinearLayout) findViewById(R.id.layout_go_promote);
            this.f406c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.s0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PromoteMethodActivity.this.a(view);
                }
            });
            v.a("BL_PROMOTE_METHOD_PAGE");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_promote_method;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        G();
    }

    public /* synthetic */ void a(View view) {
        finish();
    }
}
