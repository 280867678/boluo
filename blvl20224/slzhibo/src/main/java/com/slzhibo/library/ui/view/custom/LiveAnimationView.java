package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.CarDownloadEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.LeftAnimEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.ui.view.custom.LiveAnimationView;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.ui.view.widget.svga.SVGAVideoEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import e.t.a.f.k;
import e.t.a.f.n;
import e.t.a.h.d.q.j;
import e.t.a.h.f.d.c;
import f.a.m;
import f.a.r;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;

/* loaded from: classes2.dex */
public class LiveAnimationView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f3806b;

    /* renamed from: c  reason: collision with root package name */
    public e.t.a.i.k0.i f3807c;

    /* renamed from: d  reason: collision with root package name */
    public e.t.a.h.f.d.c f3808d;

    /* renamed from: e  reason: collision with root package name */
    public SVGAImageView f3809e;

    /* renamed from: f  reason: collision with root package name */
    public SVGAImageView f3810f;

    /* renamed from: g  reason: collision with root package name */
    public SVGAImageView f3811g;

    /* renamed from: h  reason: collision with root package name */
    public SVGAParser f3812h;

    /* renamed from: i  reason: collision with root package name */
    public j f3813i;
    public j j;
    public j k;
    public i l;
    public f.a.y.b m;
    public f.a.y.b n;

    /* loaded from: classes2.dex */
    public class a implements c.b {
        public a() {
        }

        @Override // e.t.a.h.f.d.c.b
        public void a(e.t.a.h.f.d.d dVar) {
            if (LiveAnimationView.this.l != null) {
                LiveAnimationView.this.l.a(dVar);
            }
        }

        @Override // e.t.a.h.f.d.c.b
        public void b(e.t.a.h.f.d.d dVar) {
            if (LiveAnimationView.this.l != null) {
                LiveAnimationView.this.l.b(dVar);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements r<InputStream> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ GiftItemEntity f3815b;

        /* loaded from: classes2.dex */
        public class a implements SVGAParser.c {
            public a() {
            }

            @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
            public void a() {
                b bVar = b.this;
                LiveAnimationView.this.c(bVar.f3815b);
            }

            @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
            public void a(SVGAVideoEntity sVGAVideoEntity) {
                LiveAnimationView.this.f3809e.setVisibility(0);
                LiveAnimationView.this.f3809e.setVideoItem(sVGAVideoEntity);
                LiveAnimationView.this.f3809e.e();
            }
        }

        public b(GiftItemEntity giftItemEntity) {
            this.f3815b = giftItemEntity;
        }

        /* renamed from: a */
        public void onNext(InputStream inputStream) {
            if (inputStream == null) {
                LiveAnimationView liveAnimationView = LiveAnimationView.this;
                liveAnimationView.a(liveAnimationView.f3813i);
                return;
            }
            if (LiveAnimationView.this.f3812h == null) {
                LiveAnimationView liveAnimationView2 = LiveAnimationView.this;
                liveAnimationView2.f3812h = new SVGAParser(liveAnimationView2.f3806b);
            }
            LiveAnimationView.this.f3812h.a(inputStream, this.f3815b.giftDirPath, new a(), true);
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            LiveAnimationView.this.c(this.f3815b);
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            LiveAnimationView.this.m = bVar;
        }
    }

    /* loaded from: classes2.dex */
    public class d implements r<InputStream> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f3819b;

        /* loaded from: classes2.dex */
        public class a implements SVGAParser.c {
            public a() {
            }

            @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
            public void a() {
                LiveAnimationView liveAnimationView = LiveAnimationView.this;
                liveAnimationView.a(liveAnimationView.j);
            }

            @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
            public void a(SVGAVideoEntity sVGAVideoEntity) {
                LiveAnimationView.this.f3811g.setVisibility(0);
                LiveAnimationView.this.f3811g.setVideoItem(sVGAVideoEntity);
                LiveAnimationView.this.f3811g.e();
            }
        }

        public d(String str) {
            this.f3819b = str;
        }

        /* renamed from: a */
        public void onNext(InputStream inputStream) {
            if (inputStream == null) {
                LiveAnimationView liveAnimationView = LiveAnimationView.this;
                liveAnimationView.a(liveAnimationView.j);
                return;
            }
            if (LiveAnimationView.this.f3812h == null) {
                LiveAnimationView liveAnimationView2 = LiveAnimationView.this;
                liveAnimationView2.f3812h = new SVGAParser(liveAnimationView2.f3806b);
            }
            LiveAnimationView.this.f3812h.a(inputStream, this.f3819b, new a(), true);
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            LiveAnimationView liveAnimationView = LiveAnimationView.this;
            liveAnimationView.a(liveAnimationView.j);
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            LiveAnimationView.this.n = bVar;
        }
    }

    /* loaded from: classes2.dex */
    public class h implements r<InputStream> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f3828b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f3829c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ int f3830d;

        /* loaded from: classes2.dex */
        public class a implements SVGAParser.c {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ e.t.a.h.f.k.b0.e f3832a;

            public a(e.t.a.h.f.k.b0.e eVar) {
                this.f3832a = eVar;
            }

            @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
            public void a() {
                LiveAnimationView liveAnimationView = LiveAnimationView.this;
                liveAnimationView.a(liveAnimationView.f3813i);
            }

            @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
            public void a(SVGAVideoEntity sVGAVideoEntity) {
                LiveAnimationView.this.f3809e.setVisibility(0);
                LiveAnimationView.this.f3809e.setVideoItem(sVGAVideoEntity, this.f3832a);
                LiveAnimationView.this.f3809e.e();
            }
        }

        public h(String str, String str2, int i2) {
            this.f3828b = str;
            this.f3829c = str2;
            this.f3830d = i2;
        }

        /* renamed from: a */
        public void onNext(InputStream inputStream) {
            if (inputStream == null) {
                LiveAnimationView liveAnimationView = LiveAnimationView.this;
                liveAnimationView.a(liveAnimationView.f3813i);
                return;
            }
            e.t.a.h.f.k.b0.e nobilitySVGADynamicEntity = GlideUtils.getNobilitySVGADynamicEntity(LiveAnimationView.this.f3806b, this.f3828b, this.f3829c, this.f3830d);
            if (LiveAnimationView.this.f3812h == null) {
                LiveAnimationView liveAnimationView2 = LiveAnimationView.this;
                liveAnimationView2.f3812h = new SVGAParser(liveAnimationView2.f3806b);
            }
            LiveAnimationView.this.f3812h.a(inputStream, String.valueOf(this.f3830d), new a(nobilitySVGADynamicEntity), true);
        }

        @Override // f.a.r
        public void onComplete() {
        }

        @Override // f.a.r
        public void onError(Throwable th) {
            LiveAnimationView liveAnimationView = LiveAnimationView.this;
            liveAnimationView.a(liveAnimationView.f3813i);
        }

        @Override // f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            LiveAnimationView.this.m = bVar;
        }
    }

    /* loaded from: classes2.dex */
    public interface i {
        void a(e.t.a.h.f.d.d dVar);

        void b(e.t.a.h.f.d.d dVar);
    }

    public LiveAnimationView(Context context) {
        super(context);
        a(context);
    }

    public void setAnimationCallback(j jVar, j jVar2, i iVar, j jVar3) {
        this.f3813i = jVar;
        this.k = jVar2;
        this.l = iVar;
        this.j = jVar3;
        c();
    }

    public void setGiftAnimViewVisibility(int i2) {
        this.f3809e.setVisibility(i2);
    }

    public void setGuardEnterAnimViewVisibility(int i2) {
        this.f3810f.setVisibility(i2);
    }

    public final void c() {
        j jVar = this.f3813i;
        if (jVar != null) {
            this.f3809e.setCallback(jVar);
        }
        j jVar2 = this.k;
        if (jVar2 != null) {
            this.f3810f.setCallback(jVar2);
        }
        j jVar3 = this.j;
        if (jVar3 != null) {
            this.f3811g.setCallback(jVar3);
        }
    }

    public boolean d() {
        return this.f3809e.c();
    }

    public void e() {
        e.t.a.h.f.d.c cVar = this.f3808d;
        if (cVar != null) {
            cVar.a();
        }
        e.t.a.i.k0.i iVar = this.f3807c;
        if (iVar != null) {
            iVar.a();
        }
        SVGAImageView sVGAImageView = this.f3809e;
        if (sVGAImageView != null) {
            sVGAImageView.setVisibility(4);
            this.f3809e.a(true);
            this.f3809e.clearAnimation();
        }
        SVGAImageView sVGAImageView2 = this.f3810f;
        if (sVGAImageView2 != null) {
            sVGAImageView2.setVisibility(4);
            this.f3810f.a(true);
            this.f3810f.clearAnimation();
        }
        SVGAImageView sVGAImageView3 = this.f3811g;
        if (sVGAImageView3 != null) {
            sVGAImageView3.setVisibility(4);
            this.f3811g.a(true);
            this.f3811g.clearAnimation();
        }
        f.a.y.b bVar = this.m;
        if (bVar != null && !bVar.isDisposed()) {
            this.m.dispose();
            this.m = null;
        }
        f.a.y.b bVar2 = this.n;
        if (bVar2 != null && !bVar2.isDisposed()) {
            this.n.dispose();
            this.n = null;
        }
        if (this.f3812h != null) {
            this.f3812h = null;
        }
    }

    public void f() {
        this.f3809e.a(true);
    }

    /* loaded from: classes2.dex */
    public class c implements SVGAParser.c {
        public c() {
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a(SVGAVideoEntity sVGAVideoEntity) {
            LiveAnimationView.this.f3809e.setVisibility(0);
            LiveAnimationView.this.f3809e.setVideoItem(sVGAVideoEntity);
            LiveAnimationView.this.f3809e.e();
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a() {
            LiveAnimationView liveAnimationView = LiveAnimationView.this;
            liveAnimationView.a(liveAnimationView.f3813i);
        }
    }

    /* loaded from: classes2.dex */
    public class g implements SVGAParser.c {
        public g() {
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a(SVGAVideoEntity sVGAVideoEntity) {
            LiveAnimationView.this.f3809e.setVisibility(0);
            LiveAnimationView.this.f3809e.setVideoItem(sVGAVideoEntity);
            LiveAnimationView.this.f3809e.e();
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a() {
            LiveAnimationView liveAnimationView = LiveAnimationView.this;
            liveAnimationView.a(liveAnimationView.f3813i);
        }
    }

    public LiveAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public final void b() {
        this.f3807c = new e.t.a.i.k0.i(this.f3806b);
        this.f3807c.a((LinearLayout) findViewById(R$id.ll_left_anim));
    }

    /* loaded from: classes2.dex */
    public class e implements SVGAParser.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ e.t.a.h.f.k.b0.e f3822a;

        public e(e.t.a.h.f.k.b0.e eVar) {
            this.f3822a = eVar;
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a(SVGAVideoEntity sVGAVideoEntity) {
            LiveAnimationView.this.f3810f.setVisibility(0);
            LiveAnimationView.this.f3810f.setImageDrawable(new e.t.a.h.f.k.b0.d(sVGAVideoEntity, this.f3822a));
            LiveAnimationView.this.f3810f.e();
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a() {
            LiveAnimationView liveAnimationView = LiveAnimationView.this;
            liveAnimationView.a(liveAnimationView.k);
        }
    }

    public final void a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_layout_live_animation_view, this);
        this.f3806b = context;
        this.f3809e = (SVGAImageView) findViewById(R$id.sv_anim_big_gift);
        this.f3810f = (SVGAImageView) findViewById(R$id.sv_anim_enter);
        this.f3811g = (SVGAImageView) findViewById(R$id.sv_anim_car);
        a();
        b();
    }

    public void b(e.t.a.h.f.d.d dVar, GiftItemEntity giftItemEntity) {
        if (giftItemEntity.isUpdateGiftAnimRes()) {
            k.g().b(giftItemEntity);
        }
        this.f3808d.c(dVar);
    }

    /* loaded from: classes2.dex */
    public class f implements SVGAParser.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f3824a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ SocketMessageEvent.ResultData f3825b;

        public f(boolean z, SocketMessageEvent.ResultData resultData) {
            this.f3824a = z;
            this.f3825b = resultData;
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a(SVGAVideoEntity sVGAVideoEntity) {
            LiveAnimationView.this.f3811g.setVisibility(0);
            LiveAnimationView.this.f3811g.setVideoItem(sVGAVideoEntity);
            LiveAnimationView.this.f3811g.e();
            if (this.f3824a) {
                Context context = LiveAnimationView.this.f3806b;
                SocketMessageEvent.ResultData resultData = this.f3825b;
                LiveAnimationView.this.a("0", GlideUtils.getCarSVGADynamicEntity(context, resultData.avatar, resultData.userName, AppUtils.formatExpGrade(resultData.expGrade), this.f3825b.carName));
            }
        }

        @Override // com.slzhibo.library.ui.view.widget.svga.SVGAParser.c
        public void a() {
            LiveAnimationView liveAnimationView = LiveAnimationView.this;
            liveAnimationView.a(liveAnimationView.j);
            if (this.f3824a) {
                LiveAnimationView liveAnimationView2 = LiveAnimationView.this;
                liveAnimationView2.a(liveAnimationView2.k);
            }
        }
    }

    public final void b(final String str) {
        if (TextUtils.isEmpty(str) || this.f3811g == null) {
            a(this.j);
            return;
        }
        try {
            m.a(true).c(new f.a.a0.h() { // from class: e.t.a.h.f.a.s
                @Override // f.a.a0.h
                public final Object apply(Object obj) {
                    InputStream carSVGAFileInputStream;
                    Boolean bool = (Boolean) obj;
                    carSVGAFileInputStream = AppUtils.getCarSVGAFileInputStream(str);
                    return carSVGAFileInputStream;
                }
            }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new d(str));
        } catch (Exception e2) {
            e2.printStackTrace();
            a(this.j);
        }
    }

    public void c(GiftItemEntity giftItemEntity) {
        k.g().b(giftItemEntity);
        c(giftItemEntity.animalUrl);
    }

    public void c(String str) {
        if (TextUtils.isEmpty(str) || this.f3809e == null) {
            a(this.f3813i);
            return;
        }
        try {
            if (this.f3812h == null) {
                this.f3812h = new SVGAParser(this.f3806b);
            }
            this.f3812h.a(new URL(GlideUtils.formatDownUrl(str)), new c());
        } catch (Exception e2) {
            e2.printStackTrace();
            a(this.f3813i);
        }
    }

    public final void a() {
        this.f3808d = new e.t.a.h.f.d.c(this.f3806b);
        e.t.a.h.f.d.c cVar = this.f3808d;
        cVar.a((LinearLayout) findViewById(R$id.ll_left_anim_gift), 2);
        cVar.a(false);
        cVar.a(new e.t.a.h.f.d.b());
        cVar.a(new a());
    }

    public void a(e.t.a.h.f.d.d dVar, GiftItemEntity giftItemEntity) {
        if (giftItemEntity.isUpdateGiftAnimRes()) {
            k.g().b(giftItemEntity);
        }
        this.f3808d.b(dVar);
    }

    public void b(SocketMessageEvent.ResultData resultData) {
        LeftAnimEntity leftAnimEntity = new LeftAnimEntity();
        leftAnimEntity.userName = resultData.userName;
        leftAnimEntity.userId = resultData.userId;
        leftAnimEntity.avatar = resultData.avatar;
        leftAnimEntity.nobilityType = resultData.nobilityType;
        leftAnimEntity.leftAnimType = ConstantUtils.LEFT_ANIM_ENTER_NOBILITY_TYPE;
        this.f3807c.a(leftAnimEntity);
    }

    public void c(SocketMessageEvent.ResultData resultData) {
        LeftAnimEntity leftAnimEntity = new LeftAnimEntity();
        leftAnimEntity.userName = resultData.userName;
        leftAnimEntity.userId = resultData.userId;
        leftAnimEntity.avatar = resultData.avatar;
        leftAnimEntity.nobilityType = resultData.nobilityType;
        leftAnimEntity.leftAnimType = ConstantUtils.LEFT_ANIM_OPEN_NOBILITY_TYPE;
        this.f3807c.a(leftAnimEntity);
    }

    public final void a(j jVar) {
        if (jVar != null) {
            jVar.a();
        }
    }

    public void a(final GiftItemEntity giftItemEntity) {
        if (TextUtils.isEmpty(giftItemEntity.giftDirPath) || this.f3809e == null) {
            a(this.f3813i);
            return;
        }
        try {
            m.a(true).c(new f.a.a0.h() { // from class: e.t.a.h.f.a.r
                @Override // f.a.a0.h
                public final Object apply(Object obj) {
                    return LiveAnimationView.this.a(giftItemEntity, (Boolean) obj);
                }
            }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new b(giftItemEntity));
        } catch (Exception e2) {
            e2.printStackTrace();
            a(this.f3813i);
        }
    }

    public final void b(SocketMessageEvent.ResultData resultData, boolean z) {
        CarDownloadEntity carDownloadEntity = new CarDownloadEntity();
        carDownloadEntity.imgUrl = resultData.carIcon;
        carDownloadEntity.id = resultData.carId;
        carDownloadEntity.name = resultData.carName;
        carDownloadEntity.animalUrl = resultData.carOnlineUrl;
        if (TextUtils.isEmpty(carDownloadEntity.animalUrl)) {
            e.t.a.f.g.c().b();
            a(this.j);
            if (z) {
                a(this.k);
                return;
            }
            return;
        }
        e.t.a.f.g.c().a(carDownloadEntity);
        if (this.f3812h == null) {
            this.f3812h = new SVGAParser(this.f3806b);
        }
        try {
            this.f3812h.a(new URL(carDownloadEntity.getAnimalUrl()), new f(z, resultData));
        } catch (MalformedURLException e2) {
            e2.printStackTrace();
            a(this.j);
            if (z) {
                a(this.k);
            }
        }
    }

    public /* synthetic */ InputStream a(GiftItemEntity giftItemEntity, Boolean bool) throws Exception {
        return a(giftItemEntity.giftDirPath);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void a(String str, e.t.a.h.f.k.b0.e eVar) {
        char c2;
        String str2;
        switch (str.hashCode()) {
            case 48:
                if (str.equals("0")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 49:
                if (str.equals("1")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 50:
                if (str.equals("2")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 51:
                if (str.equals("3")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            str2 = ConstantUtils.YEAR_GUARD_ENTER_ANIM_PATH;
        } else if (c2 == 1 || c2 == 2) {
            str2 = ConstantUtils.MONTH_GUARD_ENTER_ANIM_PATH;
        } else if (c2 == 3) {
            str2 = ConstantUtils.CAR_ENTER_ANIM_PATH;
        } else {
            return;
        }
        if (this.f3812h == null) {
            this.f3812h = new SVGAParser(this.f3806b);
        }
        this.f3812h.b(str2, new e(eVar));
    }

    public void a(SocketMessageEvent.ResultData resultData) {
        LeftAnimEntity leftAnimEntity = new LeftAnimEntity();
        leftAnimEntity.userName = resultData.userName;
        leftAnimEntity.userId = resultData.userId;
        leftAnimEntity.avatar = resultData.avatar;
        leftAnimEntity.guardType = resultData.guardType;
        leftAnimEntity.leftAnimType = ConstantUtils.LEFT_ANIM_OPEN_GUARD_TYPE;
        this.f3807c.a(leftAnimEntity);
    }

    public void b(GiftItemEntity giftItemEntity) {
        String str = giftItemEntity.name;
        String str2 = giftItemEntity.avatar;
        int i2 = giftItemEntity.nobilityType;
        String b2 = n.b().b(i2);
        if (!e.t.a.i.k.j(b2)) {
            n.b().e(i2);
            return;
        }
        try {
            m.a(new FileInputStream(new File(b2))).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new h(str2, str, i2));
        } catch (Exception e2) {
            e2.printStackTrace();
            a(this.f3813i);
        }
    }

    public void a(SocketMessageEvent.ResultData resultData, boolean z) {
        CarDownloadEntity a2 = e.t.a.f.g.c().a(resultData.carId);
        if (a2 == null) {
            b(resultData, z);
            return;
        }
        if (z) {
            a("0", GlideUtils.getCarSVGADynamicEntity(this.f3806b, resultData.avatar, resultData.userName, AppUtils.formatExpGrade(resultData.expGrade), a2.name));
        }
        b(a2.id);
    }

    public void a(int i2) {
        String str = i2 == NumberUtils.string2int("3") ? ConstantUtils.YEAR_GUARD_OPEN_ANIM_PATH : ConstantUtils.MONTH_GUARD_OPEN_ANIM_PATH;
        if (this.f3812h == null) {
            this.f3812h = new SVGAParser(this.f3806b);
        }
        this.f3812h.b(str, new g());
    }

    public final InputStream a(String str) throws Exception {
        File file = new File(AppUtils.getLocalGiftFilePath(str));
        if (!e.t.a.i.k.d(file)) {
            return null;
        }
        return new FileInputStream(file);
    }
}
