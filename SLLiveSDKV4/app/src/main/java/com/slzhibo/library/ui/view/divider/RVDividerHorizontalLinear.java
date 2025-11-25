package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;

/* loaded from: classes3.dex */
public class RVDividerHorizontalLinear extends Y_DividerItemDecoration {
    private int colorRes;
    private Context context;
    private boolean isFirstItemLeftSideLine;
    private float widthDp;

    private float getPaddingWidthDp() {
        return 0.0f;
    }

    public RVDividerHorizontalLinear(Context context, @ColorRes int i, float f) {
        super(context);
        this.widthDp = 0.8f;
        this.isFirstItemLeftSideLine = true;
        this.context = context;
        this.colorRes = i;
        this.widthDp = f;
    }

    public RVDividerHorizontalLinear(Context context, @ColorRes int i, float f, boolean z) {
        super(context);
        this.widthDp = 0.8f;
        this.isFirstItemLeftSideLine = true;
        this.context = context;
        this.colorRes = i;
        this.widthDp = f;
        this.isFirstItemLeftSideLine = z;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        if (i == 0 && this.isFirstItemLeftSideLine) {
            Y_DividerBuilder y_DividerBuilder = new Y_DividerBuilder();
            y_DividerBuilder.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, getPaddingWidthDp(), getPaddingWidthDp());
            return y_DividerBuilder.create();
        } else if (i == 1) {
            Y_DividerBuilder y_DividerBuilder2 = new Y_DividerBuilder();
            y_DividerBuilder2.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, getPaddingWidthDp(), getPaddingWidthDp());
            y_DividerBuilder2.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, getPaddingWidthDp(), getPaddingWidthDp());
            return y_DividerBuilder2.create();
        } else {
            Y_DividerBuilder y_DividerBuilder3 = new Y_DividerBuilder();
            y_DividerBuilder3.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, getPaddingWidthDp(), getPaddingWidthDp());
            return y_DividerBuilder3.create();
        }
    }
}
