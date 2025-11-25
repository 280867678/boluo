package com.slzhibo.library.ui.view.custom;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.support.v4.widget.NestedScrollView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView;
import com.slzhibo.library.ui.view.custom.TaskBoxView;
import com.slzhibo.library.ui.view.widget.BannerWebView;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.ui.view.widget.bgabanner.BGAViewPager;
import com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import e.b.a.b.m;
import io.agora.rtc.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class LiveAdBannerBottomView extends LinearLayout {
    public ObjectAnimator A;

    /* renamed from: b  reason: collision with root package name */
    public Context f3779b;

    /* renamed from: c  reason: collision with root package name */
    public BGABanner f3780c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f3781d;

    /* renamed from: e  reason: collision with root package name */
    public ImageView f3782e;

    /* renamed from: f  reason: collision with root package name */
    public ImageView f3783f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f3784g;

    /* renamed from: h  reason: collision with root package name */
    public NestedScrollView f3785h;

    /* renamed from: i  reason: collision with root package name */
    public TaskBoxView f3786i;
    public RelativeLayout j;
    public BGAViewPager k;
    public View l;
    public View m;
    public ImageView n;
    public ImageView o;
    public RelativeLayout p;
    public View q;
    public LinearLayout r;
    public YYLinkSmallWindow s;
    public HJProductWindowView t;
    public e.t.a.h.d.g u;
    public TopBannerUtils v;
    public List<QMInteractTaskEntity> w = new ArrayList();
    public YYLinkApplyEntity x = null;
    public HJProductEntity y = null;
    public int z = 33;

    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f3787b;

        public a(boolean z) {
            this.f3787b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup.LayoutParams layoutParams = LiveAdBannerBottomView.this.f3785h.getLayoutParams();
            if (this.f3787b) {
                layoutParams.height = e.b.a.b.d.a(130.0f);
            } else {
                layoutParams.height = e.b.a.b.d.a(115.0f);
            }
            LiveAdBannerBottomView.this.f3785h.setLayoutParams(layoutParams);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LiveAdBannerBottomView.this.u != null) {
                LiveAdBannerBottomView.this.u.a(LiveAdBannerBottomView.this.x);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LiveAdBannerBottomView.this.u != null) {
                LiveAdBannerBottomView.this.u.a(true, LiveAdBannerBottomView.this.y);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d implements OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LiveAdBannerBottomView.this.t.setVisibility(8);
        }
    }

    /* loaded from: classes2.dex */
    public class e implements OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LiveAdBannerBottomView.this.l.setVisibility(8);
            LiveAdBannerBottomView.this.u();
        }
    }

    /* loaded from: classes2.dex */
    public class f implements OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LiveAdBannerBottomView.this.u != null) {
                LiveAdBannerBottomView.this.u.a(false, LiveAdBannerBottomView.this.y);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class g implements NestedScrollView.OnScrollChangeListener {
        public g() {
        }

        @Override // android.support.v4.widget.NestedScrollView.OnScrollChangeListener
        public void onScrollChange(NestedScrollView nestedScrollView, int i2, int i3, int i4, int i5) {
            if (i3 == 0) {
                LiveAdBannerBottomView.this.n.setImageResource(R$drawable.fq_icon_arrow_up_white);
                LiveAdBannerBottomView.this.z = 33;
            } else if (i3 == nestedScrollView.getChildAt(0).getMeasuredHeight() - nestedScrollView.getMeasuredHeight()) {
                LiveAdBannerBottomView.this.n.setImageResource(R$drawable.fq_icon_arrow_down_white);
                LiveAdBannerBottomView.this.z = Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED;
            } else {
                LiveAdBannerBottomView.this.n.setImageResource(R$drawable.fq_icon_arrow_up_white);
                LiveAdBannerBottomView.this.z = 33;
            }
        }
    }

    /* loaded from: classes2.dex */
    public class h implements OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LiveAdBannerBottomView.this.z == 33) {
                LiveAdBannerBottomView.this.f3785h.fullScroll(Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED);
            } else {
                LiveAdBannerBottomView.this.f3785h.fullScroll(33);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class i implements OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LiveAdBannerBottomView.this.q.setVisibility(8);
            LiveAdBannerBottomView.this.u();
        }
    }

    /* loaded from: classes2.dex */
    public class j implements OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (LiveAdBannerBottomView.this.u != null) {
                LiveAdBannerBottomView.this.u.a();
            }
        }
    }

    public LiveAdBannerBottomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3779b = context;
        g();
        f();
    }

    private void setChargeProgress(int i2) {
        this.v.a(i2);
    }

    public QMInteractTaskEntity getCurTaskEntity() {
        return this.v.b();
    }

    public int getTaskListSize() {
        return this.w.size();
    }

    public void k() {
        BGABanner bGABanner = this.f3780c;
        if (bGABanner != null) {
            bGABanner.c();
        }
    }

    public void l() {
        this.v.h();
    }

    public void m() {
        c();
        setTaskBoxVisibility(8);
        q();
        o();
        this.l.setVisibility(8);
        this.t.setVisibility(8);
        this.q.setVisibility(8);
        ObjectAnimator objectAnimator = this.A;
        if (objectAnimator != null) {
            e.t.a.i.f.a(objectAnimator, this.q);
            this.A = null;
        }
    }

    public void n() {
        this.v.j();
    }

    public void o() {
        b();
    }

    public void p() {
        TaskBoxView taskBoxView = this.f3786i;
        if (taskBoxView != null) {
            taskBoxView.d();
        }
    }

    public void q() {
        TaskBoxView taskBoxView = this.f3786i;
        if (taskBoxView != null) {
            taskBoxView.e();
        }
        e.t.a.h.f.j.a.e().a();
    }

    public void r() {
        this.v.m();
    }

    public void s() {
        this.s.b();
    }

    public void setOnAdBannerClickListener(e.t.a.h.d.g gVar) {
        this.u = gVar;
    }

    public void setOnInteractWindowClickListener(TopBannerUtils.d dVar) {
        this.v.a(dVar);
    }

    public void setOnRefreshTaskListener(TaskBoxView.b bVar) {
        TaskBoxView taskBoxView = this.f3786i;
        if (taskBoxView != null) {
            taskBoxView.setOnRefreshTaskListener(bVar);
        }
    }

    public void setTaskBoxVisibility(int i2) {
        TaskBoxView taskBoxView = this.f3786i;
        if (taskBoxView != null) {
            taskBoxView.setVisibility(i2);
            u();
        }
    }

    public void t() {
        this.s.c();
    }

    public final void u() {
        ArrayList<Boolean> arrayList = new ArrayList();
        arrayList.add(Boolean.valueOf(a(this.l)));
        arrayList.add(Boolean.valueOf(a(this.j)));
        arrayList.add(Boolean.valueOf(a(this.f3786i)));
        arrayList.add(Boolean.valueOf(a(this.q)));
        int i2 = 0;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        for (Boolean bool : arrayList) {
            if (bool.booleanValue()) {
                atomicInteger.incrementAndGet();
            }
        }
        boolean z = atomicInteger.get() >= 3;
        View view = this.m;
        if (!z) {
            i2 = 8;
        }
        view.setVisibility(i2);
        this.f3785h.post(new a(z));
    }

    public /* synthetic */ void b(View view) {
        this.r.setVisibility(8);
    }

    public /* synthetic */ void c(View view) {
        m.a().b(ConstantUtils.IS_CLOSE_QM_WINDOW, true);
        b();
    }

    public final void d(boolean z) {
        int i2 = 0;
        this.j.setVisibility(0);
        ImageView imageView = this.f3781d;
        if (z) {
            i2 = 4;
        }
        imageView.setVisibility(i2);
        u();
    }

    public void e() {
        this.v.d();
    }

    public final void f() {
        this.f3782e.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveAdBannerBottomView.this.b(view);
            }
        });
        this.f3781d.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveAdBannerBottomView.this.c(view);
            }
        });
        this.s.setOnClickListener(new b());
        this.t.setOnClickListener(new c());
        this.t.setProductWindowCloseListener(new d());
        this.f3783f.setOnClickListener(new e());
        this.l.setOnClickListener(new f());
        this.f3785h.setOnScrollChangeListener(new g());
        this.m.setOnClickListener(new h());
        this.f3784g.setOnClickListener(new i());
        this.q.setOnClickListener(new j());
    }

    public final void g() {
        setOrientation(1);
        LinearLayout.inflate(this.f3779b, R$layout.fq_layout_live_banner_bottom_view, this);
        this.f3780c = (BGABanner) findViewById(R$id.banner_bottom);
        this.f3782e = (ImageView) findViewById(R$id.iv_banner_close);
        this.f3783f = (ImageView) findViewById(R$id.iv_product_close);
        this.r = (LinearLayout) findViewById(R$id.rl_banner_bottom_bg);
        this.f3786i = (TaskBoxView) findViewById(R$id.task_view);
        this.j = (RelativeLayout) findViewById(R$id.rl_banner_top_bg);
        this.f3781d = (ImageView) findViewById(R$id.iv_banner_top_close);
        this.k = (BGAViewPager) findViewById(R$id.vp_top);
        this.s = (YYLinkSmallWindow) findViewById(R$id.yy_link_small_window);
        this.t = (HJProductWindowView) findViewById(R$id.hj_product_window);
        this.l = findViewById(R$id.rl_product_bg);
        this.f3785h = (NestedScrollView) findViewById(R$id.sv_scroll_view);
        this.m = findViewById(R$id.rl_arrow_bg);
        this.n = (ImageView) findViewById(R$id.iv_sv_arrow);
        this.o = (ImageView) findViewById(R$id.iv_banner_arrow);
        this.p = (RelativeLayout) findViewById(R$id.rl_bottom_window_bg);
        this.f3784g = (ImageView) findViewById(R$id.iv_bluetooth_close);
        this.q = findViewById(R$id.rl_bluetooth_bg);
        this.v = new TopBannerUtils(this.k, this.f3779b);
        a(1);
    }

    public boolean h() {
        List<QMInteractTaskEntity> list = this.w;
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (QMInteractTaskEntity qMInteractTaskEntity : this.w) {
            if (TextUtils.equals(qMInteractTaskEntity.putUserId, UserInfoManager.getInstance().getUserId())) {
                return true;
            }
        }
        return false;
    }

    public void i() {
        this.v.g();
        if (this.v.f()) {
            b();
        }
    }

    public final void j() {
        this.v.k();
        if (this.v.f()) {
            b();
        }
    }

    public void a(YYLinkApplyEntity yYLinkApplyEntity, String str) {
        this.x = yYLinkApplyEntity;
        a(yYLinkApplyEntity.userAvatar, yYLinkApplyEntity.userName, yYLinkApplyEntity.isMuteStatus(), str);
    }

    public void b(boolean z) {
        this.s.a(z);
        if (z) {
            t();
        }
    }

    public void c() {
        this.x = null;
        t();
        this.s.setVisibility(8);
        this.r.setVisibility(0);
    }

    public void a(String str, String str2, boolean z, String str3) {
        a(2);
        this.s.a(str, str2, str3);
        b(z);
    }

    public void b(String str) {
        YYLinkApplyEntity yYLinkApplyEntity = this.x;
        if (yYLinkApplyEntity != null) {
            yYLinkApplyEntity.isQuiet = str;
            b(TextUtils.equals(str, "1"));
        }
    }

    public boolean d() {
        return this.v.c();
    }

    public void a(boolean z, String str, long j2) {
        if (!m.a().a(ConstantUtils.IS_CLOSE_QM_WINDOW)) {
            d(z);
            this.v.a(z, str, j2);
        }
    }

    public final void b() {
        this.j.setVisibility(8);
        this.f3781d.setVisibility(8);
        this.v.i();
        this.w.clear();
        u();
    }

    public final QMInteractTaskEntity c(SocketMessageEvent.ResultData resultData) {
        QMInteractTaskEntity qMInteractTaskEntity = new QMInteractTaskEntity();
        String str = resultData.taskId;
        qMInteractTaskEntity.id = str;
        qMInteractTaskEntity.taskId = str;
        qMInteractTaskEntity.taskType = resultData.taskType;
        qMInteractTaskEntity.taskName = resultData.taskName;
        qMInteractTaskEntity.putName = resultData.putName;
        qMInteractTaskEntity.giftMarkId = resultData.giftMarkId;
        qMInteractTaskEntity.giftNum = resultData.giftNum;
        qMInteractTaskEntity.chargeGiftNum = resultData.chargeGiftNum;
        qMInteractTaskEntity.giftUrl = resultData.giftUrl;
        qMInteractTaskEntity.putUserId = resultData.putUserId;
        qMInteractTaskEntity.createTime = resultData.createTime;
        return qMInteractTaskEntity;
    }

    public void a(final String str, final String str2, List<BannerEntity> list) {
        if (this.f3780c != null) {
            List<BannerEntity> imgBannerItem = AppUtils.getImgBannerItem(list);
            if (imgBannerItem == null || imgBannerItem.isEmpty()) {
                this.r.setVisibility(8);
                return;
            }
            int i2 = 4;
            boolean z = false;
            this.o.setVisibility(imgBannerItem.size() > 1 ? 0 : 4);
            ImageView imageView = this.f3782e;
            if (b(list)) {
                i2 = 0;
            }
            imageView.setVisibility(i2);
            this.f3780c.setAdapter(new BGABanner.b() { // from class: e.t.a.h.f.a.j
                @Override // com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.b
                public final void a(BGABanner bGABanner, View view, Object obj, int i3) {
                    LiveAdBannerBottomView.this.a(str, str2, bGABanner, view, (BannerEntity) obj, i3);
                }
            });
            BGABanner bGABanner = this.f3780c;
            if (imgBannerItem.size() > 1) {
                z = true;
            }
            bGABanner.setAutoPlayAble(z);
            this.f3780c.setDataWithWebView(a(imgBannerItem), imgBannerItem);
            this.f3780c.setDelegate(new BGABanner.d() { // from class: e.t.a.h.f.a.k
                @Override // com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.d
                public final void a(BGABanner bGABanner2, View view, Object obj, int i3) {
                    LiveAdBannerBottomView.this.a(bGABanner2, view, (BannerEntity) obj, i3);
                }
            });
        }
    }

    public final boolean b(List<BannerEntity> list) {
        boolean z = true;
        for (BannerEntity bannerEntity : list) {
            if (bannerEntity.isAllowClose()) {
                z = false;
            }
        }
        return z;
    }

    public void b(SocketMessageEvent.ResultData resultData) {
        List<QMInteractTaskEntity> list = resultData.intimateTaskChargeList;
        synchronized (LiveAdBannerBottomView.class) {
            for (QMInteractTaskEntity qMInteractTaskEntity : this.w) {
                for (QMInteractTaskEntity qMInteractTaskEntity2 : list) {
                    if (TextUtils.equals(qMInteractTaskEntity.taskId, qMInteractTaskEntity2.taskId)) {
                        qMInteractTaskEntity.giftMarkId = qMInteractTaskEntity2.giftMarkId;
                        qMInteractTaskEntity.giftNum = qMInteractTaskEntity2.giftNum;
                        qMInteractTaskEntity.chargeGiftNum = qMInteractTaskEntity2.chargeGiftNum;
                    }
                }
            }
        }
        QMInteractTaskEntity curTaskEntity = getCurTaskEntity();
        if (curTaskEntity != null) {
            for (QMInteractTaskEntity qMInteractTaskEntity3 : list) {
                if (TextUtils.equals(qMInteractTaskEntity3.taskId, curTaskEntity.taskId)) {
                    setChargeProgress(NumberUtils.string2int(qMInteractTaskEntity3.chargeGiftNum));
                }
            }
        }
    }

    public void c(boolean z) {
        if (z) {
            this.A = e.t.a.i.f.a(this.q, 10.0f, 1200L);
            this.q.setVisibility(0);
            ObjectAnimator objectAnimator = this.A;
            if (objectAnimator != null) {
                objectAnimator.start();
            }
        } else {
            e.t.a.i.f.a(this.A, this.q);
            this.q.setVisibility(8);
        }
        u();
    }

    public /* synthetic */ void a(String str, String str2, BGABanner bGABanner, View view, BannerEntity bannerEntity, int i2) {
        if (view instanceof ImageView) {
            a(bannerEntity.img, (ImageView) view);
        }
        if (view instanceof BannerWebView) {
            BannerWebView bannerWebView = (BannerWebView) view;
            if (!bannerWebView.b()) {
                bannerWebView.a(a(bannerEntity.img, str, str2));
            }
        }
    }

    public /* synthetic */ void a(BGABanner bGABanner, View view, BannerEntity bannerEntity, int i2) {
        a(bannerEntity);
    }

    public final List<View> a(List<BannerEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (BannerEntity bannerEntity : list) {
            if (bannerEntity.isWebH5View()) {
                arrayList.add(new BannerWebView(getContext()));
            } else {
                ImageView imageView = new ImageView(getContext());
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                arrayList.add(imageView);
            }
        }
        return arrayList;
    }

    public final void a(BannerEntity bannerEntity) {
        AppUtils.onAdvChannelHitsListener(this.f3779b, bannerEntity.id, "2");
        e.t.a.h.d.g gVar = this.u;
        if (gVar != null) {
            gVar.a(bannerEntity);
        }
    }

    public final void a(String str, ImageView imageView) {
        GlideUtils.loadAdBannerImageForRoundView(this.f3779b, imageView, str, R$drawable.fq_shape_default_banner_cover_bg);
    }

    public final String a(String str, String str2, String str3) {
        return str + "?appId=" + str2 + "&openId=" + str3;
    }

    public void a(boolean z) {
        TaskBoxView taskBoxView = this.f3786i;
        if (taskBoxView != null) {
            taskBoxView.a(z);
        }
    }

    public void a() {
        TaskBoxView taskBoxView = this.f3786i;
        if (taskBoxView != null) {
            taskBoxView.a();
        }
    }

    public void a(boolean z, List<QMInteractTaskEntity> list) {
        this.w.clear();
        this.w.addAll(list);
        a(z, true, this.w.get(0));
        if (this.w.size() > 1) {
            for (QMInteractTaskEntity qMInteractTaskEntity : this.w) {
                if (!TextUtils.equals(qMInteractTaskEntity.putUserId, UserInfoManager.getInstance().getUserId())) {
                    r();
                    return;
                }
            }
        }
    }

    public void a(boolean z, SocketMessageEvent.ResultData resultData) {
        QMInteractTaskEntity c2 = c(resultData);
        if (resultData.isDisPlayWindow()) {
            if (a(c2)) {
                this.w.add(c2);
            }
            if (!d()) {
                a(z, true, this.w.get(0));
                return;
            }
            return;
        }
        a(c2.taskId);
        a(z, false, c2);
    }

    public void a(boolean z, boolean z2, QMInteractTaskEntity qMInteractTaskEntity) {
        if (!z2) {
            QMInteractTaskEntity curTaskEntity = getCurTaskEntity();
            if (curTaskEntity != null && TextUtils.equals(qMInteractTaskEntity.taskId, curTaskEntity.taskId)) {
                if (this.w.isEmpty()) {
                    j();
                } else {
                    a(z, this.w.get(0));
                }
            }
        } else {
            a(z, qMInteractTaskEntity);
        }
    }

    public void a(SocketMessageEvent.ResultData resultData) {
        synchronized (LiveAdBannerBottomView.class) {
            for (QMInteractTaskEntity qMInteractTaskEntity : this.w) {
                if (TextUtils.equals(resultData.taskId, qMInteractTaskEntity.taskId)) {
                    qMInteractTaskEntity.chargeGiftNum = qMInteractTaskEntity.giftNum;
                }
            }
        }
        QMInteractTaskEntity curTaskEntity = getCurTaskEntity();
        if (curTaskEntity != null && TextUtils.equals(resultData.taskId, curTaskEntity.taskId)) {
            setChargeProgress(NumberUtils.string2int(curTaskEntity.giftNum));
        }
    }

    public final void a(String str) {
        synchronized (LiveAdBannerBottomView.class) {
            Iterator<QMInteractTaskEntity> it = this.w.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                QMInteractTaskEntity next = it.next();
                if (TextUtils.equals(str, next.taskId)) {
                    this.w.remove(next);
                    break;
                }
            }
        }
    }

    public final void a(boolean z, QMInteractTaskEntity qMInteractTaskEntity) {
        if (!m.a().a(ConstantUtils.IS_CLOSE_QM_WINDOW)) {
            d(z);
            this.v.a(qMInteractTaskEntity);
        }
    }

    public final boolean a(QMInteractTaskEntity qMInteractTaskEntity) {
        for (QMInteractTaskEntity qMInteractTaskEntity2 : this.w) {
            if (TextUtils.equals(qMInteractTaskEntity.taskId, qMInteractTaskEntity2.taskId)) {
                return false;
            }
        }
        return true;
    }

    public final boolean a(View view) {
        return view.getVisibility() == 0;
    }

    public final void a(int i2) {
        if (i2 == 1) {
            this.r.setVisibility(0);
            this.s.setVisibility(8);
        } else if (i2 == 2) {
            this.r.setVisibility(8);
            this.s.setVisibility(0);
            this.p.bringChildToFront(this.s);
        } else if (i2 == 3) {
            this.t.setVisibility(0);
            this.p.bringChildToFront(this.t);
        }
    }

    public void a(boolean z, HJProductEntity hJProductEntity) {
        if (hJProductEntity != null) {
            a(z, !TextUtils.isEmpty(hJProductEntity.shelfId));
            a(hJProductEntity);
        }
    }

    public void a(boolean z, boolean z2) {
        int i2 = 8;
        if (z2) {
            ImageView imageView = this.f3783f;
            if (!z) {
                i2 = 0;
            }
            imageView.setVisibility(i2);
            this.l.setVisibility(0);
        } else {
            this.f3783f.setVisibility(8);
            this.l.setVisibility(8);
        }
        u();
    }

    public void a(HJProductEntity hJProductEntity) {
        if (hJProductEntity == null) {
            this.t.setVisibility(8);
            return;
        }
        this.y = hJProductEntity;
        if (hJProductEntity.isHotFlag()) {
            a(3);
            this.t.a(hJProductEntity);
        }
    }
}
