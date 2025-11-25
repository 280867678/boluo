package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.db.GiftBoxEntity;
import com.slzhibo.library.ui.view.custom.GiftBoxView;
import com.slzhibo.library.ui.view.widget.badgeView.QBadgeView;
import com.slzhibo.library.ui.view.widget.progress.AnimDownloadProgressButton;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.i.h;
import e.t.a.i.i;
import e.t.a.i.v;
import f.a.a0.e;
import f.a.m;
import f.a.r;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class GiftBoxView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f3703b;

    /* renamed from: c  reason: collision with root package name */
    public QBadgeView f3704c;

    /* renamed from: d  reason: collision with root package name */
    public List<GiftBoxEntity> f3705d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f3706e;

    /* renamed from: f  reason: collision with root package name */
    public AnimDownloadProgressButton f3707f;

    /* renamed from: g  reason: collision with root package name */
    public f.a.y.b f3708g;

    /* renamed from: h  reason: collision with root package name */
    public State f3709h;

    /* renamed from: i  reason: collision with root package name */
    public f.a.y.b f3710i;
    public f.a.y.b j;
    public RelativeLayout k;
    public d l;

    /* loaded from: classes2.dex */
    public enum State {
        INIT,
        WAITING,
        OPENING,
        LOADING,
        EXPIRED
    }

    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<Long> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ long f3711b;

        public a(long j) {
            this.f3711b = j;
        }

        /* renamed from: a */
        public void accept(Long l) {
            if (AppUtils.isConsumptionPermissionUser()) {
                GiftBoxView.this.f3706e.setText(i.e(l.longValue()));
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onComplete() {
            GiftBoxView.this.m();
            GiftBoxView.this.a(this.f3711b);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            GiftBoxView.this.f3710i = bVar;
        }
    }

    /* loaded from: classes2.dex */
    public class b extends SimpleRxObserver<Long> {
        public b() {
        }

        /* renamed from: a */
        public void accept(Long l) {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onComplete() {
            GiftBoxEntity giftBoxEntity = (GiftBoxEntity) GiftBoxView.this.f3705d.remove(0);
            GiftBoxView.this.setBadgeCount();
            if (GiftBoxView.this.f3705d.size() == 0) {
                GiftBoxView.this.j();
            } else {
                GiftBoxView.this.k();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            GiftBoxView.this.j = bVar;
        }
    }

    /* loaded from: classes2.dex */
    public static /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3714a = new int[State.values().length];

        static {
            try {
                f3714a[State.INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3714a[State.EXPIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3714a[State.OPENING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3714a[State.LOADING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3714a[State.WAITING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        void a(GiftBoxEntity giftBoxEntity);

        void b(GiftBoxEntity giftBoxEntity);
    }

    public GiftBoxView(Context context) {
        this(context, null);
    }

    public void e() {
        this.k.setVisibility(8);
        this.f3705d.clear();
        this.f3709h = State.INIT;
        c();
        b();
        a();
        d();
    }

    public final void f() {
        v.a().a(this.k, 500, new v.c() { // from class: e.t.a.h.f.a.g
            @Override // e.t.a.i.v.c
            public final void a(Object obj) {
                GiftBoxView.this.a(obj);
            }
        });
    }

    public /* synthetic */ void g() {
        this.f3707f.setVisibility(8);
        this.f3707f.setProgress(0.0f);
        l();
    }

    public void h() {
        e();
    }

    public final void i() {
        this.f3709h = State.LOADING;
        this.k.setVisibility(0);
        this.f3707f.setVisibility(8);
        this.f3707f.setProgress(0.0f);
        l();
    }

    public final void j() {
        this.f3709h = State.INIT;
        a();
        this.k.setVisibility(8);
    }

    public void k() {
        this.f3709h = State.LOADING;
        this.f3703b.setImageResource(R$drawable.fq_imgs_box_close);
        this.f3706e.setVisibility(4);
        this.f3707f.setVisibility(0);
        this.f3707f.setLoadingEndListener(new AnimDownloadProgressButton.d() { // from class: e.t.a.h.f.a.h
            @Override // com.slzhibo.library.ui.view.widget.progress.AnimDownloadProgressButton.d
            public final void a() {
                GiftBoxView.this.g();
            }
        });
        this.f3707f.setProgressText("loading...", 100.0f);
    }

    public void l() {
        if (this.f3705d.size() > 0) {
            GiftBoxEntity giftBoxEntity = this.f3705d.get(0);
            long j = giftBoxEntity.incrementTime;
            long j2 = giftBoxEntity.openTime;
            long j3 = giftBoxEntity.expirationTime;
            if (j < j2) {
                this.f3709h = State.WAITING;
                this.f3703b.setImageResource(R$drawable.fq_imgs_box_close);
                a(j, j2, j3);
                return;
            }
            if (j >= j2) {
                long j4 = j - j2;
                if (j4 < j3) {
                    m();
                    a(j3 - j4);
                    return;
                }
            }
            if (j >= j2 + j3) {
                this.f3709h = State.EXPIRED;
                this.f3703b.setImageResource(R$drawable.fq_imgs_box_open);
                this.f3706e.setVisibility(0);
                this.f3706e.setText(AppUtils.isConsumptionPermissionUser() ? R$string.fq_receive_box : R$string.fq_receive_task_box);
                this.f3705d.remove(0);
                setBadgeCount();
                this.f3707f.setVisibility(8);
                this.f3707f.setProgress(0.0f);
                l();
                return;
            }
            return;
        }
        j();
    }

    public final void m() {
        this.f3709h = State.OPENING;
        this.f3703b.setImageResource(R$drawable.fq_imgs_box_open);
        this.f3706e.setVisibility(0);
        this.f3706e.setText(AppUtils.isConsumptionPermissionUser() ? R$string.fq_receive_box : R$string.fq_receive_task_box);
    }

    public void n() {
        this.f3708g = m.d(1L, TimeUnit.SECONDS).b(f.a.f0.b.b()).a(f.a.f0.b.b()).b(new e() { // from class: e.t.a.h.f.a.d
            @Override // f.a.a0.e
            public final void accept(Object obj) {
                GiftBoxView.this.a((Long) obj);
            }
        });
    }

    public void setBadgeCount() {
        int size = this.f3705d.size();
        if (size == 1) {
            size = 0;
        }
        this.f3704c.d(size);
    }

    public void setOnSendGiftBoxMsgListener(d dVar) {
        this.l = dVar;
    }

    public GiftBoxView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void c() {
        f.a.y.b bVar = this.j;
        if (bVar != null && !bVar.isDisposed()) {
            this.j.dispose();
            this.j = null;
        }
    }

    public void d() {
        AnimDownloadProgressButton animDownloadProgressButton = this.f3707f;
        if (animDownloadProgressButton != null) {
            animDownloadProgressButton.a();
        }
    }

    public GiftBoxView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f3709h = State.INIT;
        a(context);
    }

    public void b() {
        f.a.y.b bVar = this.f3710i;
        if (bVar != null && !bVar.isDisposed()) {
            this.f3710i.dispose();
            this.f3710i = null;
        }
    }

    public final void a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_giftbox_layout, this);
        this.f3703b = (ImageView) findViewById(R$id.iv_box);
        this.k = (RelativeLayout) findViewById(R$id.rl_box_root);
        this.f3706e = (TextView) findViewById(R$id.tv_show_tip);
        this.f3707f = (AnimDownloadProgressButton) findViewById(R$id.fq_loading_btn);
        this.k.setVisibility(8);
        this.f3704c = new QBadgeView(context);
        this.f3704c.a(this.k).a(-1).a(1.0f, true).b(8388661).c(ContextCompat.getColor(getContext(), R$color.fq_colorRed)).b(8.0f, true).a(-1, 1.0f, true);
        this.f3707f.setVisibility(4);
        this.f3705d = new ArrayList();
        f();
    }

    public /* synthetic */ void a(Object obj) {
        int i2;
        d dVar;
        if (AppUtils.isConsumptionPermissionUser(getContext()) && (i2 = c.f3714a[this.f3709h.ordinal()]) != 1 && i2 != 2) {
            if (i2 == 3) {
                c();
                GiftBoxEntity remove = this.f3705d.remove(0);
                h.a(remove);
                d dVar2 = this.l;
                if (dVar2 != null) {
                    dVar2.a(remove);
                }
                if (this.f3705d.size() == 0) {
                    j();
                    return;
                }
                setBadgeCount();
                k();
            } else if ((i2 == 4 || i2 == 5) && (dVar = this.l) != null) {
                dVar.b(this.f3705d.get(0));
            }
        }
    }

    public /* synthetic */ void a(Long l) throws Exception {
        synchronized (GiftBoxView.class) {
            for (int size = this.f3705d.size() - 1; size >= 0; size--) {
                this.f3705d.get(size).incrementTime++;
            }
        }
    }

    public void a() {
        f.a.y.b bVar = this.f3708g;
        if (bVar != null && !bVar.isDisposed()) {
            this.f3708g.dispose();
            this.f3708g = null;
        }
    }

    public void a(List<GiftBoxEntity> list, String str) {
        if (list == null || list.size() == 0) {
            h.c(str);
            this.k.setVisibility(8);
            return;
        }
        this.f3705d.clear();
        List<String> g2 = h.g(str);
        ArrayList arrayList = new ArrayList();
        for (GiftBoxEntity giftBoxEntity : list) {
            if (!g2.contains(giftBoxEntity.giftBoxUniqueCode)) {
                giftBoxEntity.liveId = str;
                giftBoxEntity.userId = UserInfoManager.getInstance().getUserId();
                arrayList.add(giftBoxEntity);
            }
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            GiftBoxEntity giftBoxEntity2 = (GiftBoxEntity) arrayList.get(size);
            if (giftBoxEntity2.openTime == 0 && giftBoxEntity2.expirationTime == 0) {
                arrayList.remove(size);
            }
        }
        if (arrayList.size() == 0) {
            this.k.setVisibility(8);
            return;
        }
        this.f3705d.addAll(arrayList);
        n();
        setBadgeCount();
        this.k.setVisibility(0);
        k();
    }

    public void a(GiftBoxEntity giftBoxEntity) {
        this.f3705d.add(giftBoxEntity);
        setBadgeCount();
        if (this.f3709h == State.INIT) {
            n();
            i();
        }
    }

    public final void a(final long j, final long j2, long j3) {
        this.f3706e.setVisibility(0);
        this.f3706e.setText(AppUtils.isConsumptionPermissionUser() ? i.e(j2 - j) : getContext().getString(R$string.fq_receive_task_box));
        m.d(1L, TimeUnit.SECONDS).d((j2 - j) + 1).c(new f.a.a0.h() { // from class: e.t.a.h.f.a.e
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                Long valueOf;
                valueOf = Long.valueOf(((j2 - j) - 1) - ((Long) obj).longValue());
                return valueOf;
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new a(j3));
    }

    public final void a(final long j) {
        m.d(1L, TimeUnit.SECONDS).d(1 + j).c(new f.a.a0.h() { // from class: e.t.a.h.f.a.f
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                Long valueOf;
                valueOf = Long.valueOf(j - ((Long) obj).longValue());
                return valueOf;
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new b());
    }
}
