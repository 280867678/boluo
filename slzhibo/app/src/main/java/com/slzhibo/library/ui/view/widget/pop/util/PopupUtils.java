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
import androidx.annotation.StringRes;
import androidx.core.view.GravityCompat;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupSDK;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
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

    public static boolean isListEmpty(List<?> list) {
        return list == null || list.size() <= 0;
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

    public static float range(float f, float f2, float f3) {
        return Math.max(f2, Math.min(f, f3));
    }

    public static double range(double d, double d2, double d3) {
        return Math.max(d2, Math.min(d, d3));
    }

    public static int range(int i, int i2, int i3) {
        return Math.max(i2, Math.min(i, i3));
    }

    public static long range(long j, long j2, long j3) {
        return Math.max(j2, Math.min(j, j3));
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

    public static <I, O> O cast(I i, Class<O> cls, O... oArr) {
        if (i != null && cls.isAssignableFrom(i.getClass())) {
            try {
                return cls.cast(i);
            } catch (ClassCastException unused) {
            }
        }
        if (oArr == null || oArr.length <= 0) {
            return null;
        }
        return oArr[0];
    }

    public static String gravityToString(int i) {
        StringBuilder sb = new StringBuilder();
        if ((i & 119) == 119) {
            sb.append("FILL");
            sb.append(" | ");
        } else {
            if ((i & 112) == 112) {
                sb.append("FILL_VERTICAL");
                sb.append(" | ");
            } else {
                if ((i & 48) == 48) {
                    sb.append("TOP");
                    sb.append(" | ");
                }
                if ((i & 80) == 80) {
                    sb.append("BOTTOM");
                    sb.append(" | ");
                }
            }
            if ((i & 7) == 7) {
                sb.append("FILL_HORIZONTAL");
                sb.append(" | ");
            } else {
                if ((i & GravityCompat.START) == 8388611) {
                    sb.append("START");
                    sb.append(" | ");
                } else if ((i & 3) == 3) {
                    sb.append("LEFT");
                    sb.append(" | ");
                }
                if ((i & GravityCompat.END) == 8388613) {
                    sb.append("END");
                    sb.append(" | ");
                } else if ((i & 5) == 5) {
                    sb.append("RIGHT");
                    sb.append(" | ");
                }
            }
        }
        if ((i & 17) == 17) {
            sb.append("CENTER");
            sb.append(" | ");
        } else {
            if ((i & 112) == 16) {
                sb.append("CENTER_VERTICAL");
                sb.append(" | ");
            }
            if ((i & 7) == 1) {
                sb.append("CENTER_HORIZONTAL");
                sb.append(" | ");
            }
        }
        if (sb.length() == 0) {
            sb.append("NO GRAVITY");
            sb.append(" | ");
        }
        if ((i & 268435456) == 268435456) {
            sb.append("DISPLAY_CLIP_VERTICAL");
            sb.append(" | ");
        }
        if ((i & 16777216) == 16777216) {
            sb.append("DISPLAY_CLIP_HORIZONTAL");
            sb.append(" | ");
        }
        sb.delete(sb.length() - 3, sb.length());
        return sb.toString();
    }

    public static <T> T requireNonNull(T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }

    public static String getString(@StringRes int i, Object... objArr) {
        if (i == 0) {
            return null;
        }
        try {
            return BasePopupSDK.getApplication().getResources().getString(i, objArr);
        } catch (Exception unused) {
            return "";
        }
    }
}
