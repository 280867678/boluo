package com.slzhibo.library.ui.view.divider;

import android.content.Context;
import android.support.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.ui.view.divider.decoration.Y_Divider;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerBuilder;
import com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration;

/* loaded from: classes2.dex */
public class RVDividerGiftAdapter extends Y_DividerItemDecoration {
    private int colorRes;
    private Context context;
    private boolean isAllLine;
    private float widthDp;

    public RVDividerGiftAdapter(Context context, @ColorRes int i) {
        this(context, i, false);
    }

    public RVDividerGiftAdapter(Context context, @ColorRes int i, boolean z) {
        super(context);
        this.widthDp = 0.8f;
        this.isAllLine = false;
        this.context = context;
        this.colorRes = i;
        this.isAllLine = z;
    }

    @Override // com.slzhibo.library.ui.view.divider.decoration.Y_DividerItemDecoration
    public Y_Divider getDivider(int i) {
        if (this.isAllLine) {
            if (i != 0 && i != 1 && i != 2 && i != 3) {
                int i2 = i % 4;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            Y_DividerBuilder y_DividerBuilder = new Y_DividerBuilder();
                            y_DividerBuilder.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 0.0f, 0.0f, 0.0f);
                            y_DividerBuilder.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), 0.0f, 0.0f, 0.0f);
                            y_DividerBuilder.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                            return y_DividerBuilder.create();
                        } else if (i2 != 3) {
                            return null;
                        }
                    }
                    Y_DividerBuilder y_DividerBuilder2 = new Y_DividerBuilder();
                    y_DividerBuilder2.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                    y_DividerBuilder2.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                    y_DividerBuilder2.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                    return y_DividerBuilder2.create();
                }
                Y_DividerBuilder y_DividerBuilder3 = new Y_DividerBuilder();
                y_DividerBuilder3.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                y_DividerBuilder3.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                return y_DividerBuilder3.create();
            } else if (i == 0) {
                Y_DividerBuilder y_DividerBuilder4 = new Y_DividerBuilder();
                y_DividerBuilder4.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                y_DividerBuilder4.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                y_DividerBuilder4.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                return y_DividerBuilder4.create();
            } else if (i == 3) {
                Y_DividerBuilder y_DividerBuilder5 = new Y_DividerBuilder();
                y_DividerBuilder5.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                y_DividerBuilder5.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                y_DividerBuilder5.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                y_DividerBuilder5.setRightSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                return y_DividerBuilder5.create();
            } else {
                Y_DividerBuilder y_DividerBuilder6 = new Y_DividerBuilder();
                y_DividerBuilder6.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                y_DividerBuilder6.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                y_DividerBuilder6.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                return y_DividerBuilder6.create();
            }
        } else if (i != 0 && i != 1 && i != 2 && i != 3) {
            int i3 = i % 4;
            if (i3 == 0) {
                Y_DividerBuilder y_DividerBuilder7 = new Y_DividerBuilder();
                y_DividerBuilder7.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                return y_DividerBuilder7.create();
            } else if (i3 != 1 && i3 != 2 && i3 != 3) {
                return null;
            } else {
                Y_DividerBuilder y_DividerBuilder8 = new Y_DividerBuilder();
                y_DividerBuilder8.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                y_DividerBuilder8.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
                return y_DividerBuilder8.create();
            }
        } else if (i == 0) {
            Y_DividerBuilder y_DividerBuilder9 = new Y_DividerBuilder();
            y_DividerBuilder9.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
            y_DividerBuilder9.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
            return y_DividerBuilder9.create();
        } else {
            Y_DividerBuilder y_DividerBuilder10 = new Y_DividerBuilder();
            y_DividerBuilder10.setTopSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
            y_DividerBuilder10.setLeftSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
            y_DividerBuilder10.setBottomSideLine(true, ContextCompat.getColor(this.context, this.colorRes), this.widthDp, 0.0f, 0.0f);
            return y_DividerBuilder10.create();
        }
    }
}
