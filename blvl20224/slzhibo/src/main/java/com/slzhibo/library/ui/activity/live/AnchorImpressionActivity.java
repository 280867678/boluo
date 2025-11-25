package com.slzhibo.library.ui.activity.live;

import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.ImpressionEntity;
import com.slzhibo.library.model.db.LightImpressionDBEntity;
import com.slzhibo.library.ui.activity.live.AnchorImpressionActivity;
import com.slzhibo.library.ui.adapter.AnchorImpressionAdapter;
import com.slzhibo.library.ui.view.divider.RVDividerGridItem3;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import e.t.a.h.e.k;
import e.t.a.h.f.g.d;
import e.t.a.i.b0;
import e.t.a.i.h;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AnchorImpressionActivity extends BaseActivity<k> implements d {
    public TextView n;
    public RecyclerView o;
    public AnchorImpressionAdapter p;
    public List<String> q;
    public List<ImpressionEntity> r = new ArrayList();
    public String s;
    public String t;
    public String u;
    public ImpressionEntity v;

    /* loaded from: classes2.dex */
    public class a implements StateView.e {
        public a() {
        }

        @Override // com.slzhibo.library.ui.view.widget.StateView.e
        public void a() {
            if (AnchorImpressionActivity.this.v != null) {
                ((k) AnchorImpressionActivity.this.f3101d).a(AnchorImpressionActivity.this.t, AnchorImpressionActivity.this.u, AnchorImpressionActivity.this.f3103f);
            }
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public int B() {
        return R$layout.fq_achieve_activity_anchor_impression;
    }

    @Override // e.t.a.h.f.g.d
    public void D() {
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void G() {
        super.G();
        this.p.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.a.b.b
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                AnchorImpressionActivity.this.a(baseQuickAdapter, view, i2);
            }
        });
        this.f3103f.setOnRetryClickListener(new a());
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public View Q() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // e.t.a.h.f.g.d
    public void f(List<ImpressionEntity> list) {
        this.r.clear();
        this.r.addAll(list);
        List<String> list2 = this.q;
        if (list2 == null || list2.isEmpty()) {
            this.p.notifyDataSetChanged();
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            ImpressionEntity impressionEntity = list.get(i2);
            if (this.q.contains(impressionEntity.impressionId)) {
                this.p.a(String.valueOf(i2), impressionEntity.impressionId);
            }
        }
        this.p.notifyDataSetChanged();
    }

    public final void h0() {
        this.o.setLayoutManager(new GridLayoutManager(this.f3100c, 3));
        this.p = new AnchorImpressionAdapter(R$layout.fq_achieve_item_impression_label, this.r);
        this.o.addItemDecoration(new RVDividerGridItem3(this.f3100c, 17170445));
        this.o.setAdapter(this.p);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initData() {
        this.v = (ImpressionEntity) getIntent().getParcelableExtra(ConstantUtils.RESULT_ITEM);
        ImpressionEntity impressionEntity = this.v;
        if (impressionEntity != null) {
            this.n.setText(Html.fromHtml(getString(R$string.fq_achieve_add_anchor_impression_tips, new Object[]{impressionEntity.anchorName})));
            ImpressionEntity impressionEntity2 = this.v;
            this.s = impressionEntity2.anchorId;
            this.u = impressionEntity2.anchorOpenId;
            this.t = impressionEntity2.anchorAppId;
            this.q = ((k) this.f3101d).a(this.s, this.t);
            ((k) this.f3101d).a(this.t, this.u, this.f3103f);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        this.n = (TextView) findViewById(R$id.tv_anchor_name);
        this.o = (RecyclerView) findViewById(R$id.recycler_view);
        a(R$string.fq_achieve_add_anchor_impression, R$string.fq_btn_save, new View.OnClickListener() { // from class: e.t.a.h.a.b.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnchorImpressionActivity.this.a(view);
            }
        });
        h0();
    }

    public /* synthetic */ void a(View view) {
        List<ImpressionEntity> list = this.r;
        if (!(list == null || list.isEmpty())) {
            List<String> a2 = this.p.a();
            String a3 = b0.a(a2);
            this.q = ((k) this.f3101d).a(this.s, this.t);
            List<String> list2 = this.q;
            String str = "";
            if (list2 != null && !list2.isEmpty()) {
                StringBuffer stringBuffer = new StringBuffer();
                for (String str2 : this.q) {
                    if (!a2.contains(str2)) {
                        stringBuffer.append(str2);
                        stringBuffer.append(",");
                    }
                }
                if (stringBuffer.length() != 0) {
                    str = stringBuffer.substring(0, stringBuffer.length() - 1);
                }
            }
            ((k) this.f3101d).a(this.t, this.u, a3, str);
        }
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public k z() {
        return new k(this.f3100c, this);
    }

    public /* synthetic */ void a(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
        this.p.a(String.valueOf(i2), this.r.get(i2));
    }

    @Override // e.t.a.h.f.g.d
    public void a(List<ImpressionEntity> list, String str) {
        a(this.s, this.t, str);
        j(R$string.fq_achieve_save_success);
        finish();
    }

    public final void a(String str, String str2, String str3) {
        LightImpressionDBEntity lightImpressionDBEntity = new LightImpressionDBEntity();
        lightImpressionDBEntity.appId = UserInfoManager.getInstance().getAppId();
        lightImpressionDBEntity.userId = UserInfoManager.getInstance().getUserId();
        lightImpressionDBEntity.anchorId = str;
        lightImpressionDBEntity.anchorAppId = str2;
        lightImpressionDBEntity.impressionIds = str3;
        h.a(lightImpressionDBEntity);
    }
}
