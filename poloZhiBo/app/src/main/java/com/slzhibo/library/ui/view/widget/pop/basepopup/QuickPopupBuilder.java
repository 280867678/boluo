package com.slzhibo.library.ui.view.widget.pop.basepopup;

import android.app.Activity;
import android.app.Dialog;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.OnLifecycleEvent;
import android.content.Context;
import androidx.core.app.Fragment;
import android.view.View;
import com.slzhibo.library.ui.view.widget.pop.widget.QuickPopup;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public class QuickPopupBuilder implements LifecycleObserver {
    private WeakReference<Object> ownerAnchorParent;
    private int width = 0;
    private int height = 0;
    private QuickPopupConfig mConfig = QuickPopupConfig.generateDefault();

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    void onDestroy() {
        this.ownerAnchorParent = null;
    }

    private QuickPopupBuilder(Object obj) {
        this.ownerAnchorParent = new WeakReference<>(obj);
        Activity findActivity = BasePopupHelper.findActivity(obj, false);
        if (findActivity instanceof LifecycleOwner) {
            ((LifecycleOwner) findActivity).getLifecycle().addObserver(this);
        } else if (findActivity != null) {
            findActivity.getWindow().getDecorView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.slzhibo.library.ui.view.widget.pop.basepopup.QuickPopupBuilder.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    view.removeOnAttachStateChangeListener(this);
                    QuickPopupBuilder.this.onDestroy();
                }
            });
        }
    }

    public static QuickPopupBuilder with(Fragment fragment) {
        return new QuickPopupBuilder(fragment);
    }

    public QuickPopupBuilder contentView(int i) {
        this.mConfig.contentViewLayoutid(i);
        return this;
    }

    public QuickPopupBuilder config(QuickPopupConfig quickPopupConfig) {
        if (quickPopupConfig == null) {
            return this;
        }
        QuickPopupConfig quickPopupConfig2 = this.mConfig;
        if (quickPopupConfig != quickPopupConfig2) {
            quickPopupConfig.contentViewLayoutid(quickPopupConfig2.contentViewLayoutid);
        }
        this.mConfig = quickPopupConfig;
        return this;
    }

    public QuickPopup build() {
        WeakReference<Object> weakReference = this.ownerAnchorParent;
        Object obj = weakReference == null ? null : weakReference.get();
        if (obj instanceof Context) {
            return new QuickPopup((Context) obj, this.width, this.height, this.mConfig);
        }
        if (obj instanceof Fragment) {
            return new QuickPopup((Fragment) obj, this.width, this.height, this.mConfig);
        }
        if (obj instanceof Dialog) {
            return new QuickPopup((Dialog) obj, this.width, this.height, this.mConfig);
        }
        throw new NullPointerException("宿主已经被销毁");
    }

    public QuickPopup show(View view) {
        QuickPopup build = build();
        build.showPopupWindow(view);
        return build;
    }
}
