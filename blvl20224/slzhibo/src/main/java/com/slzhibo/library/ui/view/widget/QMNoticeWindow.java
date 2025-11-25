package com.slzhibo.library.ui.view.widget;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.ui.view.widget.QMNoticeWindow;
import com.slzhibo.library.ui.view.widget.badgeView.QBadgeView;
import com.slzhibo.library.ui.view.widget.marqueenview.MarqueeTextView;
import com.slzhibo.library.ui.view.widget.progress.QMTaskProgressView;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;

/* loaded from: classes2.dex */
public class QMNoticeWindow extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f4941b;

    /* renamed from: c  reason: collision with root package name */
    public MarqueeTextView f4942c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f4943d;

    /* renamed from: e  reason: collision with root package name */
    public QMTaskProgressView f4944e;

    /* renamed from: f  reason: collision with root package name */
    public QBadgeView f4945f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f4946g;

    public QMNoticeWindow(Context context) {
        this(context, null);
    }

    public void a() {
        if (this.f4946g) {
            QBadgeView qBadgeView = this.f4945f;
            if (qBadgeView != null) {
                qBadgeView.d();
            }
            this.f4946g = false;
        }
    }

    public final void b() {
        RelativeLayout.inflate(this.f4941b, R$layout.fq_qm_notice_window, this);
        setBackgroundResource(R$drawable.fq_hj_float_window_bg);
        this.f4942c = (MarqueeTextView) findViewById(R$id.mv_task_name);
        this.f4943d = (ImageView) findViewById(R$id.iv_gift_icon);
        this.f4944e = (QMTaskProgressView) findViewById(R$id.qm_task_progress);
    }

    public void c() {
        MarqueeTextView marqueeTextView = this.f4942c;
        if (marqueeTextView != null) {
            marqueeTextView.d();
        }
    }

    public void d() {
        if (this.f4945f == null) {
            this.f4945f = new QBadgeView(this.f4941b);
            this.f4945f.a(this.f4943d).a(-1).a(1.0f, true).a(true).b(8388661).c(ContextCompat.getColor(this.f4941b, R$color.fq_qm_primary)).a(-1, 1.0f, true);
        }
        this.f4945f.k();
        this.f4946g = true;
    }

    public void setProgressValue(final int i2) {
        this.f4944e.post(new Runnable() { // from class: e.t.a.h.f.k.i
            @Override // java.lang.Runnable
            public final void run() {
                QMNoticeWindow.this.a(i2);
            }
        });
    }

    public QMNoticeWindow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public QMNoticeWindow(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f4941b = context;
        b();
    }

    public void a(QMInteractTaskEntity qMInteractTaskEntity) {
        if (TextUtils.equals("1", qMInteractTaskEntity.taskType)) {
            this.f4944e.setVisibility(0);
            this.f4942c.setVisibility(8);
            this.f4944e.setMaxProgress(NumberUtils.string2int(qMInteractTaskEntity.giftNum));
            this.f4944e.setProgressValue(NumberUtils.string2int(qMInteractTaskEntity.chargeGiftNum));
        } else {
            this.f4944e.setVisibility(8);
            this.f4942c.setVisibility(0);
            this.f4942c.a(qMInteractTaskEntity.taskName);
        }
        GlideUtils.loadImage(this.f4941b, this.f4943d, qMInteractTaskEntity.giftUrl);
    }

    public /* synthetic */ void a(int i2) {
        this.f4944e.setProgressValue(i2);
    }
}
