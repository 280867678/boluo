package com.slzhibo.library.ui.view.divider;

import android.content.Context;
//import android.support.annotation.ColorRes;
//import android.support.v4.content.ContextCompat;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;

import com.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;

public class RVDividerGridItem4 extends Y_DividerItemDecoration {
    private final int colorRes;
    private final Context context;

    private float getHalfWidthDp() {
        return 4.0f;
    }

    private float getTopWidthDp() {
        return 8.0f;
    }

    public RVDividerGridItem4(Context context2, @ColorRes int i) {
        super(context2);
        this.context = context2;
        this.colorRes = i;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        int i2 = i % 4;
        if (i2 == 0) {
            Y_DividerBuilder y_DividerBuilder = new Y_DividerBuilder();
            y_DividerBuilder.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getHalfWidthDp(), 0.0f, 0.0f);
            y_DividerBuilder.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 0.0f, 0.0f, 0.0f);
            y_DividerBuilder.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getTopWidthDp(), 0.0f, 0.0f);
            return y_DividerBuilder.create();
        } else if (i2 == 1) {
            Y_DividerBuilder y_DividerBuilder2 = new Y_DividerBuilder();
            y_DividerBuilder2.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getHalfWidthDp(), 0.0f, 0.0f);
            y_DividerBuilder2.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getHalfWidthDp(), 0.0f, 0.0f);
            y_DividerBuilder2.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getTopWidthDp(), 0.0f, 0.0f);
            return y_DividerBuilder2.create();
        } else if (i2 == 2) {
            Y_DividerBuilder y_DividerBuilder3 = new Y_DividerBuilder();
            y_DividerBuilder3.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getHalfWidthDp(), 0.0f, 0.0f);
            y_DividerBuilder3.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 8.0f, 0.0f, 0.0f);
            y_DividerBuilder3.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getTopWidthDp(), 0.0f, 0.0f);
            return y_DividerBuilder3.create();
        } else if (i2 != 3) {
            return null;
        } else {
            Y_DividerBuilder y_DividerBuilder4 = new Y_DividerBuilder();
            y_DividerBuilder4.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 0.0f, 0.0f, 0.0f);
            y_DividerBuilder4.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 0.0f, 0.0f, 0.0f);
            y_DividerBuilder4.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), getTopWidthDp(), 0.0f, 0.0f);
            return y_DividerBuilder4.create();
        }
    }
}
