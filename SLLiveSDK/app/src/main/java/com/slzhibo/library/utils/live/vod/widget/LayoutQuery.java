package com.slzhibo.library.utils.live.vod.widget;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

public class LayoutQuery {
    private Activity activity;
    private final Context context;
    private View rootView;
    private View view;

    public LayoutQuery(Context context2, View view2) {
        this.context = context2;
        this.rootView = view2;
    }

    public LayoutQuery(Activity activity2) {
        this.context = activity2;
        this.activity = activity2;
    }

    public LayoutQuery id(int i) {
        View view2 = this.rootView;
        if (view2 == null) {
            this.view = this.activity.findViewById(i);
        } else {
            this.view = view2.findViewById(i);
        }
        return this;
    }

    public LayoutQuery image(int i) {
        View view2 = this.view;
        if (view2 instanceof ImageView) {
            ((ImageView) view2).setImageResource(i);
        }
        return this;
    }

    public LayoutQuery visible() {
        View view2 = this.view;
        if (view2 != null) {
            view2.setVisibility(View.VISIBLE);
        }
        return this;
    }

    public LayoutQuery gone() {
        View view2 = this.view;
        if (view2 != null) {
            view2.setVisibility(View.GONE);
        }
        return this;
    }

    public LayoutQuery invisible() {
        View view2 = this.view;
        if (view2 != null) {
            view2.setVisibility(View.INVISIBLE);
        }
        return this;
    }

    public LayoutQuery clicked(View.OnClickListener onClickListener) {
        View view2 = this.view;
        if (view2 != null) {
            view2.setOnClickListener(onClickListener);
        }
        return this;
    }

    public LayoutQuery text(CharSequence charSequence) {
        View view2 = this.view;
        if (view2 != null && (view2 instanceof TextView)) {
            ((TextView) view2).setText(charSequence);
        }
        return this;
    }

    public LayoutQuery visibility(int i) {
        View view2 = this.view;
        if (view2 != null) {
            view2.setVisibility(i);
        }
        return this;
    }

    private void size(boolean z, int i, boolean z2) {
        View view2 = this.view;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (i > 0 && z2) {
                i = dip2pixel(this.context, (float) i);
            }
            if (z) {
                layoutParams.width = i;
            } else {
                layoutParams.height = i;
            }
            this.view.setLayoutParams(layoutParams);
        }
    }

    public void height(int i, boolean z) {
        size(false, i, z);
    }

    public int dip2pixel(Context context2, float f) {
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, f, context2.getResources().getDisplayMetrics());
    }

    public float pixel2dip(Context context2, float f) {
        return f / (((float) context2.getResources().getDisplayMetrics().densityDpi) / 160.0f);
    }
}
