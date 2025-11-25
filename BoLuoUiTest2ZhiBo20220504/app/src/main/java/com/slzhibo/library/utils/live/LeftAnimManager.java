package com.slzhibo.library.utils.live;

import android.animation.LayoutTransition;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.LinearLayout;

import com.slzhibo.library.model.LeftAnimEntity;
import com.slzhibo.library.ui.view.custom.GuardOpenDanmuView;
import com.slzhibo.library.ui.view.custom.LeftAnimView;
import com.slzhibo.library.ui.view.custom.NobilityEnterDanmuView;
import com.slzhibo.library.ui.view.custom.NobilityOpenDanmuView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;

import java.util.concurrent.ConcurrentLinkedQueue;

import p067e.slzhibo.library.ui.interfaces.OnAnimPlayListener;

/* renamed from: e.t.a.i.k0.i */
/* loaded from: classes2.dex */
public class LeftAnimManager implements OnAnimPlayListener {

    /* renamed from: a */
    public LinearLayout f20205a;

    /* renamed from: d */
    public Context f20208d;

    /* renamed from: b */
    public int f20206b = 2;

    /* renamed from: c */
    public ConcurrentLinkedQueue<LeftAnimEntity> f20207c = new ConcurrentLinkedQueue<>();

    /* renamed from: e */
    public Handler f20209e = new Handler(Looper.getMainLooper());

    public LeftAnimManager(Context context) {
        this.f20208d = context;
    }

    /* renamed from: a */
    public void m1328a(LeftAnimEntity leftAnimEntity) {
        synchronized (LeftAnimManager.class) {
            if (this.f20207c == null) {
                this.f20207c = new ConcurrentLinkedQueue<>();
            }
            if (this.f20207c.size() == 9999) {
                this.f20207c.poll();
            }
            this.f20207c.offer(leftAnimEntity);
        }
        m1326a(new Runnable() { // from class: e.t.a.i.k0.a
            @Override // java.lang.Runnable
            public final void run() {
                LeftAnimManager.this.m1322d();
            }
        });
    }

