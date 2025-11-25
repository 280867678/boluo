package com.blmvl.blvl.dialog;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.FragmentTransaction;
import android.view.Window;
import com.comod.baselib.fragment.AbsDialogFragment;
import e.f.a.d.e0;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class VideoCollectDetailDialogFragment extends AbsDialogFragment {
    @Override // com.comod.baselib.fragment.AbsDialogFragment
    public int getLayoutId() {
        return R.layout.fragment_dialog_video_collect_detail;
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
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
        int i2 = getArguments().getInt("VIDEO_COLLECT_ID", -1);
        if (i2 != -1) {
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            beginTransaction.add(R.id.container, VideoCollectDetailFragment.d(i2));
            beginTransaction.commitAllowingStateLoss();
        }
    }

    public final boolean r() {
        if (getDialog() == null || getDialog().getWindow() == null) {
            return true;
        }
        Window window = getDialog().getWindow();
        window.setWindowAnimations(R.style.anim_slide_bottom_in_out);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setLayout(-1, (e0.a(getContext()) * 9) / 10);
        window.setGravity(80);
        window.setDimAmount(0.0f);
        return false;
    }
}
