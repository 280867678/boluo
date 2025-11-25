package com.slzhibo.library.ui.view.divider;

import android.content.Context;
//import android.support.annotation.ColorRes;
//import android.support.v4.content.ContextCompat;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;

import com.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;

public class RVDividerRecommendSearchGrid extends Y_DividerItemDecoration {
    private final int colorRes;
    private final Context context;

    public RVDividerRecommendSearchGrid(Context context2, @ColorRes int i) {
        super(context2);
        this.context = context2;
        this.colorRes = i;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        int i2 = i % 3;
        if (i2 == 0) {
            Y_DividerBuilder y_DividerBuilder = new Y_DividerBuilder();
            y_DividerBuilder.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
            y_DividerBuilder.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
            return y_DividerBuilder.create();
        } else if (i2 == 1) {
            Y_DividerBuilder y_DividerBuilder2 = new Y_DividerBuilder();
            y_DividerBuilder2.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
            y_DividerBuilder2.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
            return y_DividerBuilder2.create();
        } else if (i2 != 2) {
            return null;
        } else {
            Y_DividerBuilder y_DividerBuilder3 = new Y_DividerBuilder();
            y_DividerBuilder3.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 10.0f, 0.0f, 0.0f);
            return y_DividerBuilder3.create();
        }
    }
}
