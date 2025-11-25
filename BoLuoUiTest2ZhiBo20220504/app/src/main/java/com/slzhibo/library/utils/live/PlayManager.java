package com.slzhibo.library.utils.live;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.slzhibo.library.R$id;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.view.ijkplayer.IjkVideoView;
import com.slzhibo.library.ui.view.widget.RoundRelativeLayout;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.tomato.ijk.media.player.IMediaPlayer;
import com.tomato.ijk.media.player.IjkMediaPlayer;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import io1.reactivex.Observable;
import io1.reactivex.functions.Consumer;
import io1.reactivex.schedulers.Schedulers;
import p067e.slzhibo.library.utils.AnimUtils;
import p067e.slzhibo.library.utils.LogManager;

/* renamed from: e.t.a.i.k0.l */
/* loaded from: classes2.dex */
public class PlayManager {

    /* renamed from: a */
    public Context f20217a;

    /* renamed from: b */
    public RecyclerView f20218b;

    /* renamed from: c */
    public IjkVideoView f20219c;

    /* renamed from: d */
    public RoundRelativeLayout f20220d;

    /* renamed from: e */
    public ImageView f20221e;

    /* renamed from: f */
    public AbstractC6028d f20222f;

    /* renamed from: j */
    public boolean f20226j;

    /* renamed from: g */
    public ArrayList<Integer> f20223g = new ArrayList<>();

    /* renamed from: h */
    public int[] f20224h = new int[2];

    /* renamed from: i */
    public int[] f20225i = new int[2];

    /* renamed from: k */
    public int f20227k = 0;

    /* renamed from: l */
    public int f20228l = -1;

    /* renamed from: m */
    public AtomicInteger f20229m = new AtomicInteger(0);

    /* renamed from: n */
    public AtomicBoolean f20230n = new AtomicBoolean(false);

    /* renamed from: o */
    public IjkVideoView.C2831j f20231o = new C6026b();

    /* compiled from: PlayManager.java */
    /* renamed from: e.t.a.i.k0.l$a */
    /* loaded from: classes2.dex */
    public class C6025a implements Consumer<Boolean> {
        public C6025a(PlayManager lVar) {
        }

