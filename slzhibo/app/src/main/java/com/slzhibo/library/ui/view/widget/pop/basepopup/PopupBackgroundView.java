package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUiUtils;
import com.slzhibo.library.ui.view.widget.pop.util.PopupUtils;

/* loaded from: classes11.dex */
class PopupBackgroundView extends View {
    BasePopupHelper mHelper;

    private PopupBackgroundView(Context context) {
        this(context, null);
    }

    private PopupBackgroundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private PopupBackgroundView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public static PopupBackgroundView creaete(Context context, BasePopupHelper basePopupHelper) {
        PopupBackgroundView popupBackgroundView = new PopupBackgroundView(context);
        popupBackgroundView.init(context, basePopupHelper);
        return popupBackgroundView;
    }

    private void init(Context context, BasePopupHelper basePopupHelper) {
        if (PopupUtils.isBackgroundInvalidated(basePopupHelper.getPopupBackground())) {
            setVisibility(8);
            return;
        }
        this.mHelper = basePopupHelper;
        setVisibility(0);
        PopupUiUtils.setBackground(this, basePopupHelper.getPopupBackground());
    }

    public void destroy() {
        this.mHelper = null;
    }

    public void update() {
        BasePopupHelper basePopupHelper = this.mHelper;
        if (basePopupHelper == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(basePopupHelper.getPopupBackground());
        } else {
            setBackgroundDrawable(basePopupHelper.getPopupBackground());
        }
    }
}
