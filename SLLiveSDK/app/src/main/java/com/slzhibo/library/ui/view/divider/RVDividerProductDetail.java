package com.slzhibo.library.ui.view.divider;

import android.content.Context;
//import android.support.annotation.ColorRes;
//import android.support.v4.content.ContextCompat;

import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;

public class RVDividerProductDetail extends Y_DividerItemDecoration {
    private final int colorRes;
    private final Context context;
    private final boolean isHeadView = true;

    public RVDividerProductDetail(Context context2, @ColorRes int i) {
        super(context2);
        this.context = context2;
        this.colorRes = i;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        if (i == 0) {
            Y_DividerBuilder y_DividerBuilder = new Y_DividerBuilder();
            y_DividerBuilder.setRightSideLine(true, ContextCompat.getColor(this.context, R.color.fq_colorWhite), 0.0f, 0.0f, 0.0f);
            y_DividerBuilder.setLeftSideLine(true, ContextCompat.getColor(this.context, R.color.fq_colorWhite), 0.0f, 0.0f, 0.0f);
            y_DividerBuilder.setTopSideLine(true, ContextCompat.getColor(this.context, R.color.fq_colorWhite), 0.0f, 0.0f, 0.0f);
            y_DividerBuilder.setBottomSideLine(false, ContextCompat.getColor(this.context, R.color.fq_colorWhite), 0.0f, 0.0f, 0.0f);
            return y_DividerBuilder.create();
        }
        int i2 = i % 2;
        if (i2 == 0) {
            Y_DividerBuilder y_DividerBuilder2 = new Y_DividerBuilder();
            y_DividerBuilder2.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 5.0f, 0.0f, 0.0f);
            y_DividerBuilder2.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
            y_DividerBuilder2.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
            y_DividerBuilder2.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getTopDp(i), 0.0f, 0.0f);
            return y_DividerBuilder2.create();
        } else if (i2 != 1) {
            return null;
        } else {
            Y_DividerBuilder y_DividerBuilder3 = new Y_DividerBuilder();
            y_DividerBuilder3.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 5.0f, 0.0f, 0.0f);
            y_DividerBuilder3.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
            y_DividerBuilder3.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
            y_DividerBuilder3.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getTopDp(i), 0.0f, 0.0f);
            return y_DividerBuilder3.create();
        }
    }

    private float getTopDp(int i) {
        return this.isHeadView ? (i == 1 || i == 2) ? 10.0f : 0.0f : (i == 0 || i == 1) ? 10.0f : 0.0f;
    }
}
