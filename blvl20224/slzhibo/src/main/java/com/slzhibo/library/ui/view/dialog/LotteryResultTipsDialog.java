package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.LotteryPrizeEntity;
import com.slzhibo.library.ui.adapter.LotteryPrizeAdapter;
import com.slzhibo.library.ui.view.dialog.LotteryResultTipsDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLotteryResultGrid;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import e.t.a.f.o;
import e.t.a.i.c0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class LotteryResultTipsDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public RelativeLayout f4310b;

    /* renamed from: c  reason: collision with root package name */
    public ImageView f4311c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f4312d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f4313e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f4314f;

    /* renamed from: g  reason: collision with root package name */
    public TextView f4315g;

    /* renamed from: h  reason: collision with root package name */
    public SVGAImageView f4316h;

    /* renamed from: i  reason: collision with root package name */
    public RecyclerView f4317i;
    public LotteryPrizeAdapter j;
    public View.OnClickListener k;
    public ArrayList<LotteryPrizeEntity> l;
    public View m;
    public SVGAParser n;

    public static LotteryResultTipsDialog a(ArrayList<LotteryPrizeEntity> arrayList, View.OnClickListener onClickListener) {
        Bundle bundle = new Bundle();
        LotteryResultTipsDialog lotteryResultTipsDialog = new LotteryResultTipsDialog();
        bundle.putParcelableArrayList("itemValue", arrayList);
        lotteryResultTipsDialog.setArguments(bundle);
        lotteryResultTipsDialog.setOnStartListener(onClickListener);
        return lotteryResultTipsDialog;
    }

    public /* synthetic */ void b(View view) {
        if (this.k != null) {
            dismiss();
            this.k.onClick(view);
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.l = bundle.getParcelableArrayList("itemValue");
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getHeightScale() {
        int i2 = this.mHeightPixels;
        if (i2 <= 1280) {
            return 0.63d;
        }
        return (i2 <= 1280 || i2 > 1920) ? 0.53d : 0.61d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_lottery_result_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 1.0d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R$id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.b2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LotteryResultTipsDialog.this.a(view2);
            }
        });
        view.findViewById(R$id.tv_start).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.a2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LotteryResultTipsDialog.this.b(view2);
            }
        });
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f4315g = (TextView) view.findViewById(R$id.tv_top_tips);
        this.f4310b = (RelativeLayout) view.findViewById(R$id.rl_single_prize_bg);
        this.m = view.findViewById(R$id.ll_single_prize_bg);
        this.f4311c = (ImageView) view.findViewById(R$id.iv_single_prize);
        this.f4312d = (TextView) view.findViewById(R$id.tv_single_num);
        this.f4313e = (TextView) view.findViewById(R$id.tv_gift_name);
        this.f4314f = (TextView) view.findViewById(R$id.tv_gold);
        this.f4317i = (RecyclerView) view.findViewById(R$id.ry_multi);
        this.f4316h = (SVGAImageView) view.findViewById(R$id.iv_svga);
        this.n = new SVGAParser(this.mContext);
        q();
        AppUtils.setTextViewLeftDrawable(this.mContext, this.f4314f, R$drawable.fq_ic_placeholder_gold, 15, 15);
        ArrayList<LotteryPrizeEntity> arrayList = this.l;
        if (arrayList == null || arrayList.isEmpty()) {
            this.f4310b.setVisibility(4);
            this.m.setVisibility(4);
            this.f4317i.setVisibility(4);
        } else if (this.l.size() == 1) {
            this.f4310b.setVisibility(0);
            this.m.setVisibility(0);
            this.f4317i.setVisibility(4);
            LotteryPrizeEntity lotteryPrizeEntity = this.l.get(0);
            GlideUtils.loadImage(this.mContext, this.f4311c, lotteryPrizeEntity.propUrl);
            this.f4312d.setText(lotteryPrizeEntity.getPropNumStr());
            this.f4313e.setText(lotteryPrizeEntity.propName);
            this.f4314f.setText(lotteryPrizeEntity.getPropGoldStr());
            b(this.l);
            if (lotteryPrizeEntity.isMaxPriceProp()) {
                r();
            } else {
                this.f4316h.setVisibility(4);
            }
        } else if (this.l.size() > 1) {
            this.f4316h.setVisibility(4);
            this.f4310b.setVisibility(4);
            this.m.setVisibility(4);
            this.f4317i.setVisibility(0);
            b(this.l);
            this.j.setNewData(this.l);
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment, android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onDetach() {
        super.onDetach();
        SVGAImageView sVGAImageView = this.f4316h;
        if (sVGAImageView != null) {
            sVGAImageView.a(true);
        }
    }

    public final void q() {
        this.j = new LotteryPrizeAdapter(R$layout.fq_item_dialog_winnig);
        this.f4317i.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.f4317i.setHasFixedSize(true);
        this.f4317i.addItemDecoration(new RVDividerLotteryResultGrid(this.mContext, R$color.fq_color_transparent));
        this.f4317i.setAdapter(this.j);
        this.j.bindToRecyclerView(this.f4317i);
    }

    public final void r() {
        c0.b(o.b().a("lottery_anim_award.svga"), this.f4316h, this.n);
    }

    public void setOnStartListener(View.OnClickListener onClickListener) {
        this.k = onClickListener;
    }

    public final void b(List<LotteryPrizeEntity> list) {
        LotteryPrizeEntity lotteryPrizeEntity = list.get(0);
        if (lotteryPrizeEntity.isBroadcastScopeRoom()) {
            this.f4315g.setVisibility(0);
            this.f4315g.setText(Html.fromHtml(getString(R$string.fq_text_get_gift_tip, lotteryPrizeEntity.propName)));
        } else if (lotteryPrizeEntity.isBroadcastScopePlatform()) {
            this.f4315g.setVisibility(0);
            this.f4315g.setText(Html.fromHtml(getString(R$string.fq_text_get_gift_tip_2, lotteryPrizeEntity.propName)));
        } else {
            this.f4315g.setVisibility(4);
        }
    }

    public /* synthetic */ void a(View view) {
        dismiss();
    }
}
