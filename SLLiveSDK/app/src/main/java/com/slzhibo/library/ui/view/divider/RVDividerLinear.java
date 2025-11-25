package com.slzhibo.library.ui.view.divider;

import android.content.Context;
//import android.support.annotation.ColorRes;
//import android.support.v4.content.ContextCompat;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;

import com.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;

public class RVDividerLinear extends Y_DividerItemDecoration {
    private final int colorRes;
    private final Context context;
    private float widthDp = 0.8f;

    private float getPaddingWidthDp() {
        return 0.0f;
    }

    public RVDividerLinear(Context context2, @ColorRes int i) {
        super(context2);
        this.context = context2;
        this.colorRes = i;
    }

    public RVDividerLinear(Context context2, @ColorRes int i, float f) {
        super(context2);
        this.context = context2;
        this.colorRes = i;
        this.widthDp = f;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        if (i == 0) {
            return new Y_DividerBuilder().create();
        }
        if (i == 1) {
            Y_DividerBuilder y_DividerBuilder = new Y_DividerBuilder();
            y_DividerBuilder.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, getPaddingWidthDp(), getPaddingWidthDp());
            y_DividerBuilder.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, getPaddingWidthDp(), getPaddingWidthDp());
            return y_DividerBuilder.create();
        }
        Y_DividerBuilder y_DividerBuilder2 = new Y_DividerBuilder();
        y_DividerBuilder2.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, getPaddingWidthDp(), getPaddingWidthDp());
        return y_DividerBuilder2.create();
    }
}