    /* renamed from: b */
    public final void m1322d() {
        if (m1323c()) {
            LeftAnimEntity poll = this.f20207c.poll();
            int childCount = this.f20205a.getChildCount();
            LeftAnimView leftAnimView = null;
            if (childCount == 0) {
                switch (poll.leftAnimType) {
                    case ConstantUtils.LEFT_ANIM_OPEN_NOBILITY_TYPE /* 2308 */:
                        leftAnimView = new NobilityOpenDanmuView(this.f20208d);
                        break;
                    case ConstantUtils.LEFT_ANIM_OPEN_GUARD_TYPE /* 2309 */:
                        leftAnimView = new GuardOpenDanmuView(this.f20208d);
                        break;
                    case ConstantUtils.LEFT_ANIM_ENTER_NOBILITY_TYPE /* 2310 */:
                        leftAnimView = new NobilityEnterDanmuView(this.f20208d);
                        break;
                }
                leftAnimView.setOnAnimPlayListener(this);
                this.f20205a.addView(leftAnimView);
                leftAnimView.mo16174a(poll);
                return;
            }
            int i = 0;
            if (childCount < this.f20206b) {
                switch (poll.leftAnimType) {
                    case ConstantUtils.LEFT_ANIM_OPEN_NOBILITY_TYPE /* 2308 */:
                        leftAnimView = new NobilityOpenDanmuView(this.f20208d);
                        leftAnimView.setOnAnimPlayListener(this);
                        this.f20205a.addView(leftAnimView);
                        leftAnimView.mo16174a(poll);
                        return;
                    case ConstantUtils.LEFT_ANIM_OPEN_GUARD_TYPE /* 2309 */:
                        leftAnimView = new GuardOpenDanmuView(this.f20208d);
                        leftAnimView.setOnAnimPlayListener(this);
                        this.f20205a.addView(leftAnimView);
                        leftAnimView.mo16174a(poll);
                        return;
                    case ConstantUtils.LEFT_ANIM_ENTER_NOBILITY_TYPE /* 2310 */:
                        while (i < childCount) {
                            LeftAnimView leftAnimView2 = (LeftAnimView) this.f20205a.getChildAt(i);
                            if (leftAnimView2.f6060c != 2310) {
                                i++;
                            } else if (poll.isLocalAnim()) {
                                this.f20205a.removeView(leftAnimView2);
                                NobilityEnterDanmuView nobilityEnterDanmuView = new NobilityEnterDanmuView(this.f20208d);
                                nobilityEnterDanmuView.setOnAnimPlayListener(this);
                                this.f20205a.addView(nobilityEnterDanmuView);
                                nobilityEnterDanmuView.mo16174a(poll);
                                return;
                            } else {
                                this.f20207c.offer(poll);
                                return;
                            }
                        }
                        leftAnimView = new NobilityEnterDanmuView(this.f20208d);
                        leftAnimView.setOnAnimPlayListener(this);
                        this.f20205a.addView(leftAnimView);
                        leftAnimView.mo16174a(poll);
                        return;
                    default:
                        leftAnimView.setOnAnimPlayListener(this);
                        this.f20205a.addView(leftAnimView);
                        leftAnimView.mo16174a(poll);
                        return;
                }
            } else if (poll.isLocalAnim()) {
                switch (poll.leftAnimType) {
                    case ConstantUtils.LEFT_ANIM_OPEN_NOBILITY_TYPE /* 2308 */:
                        leftAnimView = new NobilityOpenDanmuView(this.f20208d);
                        break;
                    case ConstantUtils.LEFT_ANIM_OPEN_GUARD_TYPE /* 2309 */:
                        leftAnimView = new GuardOpenDanmuView(this.f20208d);
                        break;
                    case ConstantUtils.LEFT_ANIM_ENTER_NOBILITY_TYPE /* 2310 */:
                        for (int i2 = 0; i2 < childCount; i2++) {
                            LeftAnimView leftAnimView3 = (LeftAnimView) this.f20205a.getChildAt(i2);
                            if (leftAnimView3.f6060c == 2310) {
                                this.f20205a.removeView(leftAnimView3);
                                NobilityEnterDanmuView nobilityEnterDanmuView2 = new NobilityEnterDanmuView(this.f20208d);
                                nobilityEnterDanmuView2.setOnAnimPlayListener(this);
                                this.f20205a.addView(nobilityEnterDanmuView2);
                                nobilityEnterDanmuView2.mo16174a(poll);
                                return;
                            }
                        }
                        leftAnimView = new NobilityEnterDanmuView(this.f20208d);
                        break;
                }
                this.f20205a.removeViewAt(0);
                leftAnimView.setOnAnimPlayListener(this);
                this.f20205a.addView(leftAnimView);
                leftAnimView.mo16174a(poll);
            } else {
                switch (poll.leftAnimType) {
                    case ConstantUtils.LEFT_ANIM_OPEN_NOBILITY_TYPE /* 2308 */:
                        while (i < childCount) {
                            LeftAnimView leftAnimView4 = (LeftAnimView) this.f20205a.getChildAt(i);
                            if (!leftAnimView4.f6062e.isLocalAnim()) {
                                if (leftAnimView4.f6060c != 2308) {
                                    NobilityOpenDanmuView nobilityOpenDanmuView = new NobilityOpenDanmuView(this.f20208d);
                                    this.f20205a.removeView(leftAnimView4);
                                    nobilityOpenDanmuView.setOnAnimPlayListener(this);
                                    this.f20205a.addView(nobilityOpenDanmuView);
                                    nobilityOpenDanmuView.mo16174a(poll);
                                    return;
                                } else if (poll.nobilityType > leftAnimView4.f6062e.nobilityType) {
                                    NobilityOpenDanmuView nobilityOpenDanmuView2 = new NobilityOpenDanmuView(this.f20208d);
                                    this.f20205a.removeView(leftAnimView4);
                                    nobilityOpenDanmuView2.setOnAnimPlayListener(this);
                                    this.f20205a.addView(nobilityOpenDanmuView2);
                                    nobilityOpenDanmuView2.mo16174a(poll);
                                    return;
                                }
                            }
                            i++;
                        }
                        return;
                    case ConstantUtils.LEFT_ANIM_OPEN_GUARD_TYPE /* 2309 */:
                        while (i < childCount) {
                            LeftAnimView leftAnimView5 = (LeftAnimView) this.f20205a.getChildAt(i);
                            if (!leftAnimView5.f6062e.isLocalAnim()) {
                                int i3 = leftAnimView5.f6060c;
                                if (i3 == 2310) {
                                    GuardOpenDanmuView guardOpenDanmuView = new GuardOpenDanmuView(this.f20208d);
                                    this.f20205a.removeView(leftAnimView5);
                                    guardOpenDanmuView.setOnAnimPlayListener(this);
                                    this.f20205a.addView(guardOpenDanmuView);
                                    guardOpenDanmuView.mo16174a(poll);
                                    return;
                                } else if (i3 == 2309 && NumberUtils.string2int(poll.guardType) > NumberUtils.string2int(leftAnimView5.f6062e.guardType)) {
                                    GuardOpenDanmuView guardOpenDanmuView2 = new GuardOpenDanmuView(this.f20208d);
                                    this.f20205a.removeView(leftAnimView5);
                                    guardOpenDanmuView2.setOnAnimPlayListener(this);
                                    this.f20205a.addView(guardOpenDanmuView2);
                                    guardOpenDanmuView2.mo16174a(poll);
                                    return;
                                }
                            }
                            i++;
                        }
                        return;
                    case ConstantUtils.LEFT_ANIM_ENTER_NOBILITY_TYPE /* 2310 */:
                        while (i < childCount) {
                            LeftAnimView leftAnimView6 = (LeftAnimView) this.f20205a.getChildAt(i);
                            if (leftAnimView6.f6060c != 2310 || leftAnimView6.f6062e.isLocalAnim() || leftAnimView6.f6062e.nobilityType >= poll.nobilityType) {
                                i++;
                            } else {
                                this.f20205a.removeView(leftAnimView6);
                                NobilityEnterDanmuView nobilityEnterDanmuView3 = new NobilityEnterDanmuView(this.f20208d);
                                nobilityEnterDanmuView3.setOnAnimPlayListener(this);
                                this.f20205a.addView(nobilityEnterDanmuView3);
                                nobilityEnterDanmuView3.mo16174a(poll);
                                return;
                            }
                        }
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* renamed from: c */
    public final synchronized boolean m1323c() {
        boolean z;
        if (this.f20207c != null) {
            if (!this.f20207c.isEmpty()) {
                z = true;
            }
        }
        z = false;
        return z;
    }

    @Override // p067e.p304t.p305a.p316h.p325d.OnAnimPlayListener
    public void onStart() {
    }

    /* renamed from: a */
    public LeftAnimManager m1329a(LinearLayout linearLayout) {
        this.f20205a = linearLayout;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setAnimator(0, layoutTransition.getAnimator(0));
        layoutTransition.setAnimator(2, layoutTransition.getAnimator(2));
        layoutTransition.setAnimator(3, layoutTransition.getAnimator(0));
        layoutTransition.setAnimator(1, layoutTransition.getAnimator(3));
        this.f20205a.setLayoutTransition(layoutTransition);
        return this;
    }

    @Override // p067e.p304t.p305a.p316h.p325d.OnAnimPlayListener
    /* renamed from: a */
    public void mo1327a(final LeftAnimView leftAnimView) {
        m1326a(new Runnable() { // from class: e.t.a.i.k0.b
            @Override // java.lang.Runnable
            public final void run() {
                LeftAnimManager.this.m1324b(leftAnimView);
            }
        });
    }

    /* renamed from: a */
    public synchronized void m1330a() {
        if (this.f20205a != null) {
            if (this.f20207c != null) {
                this.f20207c.clear();
            }
            for (int i = 0; i < this.f20205a.getChildCount(); i++) {
                View childAt = this.f20205a.getChildAt(i);
                if (childAt instanceof LeftAnimView) {
                    ((LeftAnimView) childAt).m16457b();
                }
            }
            this.f20205a.removeAllViews();
            if (this.f20209e != null) {
                this.f20209e.removeCallbacksAndMessages(null);
            }
        }
    }

    /* renamed from: a */
    public final void m1326a(Runnable runnable) {
        Handler handler = this.f20209e;
        if (handler != null && runnable != null) {
            handler.post(runnable);
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m1324b(LeftAnimView leftAnimView) {
        this.f20205a.removeView(leftAnimView);
        m1322d();
    }
}