        /* renamed from: a */
        public void accept(Boolean bool) throws Exception {
            try {
                IjkMediaPlayer.loadLibrariesOnce(null);
                IjkMediaPlayer.native_profileBegin("libfqplayer.so");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* compiled from: PlayManager.java */
    /* renamed from: e.t.a.i.k0.l$b */
    /* loaded from: classes2.dex */
    public class C6026b extends IjkVideoView.C2831j {
        public C6026b() {
        }

        @Override // com.slzhibo.library.p018ui.view.ijkplayer.IjkVideoView.C2831j, com.tomato.ijk.media.player.IMediaPlayer.OnErrorListener
        public boolean onError(IMediaPlayer iMediaPlayer, int i, int i2) {
            LogManager.m1148b("ijk onError ===> what = " + i + ",extra = " + i2);
            if (PlayManager.this.f20229m.get() > 3) {
                if (PlayManager.this.f20222f != null) {
                    PlayManager.this.f20222f.mo1271c();
                }
            } else if (PlayManager.this.f20222f != null) {
                PlayManager.this.f20222f.mo1270d();
            }
            PlayManager.this.f20229m.incrementAndGet();
            return true;
        }

        @Override // com.slzhibo.library.p018ui.view.ijkplayer.IjkVideoView.C2831j, com.tomato.ijk.media.player.IMediaPlayer.OnInfoListener
        public boolean onInfo(IMediaPlayer iMediaPlayer, int i, int i2) {
            LogManager.m1148b("ijk 拉流监听 :" + i + ",extra = " + i2);
            if (i == 3 || i == 10002) {
                if (!PlayManager.this.f20230n.get()) {
                    PlayManager.this.f20229m.set(0);
                    PlayManager.this.m1280o();
                    if (PlayManager.this.f20226j && PlayManager.this.f20221e != null) {
                        AnimUtils.m1591a(PlayManager.this.f20221e, 800L);
                    }
                    if (PlayManager.this.f20222f != null) {
                        PlayManager.this.f20222f.mo1269e();
                    }
                    PlayManager.this.f20230n.set(true);
                }
            } else if (i == 701) {
                if (PlayManager.this.f20226j) {
                    PlayManager.this.m1298c();
                }
                if (PlayManager.this.f20222f != null) {
                    PlayManager.this.f20222f.mo1272b();
                }
            } else if (i == 702) {
                PlayManager.this.m1280o();
                if (PlayManager.this.f20226j && PlayManager.this.f20221e != null) {
                    AnimUtils.m1591a(PlayManager.this.f20221e, 800L);
                }
                if (PlayManager.this.f20222f != null) {
                    PlayManager.this.f20222f.mo1274a();
                }
            }
            return true;
        }
    }

    /* compiled from: PlayManager.java */
    /* renamed from: e.t.a.i.k0.l$c */
    /* loaded from: classes2.dex */
    public class C6027c implements Consumer<Boolean> {
        public C6027c(PlayManager lVar) {
        }

        /* renamed from: a */
        public void accept(Boolean bool) throws Exception {
            try {
                IjkMediaPlayer.native_profileEnd();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* compiled from: PlayManager.java */
    /* renamed from: e.t.a.i.k0.l$d */
    /* loaded from: classes2.dex */
    public interface AbstractC6028d {
        /* renamed from: a */
        void mo1274a();

        /* renamed from: a */
        void mo1273a(Bitmap bitmap);

        /* renamed from: b */
        void mo1272b();

        /* renamed from: c */
        void mo1271c();

        /* renamed from: d */
        void mo1270d();

        /* renamed from: e */
        void mo1269e();
    }

    public PlayManager(Context context) {
        new AtomicInteger(0);
        this.f20217a = context;
    }

    /* renamed from: h */
    public void m1287h() {
        AbstractC6028d dVar;
        IjkVideoView ijkVideoView = this.f20219c;
        if (ijkVideoView != null && (dVar = this.f20222f) != null) {
            dVar.mo1273a(ijkVideoView.getShortcut());
        }
    }

    /* renamed from: i */
    public void m1286i() {
        if (this.f20220d == null) {
            m1310a();
            m1283l();
        }
    }

    /* renamed from: j */
    public void m1285j() {
        RoundRelativeLayout roundRelativeLayout = this.f20220d;
        if (roundRelativeLayout != null && !m1306a(roundRelativeLayout, this.f20218b)) {
            m1278q();
        }
    }

    /* renamed from: k */
    public void m1284k() {
        IjkVideoView ijkVideoView = this.f20219c;
        if (ijkVideoView != null && ijkVideoView.isPlaying()) {
            this.f20219c.pause();
        }
    }

    /* renamed from: l */
    public final void m1283l() {
        if (this.f20223g.size() != 0) {
            m1309a(this.f20223g.get(this.f20227k).intValue());
        }
    }

    /* renamed from: m */
    public void m1282m() {
        m1310a();
        m1283l();
    }

    /* renamed from: n */
    public void m1281n() {
        m1279p();
        this.f20222f = null;
    }

    /* renamed from: o */
    public final void m1280o() {
        IjkVideoView ijkVideoView = this.f20219c;
        if (ijkVideoView != null) {
            ijkVideoView.setVisibility(0);
        }
    }

    /* renamed from: p */
    public void m1279p() {
        this.f20230n.set(false);
        IjkVideoView ijkVideoView = this.f20219c;
        if (ijkVideoView != null) {
            ijkVideoView.m14433g();
        }
    }

    /* renamed from: q */
    public void m1278q() {
        ViewParent parent;
        this.f20230n.set(false);
        ImageView imageView = this.f20221e;
        if (imageView != null) {
            m1307a(imageView);
        }
        IjkVideoView ijkVideoView = this.f20219c;
        if (ijkVideoView != null) {
            if (this.f20226j && (parent = ijkVideoView.getParent()) != null && (parent instanceof RelativeLayout)) {
                ((RelativeLayout) parent).removeView(this.f20219c);
            }
            this.f20219c.m14433g();
        }
        this.f20222f = null;
        this.f20220d = null;
    }

    /* renamed from: r */
    public void m1277r() {
        this.f20230n.set(false);
        this.f20219c.setVisibility(8);
        this.f20219c.m14433g();
    }

    public void setOnPlayListener(AbstractC6028d dVar) {
        this.f20222f = dVar;
    }

    /* renamed from: a */
    public void m1305a(ViewGroup viewGroup, String str) {
        this.f20226j = false;
        if (viewGroup != null) {
            m1295d();
            viewGroup.addView(this.f20219c, 0, new ViewGroup.LayoutParams(-1, -1));
            m1303a(str);
        }
    }

    /* renamed from: b */
    public AbstractC6028d m1301b() {
        return this.f20222f;
    }

    /* renamed from: c */
    public void m1296c(String str) {
        this.f20230n.set(false);
        IjkVideoView ijkVideoView = this.f20219c;
        if (ijkVideoView != null) {
            ijkVideoView.m14451a(str);
        }
    }

    /* renamed from: d */
    public final void m1295d() {
        Observable.m503a(true).m507a(Schedulers.m549b()).m489b(Schedulers.m549b()).m494b(new C6025a(this));
        this.f20219c = new IjkVideoView(this.f20217a);
        if (!this.f20226j) {
            this.f20219c.setMute(false);
        }
    }

    /* renamed from: e */
    public void m1293e() {
        m1278q();
        if (this.f20219c != null) {
            Observable.m503a(true).m507a(Schedulers.m549b()).m489b(Schedulers.m549b()).m494b(new C6027c(this));
        }
    }

    /* renamed from: f */
    public void m1291f() {
        m1278q();
    }

    /* renamed from: g */
    public void m1289g() {
        ImageView imageView = this.f20221e;
        if (imageView != null) {
            m1307a(imageView);
        }
        m1282m();
    }

    /* renamed from: b */
    public void m1299b(String str) {
        this.f20219c.setVisibility(0);
        m1296c(str);
    }

    /* renamed from: c */
    public final void m1298c() {
        ImageView imageView;
        if (this.f20226j && (imageView = this.f20221e) != null) {
            m1307a(imageView);
        }
        IjkVideoView ijkVideoView = this.f20219c;
        if (ijkVideoView != null) {
            ijkVideoView.setVisibility(4);
        }
    }

    /* renamed from: a */
    public void m1308a(RecyclerView recyclerView) {
        this.f20218b = recyclerView;
        this.f20226j = true;
        m1295d();
    }

    /* renamed from: a */
    public void m1303a(String str) {
        IjkVideoView ijkVideoView = this.f20219c;
        if (ijkVideoView != null) {
            ijkVideoView.setOnPlayStateListener(this.f20231o);
            this.f20219c.setVideoPath(str);
            this.f20219c.start();
        }
    }

    /* renamed from: a */
    public void m1302a(boolean z) {
        IjkVideoView ijkVideoView = this.f20219c;
        if (ijkVideoView != null && z) {
            ijkVideoView.start();
        }
    }

    /* renamed from: a */
    public final void m1307a(View view) {
        if (view != null) {
            if (view.getAnimation() != null) {
                view.getAnimation().setAnimationListener(null);
            }
            view.clearAnimation();
            view.setVisibility(0);
        }
    }

    /* renamed from: a */
    public final boolean m1306a(View view, View view2) {
        if (view == null || view2 == null) {
            return false;
        }
        view.getLocationOnScreen(this.f20224h);
        view2.getLocationOnScreen(this.f20225i);
        int[] iArr = this.f20224h;
        int i = iArr[1];
        int[] iArr2 = this.f20225i;
        return i >= iArr2[1] && iArr[1] <= (iArr2[1] + view2.getHeight()) - view.getHeight();
    }

    /* renamed from: a */
    public final void m1310a() {
        LiveEntity liveEntity;
        this.f20227k = 0;
        this.f20223g.clear();
        BaseQuickAdapter baseQuickAdapter = (BaseQuickAdapter) this.f20218b.getAdapter();
        int itemCount = baseQuickAdapter.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            if (m1306a(baseQuickAdapter.getViewByPosition(i, R$id.sq_root), this.f20218b) && (liveEntity = (LiveEntity) baseQuickAdapter.getItem(i - baseQuickAdapter.getHeaderLayoutCount())) != null && liveEntity.isCoverPreview() && i >= 0 && !this.f20223g.contains(Integer.valueOf(i))) {
                this.f20223g.add(Integer.valueOf(i));
            }
        }
        if (this.f20223g.size() > 1) {
            this.f20227k = NumberUtils.getIntRandom(this.f20223g.size());
        }
    }

    /* renamed from: a */
    public void m1309a(int i) {
        if (this.f20228l != i) {
            m1278q();
            BaseViewHolder baseViewHolder = (BaseViewHolder) this.f20218b.findViewHolderForAdapterPosition(i);
            if (baseViewHolder != null) {
                BaseQuickAdapter baseQuickAdapter = (BaseQuickAdapter) this.f20218b.getAdapter();
                LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getData().get(i - baseQuickAdapter.getHeaderLayoutCount());
                if (liveEntity != null) {
                    this.f20228l = i;
                    if (!liveEntity.isCoverPreview()) {
                        m1282m();
                        return;
                    }
                    this.f20220d = (RoundRelativeLayout) baseViewHolder.getView(R$id.sq_root);
                    this.f20221e = (ImageView) baseViewHolder.getView(R$id.iv_cover);
                    IjkVideoView ijkVideoView = this.f20219c;
                    if (ijkVideoView != null) {
                        ijkVideoView.setMute(true);
                        this.f20220d.addView(this.f20219c, 0, new ViewGroup.LayoutParams(-1, -1));
                        m1303a(liveEntity.getDefPullStreamUrlStr());
                    }
                }
            }
        }
    }
}
