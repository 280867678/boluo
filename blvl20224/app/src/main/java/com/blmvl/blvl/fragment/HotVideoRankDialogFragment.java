package com.blmvl.blvl.fragment;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.v4.app.FragmentTransaction;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.fragment.HotVideoRankDialogFragment;
import com.comod.baselib.fragment.AbsDialogFragment;
import e.f.a.d.n;
import java.util.Objects;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class HotVideoRankDialogFragment extends AbsDialogFragment {

    /* renamed from: c  reason: collision with root package name */
    public TextView f774c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f775d;

    public /* synthetic */ void a(View view) {
        dismiss();
    }

    @Override // com.comod.baselib.fragment.AbsDialogFragment
    public int getLayoutId() {
        return R.layout.fragment_hot_video_rank;
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        try {
            if (!r()) {
                q();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void q() {
        try {
            this.f774c = (TextView) this.f942b.findViewById(R.id.tv_title);
            this.f775d = (ImageView) this.f942b.findViewById(R.id.img_close);
            this.f775d.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HotVideoRankDialogFragment.this.a(view);
                }
            });
            Bundle arguments = getArguments();
            if (arguments != null) {
                int i2 = arguments.getInt("key_type", 1);
                if (i2 == 1) {
                    this.f774c.setText(getString(R.string.str_hot_play));
                } else if (i2 == 2) {
                    this.f774c.setText(getString(R.string.str_hot_buy));
                }
                HotVideoRankListFragment a2 = HotVideoRankListFragment.a(i2, 2);
                FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
                beginTransaction.replace(R.id.container, a2);
                beginTransaction.commitAllowingStateLoss();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final boolean r() {
        if (getDialog() == null || getDialog().getWindow() == null) {
            return true;
        }
        Window window = getDialog().getWindow();
        window.getDecorView().setPadding(0, 0, 0, 0);
        window.setWindowAnimations(R.style.anim_slide_bottom_in_out);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setLayout(-1, n.a((Context) Objects.requireNonNull(getContext()), 500));
        window.setGravity(80);
        window.setDimAmount(0.0f);
        return false;
    }
}
