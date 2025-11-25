package com.slzhibo.library.ui.view.dialog;

import android.graphics.Color;
import android.os.Bundle;
import android.support.v4.content.ContextCompat;
import android.text.Html;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.ui.view.dialog.GuardOpenContentDialog;
import com.slzhibo.library.ui.view.dialog.GuardOpenTipsDialog;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.AppUtils;

/* loaded from: classes2.dex */
public class GuardOpenTipsDialog extends BaseDialogFragment {

    /* renamed from: b  reason: collision with root package name */
    public View.OnClickListener f4181b;

    /* renamed from: c  reason: collision with root package name */
    public GuardItemEntity f4182c;

    /* renamed from: d  reason: collision with root package name */
    public GuardOpenContentDialog.h f4183d;

    public static GuardOpenTipsDialog a(int i2, GuardItemEntity guardItemEntity, GuardOpenContentDialog.h hVar) {
        GuardOpenTipsDialog guardOpenTipsDialog = new GuardOpenTipsDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("TIP_KEY", i2);
        bundle.putParcelable("serItem", guardItemEntity);
        guardOpenTipsDialog.setArguments(bundle);
        guardOpenTipsDialog.setOpenGuardCallbackListener(hVar);
        return guardOpenTipsDialog;
    }

    private void setOpenClickListener(View.OnClickListener onClickListener) {
        this.f4181b = onClickListener;
    }

    private void setOpenGuardCallbackListener(GuardOpenContentDialog.h hVar) {
        this.f4183d = hVar;
    }

    public /* synthetic */ void b(View view) {
        dismiss();
        View.OnClickListener onClickListener = this.f4181b;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void c(View view) {
        dismiss();
        if (!AppUtils.isEnableGuard()) {
            showToast(getString(R$string.fq_guard_model_close));
        } else {
            GuardOpenContentDialog.a(this.f4182c, this.f4183d).show(getFragmentManager());
        }
    }

    public /* synthetic */ void d(View view) {
        dismiss();
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_open_guard_tips;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.7d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.f4182c = (GuardItemEntity) getArguments().getParcelable("serItem");
        TextView textView = (TextView) view.findViewById(R$id.tv_cancel);
        TextView textView2 = (TextView) view.findViewById(R$id.tv_sure);
        TextView textView3 = (TextView) view.findViewById(R$id.tv_content);
        TextView textView4 = (TextView) view.findViewById(R$id.tv_tips);
        TextView textView5 = (TextView) view.findViewById(R$id.tv_open_room);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.ll_btn_bg);
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_bg);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R$id.rl_root);
        View findViewById = view.findViewById(R$id.ib_close);
        textView3.setTextColor(Color.parseColor("#494949"));
        switch (getArgumentsInt("TIP_KEY")) {
            case 11:
                findViewById.setVisibility(0);
                imageView.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_ic_nobility_dialog_bg_ktsh));
                relativeLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_bottom_corners_white_bg_2));
                imageView.setVisibility(0);
                textView4.setVisibility(8);
                textView3.setTextColor(Color.parseColor("#559CF1"));
                textView3.setText(R$string.fq_guard_open_room_tips2);
                textView3.setVisibility(0);
                textView5.setVisibility(0);
                linearLayout.setVisibility(4);
                break;
            case 12:
                textView4.setVisibility(8);
                textView.setVisibility(0);
                textView5.setVisibility(8);
                linearLayout.setVisibility(0);
                GuardItemEntity guardItemEntity = (GuardItemEntity) getArguments().getParcelable("serItem");
                if (guardItemEntity != null) {
                    textView3.setText(Html.fromHtml(this.mContext.getString(R$string.fq_guard_open_dialog_tips, guardItemEntity.anchorName, AppUtils.formatDisplayPrice(guardItemEntity.price, false), guardItemEntity.name)));
                    break;
                }
                break;
            case 13:
                textView4.setVisibility(0);
                textView.setVisibility(0);
                textView5.setVisibility(4);
                linearLayout.setVisibility(0);
                textView4.setText(R$string.fq_guard_continue_open_tips);
                GuardItemEntity guardItemEntity2 = (GuardItemEntity) getArguments().getParcelable("serItem");
                if (guardItemEntity2 != null) {
                    textView3.setText(Html.fromHtml(this.mContext.getString(R$string.fq_guard_open_dialog_tips, guardItemEntity2.anchorName, AppUtils.formatDisplayPrice(guardItemEntity2.price, false), guardItemEntity2.name)));
                    break;
                }
                break;
            case 14:
                textView4.setVisibility(4);
                textView.setVisibility(8);
                linearLayout.setVisibility(0);
                textView5.setVisibility(4);
                textView2.setText(R$string.fq_know);
                textView3.setText(R$string.fq_guard_no_open_tips);
                break;
            case 15:
                textView4.setVisibility(0);
                textView.setVisibility(0);
                textView5.setVisibility(4);
                linearLayout.setVisibility(0);
                textView4.setText(R$string.fq_guard_cover_open_tips);
                GuardItemEntity guardItemEntity3 = (GuardItemEntity) getArguments().getParcelable("serItem");
                if (guardItemEntity3 != null) {
                    textView3.setText(Html.fromHtml(this.mContext.getString(R$string.fq_guard_open_dialog_tips, guardItemEntity3.anchorName, AppUtils.formatDisplayPrice(guardItemEntity3.price, false), guardItemEntity3.name)));
                    break;
                }
                break;
            default:
                return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardOpenTipsDialog.this.a(view2);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.c1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardOpenTipsDialog.this.b(view2);
            }
        });
        textView5.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.b1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardOpenTipsDialog.this.c(view2);
            }
        });
        findViewById.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.f.b.a1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardOpenTipsDialog.this.d(view2);
            }
        });
    }

    public static GuardOpenTipsDialog a(int i2, GuardItemEntity guardItemEntity, View.OnClickListener onClickListener) {
        GuardOpenTipsDialog guardOpenTipsDialog = new GuardOpenTipsDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("TIP_KEY", i2);
        bundle.putParcelable("serItem", guardItemEntity);
        guardOpenTipsDialog.setOpenClickListener(onClickListener);
        guardOpenTipsDialog.setArguments(bundle);
        return guardOpenTipsDialog;
    }

    public static GuardOpenTipsDialog a(int i2) {
        GuardOpenTipsDialog guardOpenTipsDialog = new GuardOpenTipsDialog();
        Bundle bundle = new Bundle();
        bundle.putInt("TIP_KEY", i2);
        guardOpenTipsDialog.setArguments(bundle);
        return guardOpenTipsDialog;
    }

    public /* synthetic */ void a(View view) {
        dismiss();
    }
}
