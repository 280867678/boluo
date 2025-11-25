package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;

/* loaded from: classes3.dex */
public class RVDividerLive extends Y_DividerItemDecoration {
    private int colorRes;
    private Context context;
    private boolean isHeadView;
    private boolean isHeadViewWidth;
    private final float widthDp;

    public RVDividerLive(Context context, @ColorRes int i) {
        super(context);
        this.isHeadView = false;
        this.isHeadViewWidth = true;
        this.widthDp = 10.0f;
        this.context = context;
        this.colorRes = i;
    }

    public RVDividerLive(Context context, @ColorRes int i, boolean z, boolean z2) {
        super(context);
        this.isHeadView = false;
        this.isHeadViewWidth = true;
        this.widthDp = 10.0f;
        this.context = context;
        this.colorRes = i;
        this.isHeadView = z;
        this.isHeadViewWidth = z2;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        if (!this.isHeadView) {
            int i2 = i % 2;
            if (i2 == 0) {
                Y_DividerBuilder y_DividerBuilder = new Y_DividerBuilder();
                y_DividerBuilder.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 5.0f, 0.0f, 0.0f);
                y_DividerBuilder.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                y_DividerBuilder.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                y_DividerBuilder.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getTopDp(i), 0.0f, 0.0f);
                return y_DividerBuilder.create();
            } else if (i2 == 1) {
                Y_DividerBuilder y_DividerBuilder2 = new Y_DividerBuilder();
                y_DividerBuilder2.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 5.0f, 0.0f, 0.0f);
                y_DividerBuilder2.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                y_DividerBuilder2.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                y_DividerBuilder2.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getTopDp(i), 0.0f, 0.0f);
                return y_DividerBuilder2.create();
            }
        } else if (i == 0) {
            Y_DividerBuilder y_DividerBuilder3 = new Y_DividerBuilder();
            y_DividerBuilder3.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getHeadViewWidthDp(), 0.0f, 0.0f);
            y_DividerBuilder3.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getHeadViewWidthDp(), 0.0f, 0.0f);
            y_DividerBuilder3.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getHeadViewWidthDp(), 0.0f, 0.0f);
            y_DividerBuilder3.setBottomSideLine(false, ContextCompat.getColor(this.context, this.colorRes), 0.0f, 0.0f, 0.0f);
            return y_DividerBuilder3.create();
        } else {
            int i3 = i % 2;
            if (i3 == 0) {
                Y_DividerBuilder y_DividerBuilder4 = new Y_DividerBuilder();
                y_DividerBuilder4.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 5.0f, 0.0f, 0.0f);
                y_DividerBuilder4.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                y_DividerBuilder4.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                y_DividerBuilder4.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getTopDp(i), 0.0f, 0.0f);
                return y_DividerBuilder4.create();
            } else if (i3 == 1) {
                Y_DividerBuilder y_DividerBuilder5 = new Y_DividerBuilder();
                y_DividerBuilder5.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 5.0f, 0.0f, 0.0f);
                y_DividerBuilder5.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                y_DividerBuilder5.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
                y_DividerBuilder5.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getTopDp(i), 0.0f, 0.0f);
                return y_DividerBuilder5.create();
            }
        }
        return null;
    }

    private float getTopDp(int i) {
        return this.isHeadView ? (i == 1 || i == 2) ? 10.0f : 0.0f : (i == 0 || i == 1) ? 10.0f : 0.0f;
    }

    private float getHeadViewWidthDp() {
        return this.isHeadViewWidth ? 10.0f : 0.0f;
    }
}
