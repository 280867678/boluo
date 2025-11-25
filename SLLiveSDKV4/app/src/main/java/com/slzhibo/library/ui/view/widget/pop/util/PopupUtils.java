package com.slzhibo.library.ui.view.widget.pop.util;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupSDK;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class PopupUtils {
    public static boolean isBackgroundInvalidated(Drawable drawable) {
        return drawable == null || ((drawable instanceof ColorDrawable) && ((ColorDrawable) drawable).getColor() == 0);
    }

    public static View clearViewFromParent(View view) {
        if (view == null) {
            return view;
        }
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
        return view;
    }

    public static Activity getActivity(Context context) {
        return getActivity(context, true);
    }

    public static Activity getActivity(Context context, boolean z) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        int i = 0;
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (i > 20) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
            i++;
        }
        if (z) {
            return BasePopupSDK.getInstance().getTopActivity();
        }
        return null;
    }

    public static long getAnimationDuration(Animation animation, long j) {
        if (animation == null) {
            return j;
        }
        long duration = animation.getDuration();
        return duration < 0 ? j : duration;
    }

    public static long getAnimatorDuration(Animator animator, long j) {
        long j2;
        if (animator == null) {
            return j;
        }
        if (animator instanceof AnimatorSet) {
            AnimatorSet animatorSet = (AnimatorSet) animator;
            j2 = animatorSet.getDuration();
            if (j2 < 0) {
                Iterator<Animator> it2 = animatorSet.getChildAnimations().iterator();
                while (it2.hasNext()) {
                    j2 = Math.max(j2, it2.next().getDuration());
                }
            }
        } else {
            j2 = animator.getDuration();
        }
        return j2 < 0 ? j : j2;
    }

    public static boolean isActivityAlive(Activity activity) {
        if (activity == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            return !activity.isFinishing() && !activity.isDestroyed();
        }
        return !activity.isFinishing();
    }
}
