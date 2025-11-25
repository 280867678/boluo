package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.ui.adapter.YYLinkSeatAdapter;
import com.slzhibo.library.ui.view.custom.YYLinkSeatListView;
import com.slzhibo.library.ui.view.widget.MicVoiceView;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.h.d.p;
import e.t.a.i.b0;
import f.a.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class YYLinkSeatListView extends RelativeLayout {
    public boolean A;
    public p B;

    /* renamed from: b  reason: collision with root package name */
    public Context f3989b;

    /* renamed from: c  reason: collision with root package name */
    public LinearLayout f3990c;

    /* renamed from: d  reason: collision with root package name */
    public ImageView f3991d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f3992e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f3993f;

    /* renamed from: g  reason: collision with root package name */
    public MicVoiceView f3994g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f3995h;

    /* renamed from: i  reason: collision with root package name */
    public ImageView f3996i;
    public LinearLayout j;
    public ImageView k;
    public TextView l;
    public TextView m;
    public ImageView n;
    public ImageView o;
    public MicVoiceView p;
    public ImageView q;
    public TextView r;
    public TextView s;
    public ImageView t;
    public ImageView u;
    public ImageView v;
    public MicVoiceView w;
    public RecyclerView x;
    public YYLinkSeatAdapter y;
    public int z;

    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<Boolean> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ List f3997b;

        public a(List list) {
            this.f3997b = list;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            if (bool.booleanValue()) {
                YYLinkSeatListView.this.y.notifyDataSetChanged();
                YYLinkApplyEntity userEntityByDoubleLinkMode = YYLinkSeatListView.this.getUserEntityByDoubleLinkMode();
                YYLinkApplyEntity anchorEntityByDoubleLinkMode = YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode();
                if (YYLinkSeatListView.this.d()) {
                    anchorEntityByDoubleLinkMode.isSpeak = this.f3997b.contains(String.valueOf(anchorEntityByDoubleLinkMode.rtcUid));
                    YYLinkSeatListView yYLinkSeatListView = YYLinkSeatListView.this;
                    yYLinkSeatListView.a(yYLinkSeatListView.f3994g, anchorEntityByDoubleLinkMode);
                }
                if (YYLinkSeatListView.this.c()) {
                    userEntityByDoubleLinkMode.isSpeak = this.f3997b.contains(String.valueOf(userEntityByDoubleLinkMode.rtcUid));
                    YYLinkSeatListView yYLinkSeatListView2 = YYLinkSeatListView.this;
                    yYLinkSeatListView2.a(yYLinkSeatListView2.w, userEntityByDoubleLinkMode);
                    anchorEntityByDoubleLinkMode.isSpeak = this.f3997b.contains(String.valueOf(anchorEntityByDoubleLinkMode.rtcUid));
                    YYLinkSeatListView yYLinkSeatListView3 = YYLinkSeatListView.this;
                    yYLinkSeatListView3.a(yYLinkSeatListView3.p, anchorEntityByDoubleLinkMode);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b extends SimpleRxObserver<Boolean> {
        public b() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.y.notifyDataSetChanged();
        }
    }

    /* loaded from: classes2.dex */
    public class c implements BaseQuickAdapter.OnItemChildClickListener {
        public c() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            YYLinkApplyEntity yYLinkApplyEntity;
            if (view.getId() == R$id.rl_item_view && (yYLinkApplyEntity = (YYLinkApplyEntity) baseQuickAdapter.getItem(i2)) != null) {
                if (TextUtils.isEmpty(yYLinkApplyEntity.userId) && !YYLinkSeatListView.this.A) {
                    return;
                }
                if (!TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
                    int i3 = 3;
                    if (i2 == 0) {
                        if (YYLinkSeatListView.this.B != null) {
                            p pVar = YYLinkSeatListView.this.B;
                            if (YYLinkSeatListView.this.A) {
                                i3 = 2;
                            }
                            pVar.b(i3, yYLinkApplyEntity);
                        }
                    } else if (YYLinkSeatListView.this.B != null) {
                        p pVar2 = YYLinkSeatListView.this.B;
                        if (YYLinkSeatListView.this.A) {
                            i3 = 1;
                        }
                        pVar2.b(i3, yYLinkApplyEntity);
                    }
                } else if (YYLinkSeatListView.this.B != null) {
                    YYLinkSeatListView.this.B.b(4, yYLinkApplyEntity);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d extends SimpleRxObserver<Boolean> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f4001b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f4002c;

        public d(String str, String str2) {
            this.f4001b = str;
            this.f4002c = str2;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.y.notifyDataSetChanged();
            if (YYLinkSeatListView.this.b(this.f4001b)) {
                YYLinkSeatListView.this.getUserEntityByDoubleLinkMode().role = this.f4002c;
            }
        }
    }

    /* loaded from: classes2.dex */
    public class e extends SimpleRxObserver<Boolean> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f4004b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ String f4005c;

        public e(String str, String str2) {
            this.f4004b = str;
            this.f4005c = str2;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.y.notifyDataSetChanged();
            if (YYLinkSeatListView.this.b(this.f4004b)) {
                YYLinkSeatListView.this.getUserEntityByDoubleLinkMode().guardType = this.f4005c;
            }
        }
    }

    /* loaded from: classes2.dex */
    public class f extends SimpleRxObserver<Boolean> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f4007b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f4008c;

        public f(String str, int i2) {
            this.f4007b = str;
            this.f4008c = i2;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.y.notifyDataSetChanged();
            if (YYLinkSeatListView.this.b(this.f4007b)) {
                YYLinkSeatListView.this.getUserEntityByDoubleLinkMode().nobilityType = this.f4008c;
            }
        }
    }

    /* loaded from: classes2.dex */
    public class g implements OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (YYLinkSeatListView.this.B != null && YYLinkSeatListView.this.getSeatAdapterData().size() >= 1) {
                YYLinkApplyEntity anchorEntityByDoubleLinkMode = YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode();
                if (!TextUtils.isEmpty(anchorEntityByDoubleLinkMode.userId) || YYLinkSeatListView.this.A) {
                    YYLinkSeatListView.this.B.b(YYLinkSeatListView.this.A ? 2 : 3, anchorEntityByDoubleLinkMode);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class h implements OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (YYLinkSeatListView.this.B != null) {
                int i2 = 2;
                if (YYLinkSeatListView.this.getSeatAdapterData().size() >= 2) {
                    YYLinkApplyEntity anchorEntityByDoubleLinkMode = YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode();
                    if (!TextUtils.isEmpty(anchorEntityByDoubleLinkMode.userId) || YYLinkSeatListView.this.A) {
                        p pVar = YYLinkSeatListView.this.B;
                        if (!YYLinkSeatListView.this.A) {
                            i2 = 3;
                        }
                        pVar.b(i2, anchorEntityByDoubleLinkMode);
                    }
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class i implements OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (YYLinkSeatListView.this.getSeatAdapterData().size() >= 2) {
                YYLinkApplyEntity userEntityByDoubleLinkMode = YYLinkSeatListView.this.getUserEntityByDoubleLinkMode();
                if (TextUtils.isEmpty(userEntityByDoubleLinkMode.userId) && !YYLinkSeatListView.this.A) {
                    return;
                }
                if (TextUtils.isEmpty(userEntityByDoubleLinkMode.userId)) {
                    if (YYLinkSeatListView.this.B != null) {
                        YYLinkSeatListView.this.B.b(4, userEntityByDoubleLinkMode);
                    }
                } else if (YYLinkSeatListView.this.B != null) {
                    YYLinkSeatListView.this.B.b(YYLinkSeatListView.this.A ? 1 : 3, userEntityByDoubleLinkMode);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class j extends SimpleRxObserver<Boolean> {
        public j() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.y.notifyDataSetChanged();
        }
    }

    /* loaded from: classes2.dex */
    public class k extends SimpleRxObserver<Boolean> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f4014b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ boolean f4015c;

        public k(String str, boolean z) {
            this.f4014b = str;
            this.f4015c = z;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.y.notifyDataSetChanged();
            int i2 = 4;
            if (YYLinkSeatListView.this.b(this.f4014b)) {
                YYLinkSeatListView.this.t.setVisibility(this.f4015c ? 4 : 0);
                YYLinkSeatListView.this.u.setVisibility(this.f4015c ? 4 : 0);
                YYLinkSeatListView yYLinkSeatListView = YYLinkSeatListView.this;
                yYLinkSeatListView.a(yYLinkSeatListView.w, YYLinkSeatListView.this.getUserEntityByDoubleLinkMode());
            }
            if (YYLinkSeatListView.this.a(this.f4014b)) {
                YYLinkSeatListView.this.n.setVisibility(this.f4015c ? 4 : 0);
                YYLinkSeatListView.this.o.setVisibility(this.f4015c ? 4 : 0);
                YYLinkSeatListView yYLinkSeatListView2 = YYLinkSeatListView.this;
                yYLinkSeatListView2.a(yYLinkSeatListView2.p, YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode());
            }
            if (YYLinkSeatListView.this.d()) {
                YYLinkSeatListView.this.f3996i.setVisibility(this.f4015c ? 4 : 0);
                ImageView imageView = YYLinkSeatListView.this.f3995h;
                if (!this.f4015c) {
                    i2 = 0;
                }
                imageView.setVisibility(i2);
                YYLinkSeatListView yYLinkSeatListView3 = YYLinkSeatListView.this;
                yYLinkSeatListView3.a(yYLinkSeatListView3.f3994g, YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode());
            }
        }
    }

    /* loaded from: classes2.dex */
    public class l extends SimpleRxObserver<Boolean> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f4017b;

        public l(int i2) {
            this.f4017b = i2;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.y.notifyDataSetChanged();
            if (YYLinkSeatListView.this.d(this.f4017b)) {
                YYLinkSeatListView.this.v.setVisibility(YYLinkSeatListView.this.getUserEntityByDoubleLinkMode().isLockSeatStatus() ? 0 : 4);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class m extends SimpleRxObserver<Boolean> {
        public m() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.y.notifyDataSetChanged();
        }
    }

    /* loaded from: classes2.dex */
    public class n extends SimpleRxObserver<Boolean> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f4020b;

        public n(String str) {
            this.f4020b = str;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.y.notifyDataSetChanged();
            if (YYLinkSeatListView.this.b(this.f4020b)) {
                YYLinkSeatListView.this.s.setVisibility(0);
                YYLinkSeatListView.this.s.setText(YYLinkSeatListView.this.getUserEntityByDoubleLinkMode().likeCount);
            }
            if (YYLinkSeatListView.this.a(this.f4020b)) {
                YYLinkSeatListView.this.m.setVisibility(0);
                YYLinkSeatListView.this.m.setText(YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode().likeCount);
            }
            if (YYLinkSeatListView.this.d()) {
                YYLinkSeatListView.this.f3993f.setVisibility(0);
                YYLinkSeatListView.this.f3993f.setText(YYLinkSeatListView.this.getAnchorEntityByDoubleLinkMode().likeCount);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class o extends SimpleRxObserver<Boolean> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ YYLinkApplyEntity f4022b;

        public o(YYLinkApplyEntity yYLinkApplyEntity) {
            this.f4022b = yYLinkApplyEntity;
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            YYLinkSeatListView.this.y.notifyDataSetChanged();
            if (YYLinkSeatListView.this.z == 2) {
                YYLinkSeatListView.this.c(this.f4022b);
            }
        }
    }

    public YYLinkSeatListView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<YYLinkApplyEntity> getSeatAdapterData() {
        return this.y.getData();
    }

    private void setSeatAdapterData(List<YYLinkApplyEntity> list) {
        this.y.setNewData(list);
    }

    public YYLinkApplyEntity getAnchorEntityByDoubleLinkMode() {
        return c(0);
    }

    public int getCurrentLinkMode() {
        return this.z;
    }

    public YYLinkApplyEntity getUserEntityByDoubleLinkMode() {
        if (getSeatAdapterData().size() > 1) {
            return c(1);
        }
        return null;
    }

    public void setLinkCallback(p pVar) {
        this.B = pVar;
    }

    public void setUserSpeakBySocket(final List<String> list) {
        f.a.m.a(getSeatAdapterData()).c(new f.a.a0.h() { // from class: e.t.a.h.f.a.n1
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return YYLinkSeatListView.b(list, (List) obj);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new a(list));
    }

    public YYLinkSeatListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A = false;
        a(context);
    }

    public void c(final String str) {
        if (this.z != 1) {
            if (b(str)) {
                c((YYLinkApplyEntity) null);
            }
            f.a.m.a(getSeatAdapterData()).c(new f.a.a0.h() { // from class: e.t.a.h.f.a.j1
                @Override // f.a.a0.h
                public final Object apply(Object obj) {
                    return YYLinkSeatListView.this.a(str, (List) obj);
                }
            }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new m());
        }
    }

    public void d(final YYLinkApplyEntity yYLinkApplyEntity) {
        f.a.m.a(getSeatAdapterData()).c(new f.a.a0.h() { // from class: e.t.a.h.f.a.m1
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return YYLinkSeatListView.a(YYLinkApplyEntity.this, (List) obj);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new o(yYLinkApplyEntity));
    }

    public static /* synthetic */ Boolean b(List list, List list2) throws Exception {
        if (list == null || list.isEmpty() || list2 == null || list2.isEmpty()) {
            return false;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            ((YYLinkApplyEntity) it.next()).isSpeak = false;
        }
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it3.next();
                    if (yYLinkApplyEntity.rtcUid == NumberUtils.string2long(str) && !yYLinkApplyEntity.isMuteStatus() && !TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
                        yYLinkApplyEntity.isSpeak = true;
                    }
                }
            }
        }
        return true;
    }

    public final void a(Context context) {
        this.f3989b = context;
        RelativeLayout.inflate(this.f3989b, R$layout.fq_layout_yy_link_seat_view, this);
        this.f3990c = (LinearLayout) findViewById(R$id.ll_link_seat_bg_1);
        this.f3991d = (ImageView) findViewById(R$id.iv_anchor_avatar);
        this.f3992e = (TextView) findViewById(R$id.tv_anchor_name);
        this.j = (LinearLayout) findViewById(R$id.ll_link_seat_bg_2);
        this.k = (ImageView) findViewById(R$id.iv_anchor_avatar_2);
        this.l = (TextView) findViewById(R$id.tv_anchor_name_2);
        this.m = (TextView) findViewById(R$id.tv_anchor_like_2);
        this.q = (ImageView) findViewById(R$id.iv_user_avatar);
        this.r = (TextView) findViewById(R$id.tv_user_name);
        this.s = (TextView) findViewById(R$id.tv_user_like);
        this.x = (RecyclerView) findViewById(R$id.rv_seat);
        this.t = (ImageView) findViewById(R$id.iv_mute);
        this.v = (ImageView) findViewById(R$id.iv_lock);
        this.p = (MicVoiceView) findViewById(R$id.anchor_mic_view);
        this.w = (MicVoiceView) findViewById(R$id.user_mic_view);
        this.n = (ImageView) findViewById(R$id.iv_anchor_mute);
        this.o = (ImageView) findViewById(R$id.iv_anchor_mute_bg);
        this.u = (ImageView) findViewById(R$id.iv_mute_bg);
        this.f3994g = (MicVoiceView) findViewById(R$id.single_mic_view);
        this.f3995h = (ImageView) findViewById(R$id.iv_single_mute_bg);
        this.f3996i = (ImageView) findViewById(R$id.iv_single_mute);
        this.f3993f = (TextView) findViewById(R$id.tv_anchor_like);
        b();
        this.f3991d.setOnClickListener(new g());
        this.k.setOnClickListener(new h());
        this.q.setOnClickListener(new i());
    }

    public final boolean d() {
        return this.z == 1 && getSeatAdapterData().size() >= 1;
    }

    public final boolean d(int i2) {
        return c() && TextUtils.equals(getUserEntityByDoubleLinkMode().seat, String.valueOf(i2));
    }

    public final YYLinkApplyEntity c(int i2) {
        return getSeatAdapterData().get(i2);
    }

    public final void c(YYLinkApplyEntity yYLinkApplyEntity) {
        int i2 = 4;
        this.v.setVisibility(4);
        this.t.setVisibility(4);
        this.u.setVisibility(4);
        if (yYLinkApplyEntity == null) {
            this.r.setText(R$string.fq_text_list_empty_waiting);
            this.s.setVisibility(4);
            GlideUtils.loadTargetToImage(this.f3989b, this.q, R$drawable.fq_ic_yy_link_sofa);
            a(this.w, (YYLinkApplyEntity) null);
            return;
        }
        this.r.setText(b0.a(yYLinkApplyEntity.userName, 5));
        this.v.setVisibility(yYLinkApplyEntity.isLockSeatStatus() ? 0 : 4);
        if (TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
            this.s.setVisibility(4);
            GlideUtils.loadTargetToImage(this.f3989b, this.q, R$drawable.fq_ic_yy_link_sofa);
            return;
        }
        Context context = this.f3989b;
        GlideUtils.loadAvatar(context, this.q, yYLinkApplyEntity.userAvatar, 2, ContextCompat.getColor(context, R$color.fq_colorWhite));
        this.s.setVisibility(0);
        this.s.setText(yYLinkApplyEntity.likeCount);
        this.t.setVisibility(yYLinkApplyEntity.isMuteStatus() ? 0 : 4);
        ImageView imageView = this.u;
        if (yYLinkApplyEntity.isMuteStatus()) {
            i2 = 0;
        }
        imageView.setVisibility(i2);
    }

    public /* synthetic */ Boolean b(List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            yYLinkApplyEntity.userId = null;
            yYLinkApplyEntity.userName = this.f3989b.getString(R$string.fq_text_list_empty_waiting);
            yYLinkApplyEntity.isQuiet = "0";
            yYLinkApplyEntity.likeCount = "0";
            yYLinkApplyEntity.seatStatus = "1";
        }
        return true;
    }

    public final void b() {
        ((DefaultItemAnimator) this.x.getItemAnimator()).setSupportsChangeAnimations(false);
        this.y = new YYLinkSeatAdapter(R$layout.fq_item_list_yy_link_seat);
        this.y.setHasStableIds(true);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f3989b, 4);
        this.x.setAdapter(this.y);
        this.x.setLayoutManager(gridLayoutManager);
        this.y.bindToRecyclerView(this.x);
        this.y.setOnItemChildClickListener(new c());
    }

    public final List<YYLinkApplyEntity> b(int i2) {
        ArrayList arrayList = new ArrayList(getSeatAdapterData());
        int size = i2 - arrayList.size();
        int size2 = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            YYLinkApplyEntity yYLinkApplyEntity = new YYLinkApplyEntity();
            size2++;
            yYLinkApplyEntity.userId = null;
            yYLinkApplyEntity.userName = this.f3989b.getString(R$string.fq_text_list_empty_waiting);
            yYLinkApplyEntity.seat = String.valueOf(size2);
            yYLinkApplyEntity.likeCount = String.valueOf(0);
            yYLinkApplyEntity.setLockSeatStatus(false);
            yYLinkApplyEntity.isSpeak = false;
            yYLinkApplyEntity.setMuteStatus(false);
            arrayList.add(yYLinkApplyEntity);
        }
        return arrayList;
    }

    public final boolean c() {
        return this.z == 2 && getSeatAdapterData().size() >= 2;
    }

    public void c(final String str, final String str2) {
        f.a.m.a(getSeatAdapterData()).c(new f.a.a0.h() { // from class: e.t.a.h.f.a.i1
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return YYLinkSeatListView.c(str, str2, (List) obj);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new d(str, str2));
    }

    public static /* synthetic */ Boolean c(String str, String str2, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.role = str2;
            }
        }
        return true;
    }

    public void a(final List<YYLinkApplyEntity> list) {
        int i2 = 0;
        this.A = false;
        if (list == null || list.isEmpty()) {
            while (i2 < 8) {
                YYLinkApplyEntity yYLinkApplyEntity = new YYLinkApplyEntity();
                yYLinkApplyEntity.userId = null;
                i2++;
                yYLinkApplyEntity.seat = String.valueOf(i2);
                yYLinkApplyEntity.userName = this.f3989b.getString(R$string.fq_text_list_empty_waiting);
                yYLinkApplyEntity.isQuiet = "0";
                yYLinkApplyEntity.likeCount = "0";
                yYLinkApplyEntity.seatStatus = "1";
                list.add(yYLinkApplyEntity);
            }
        }
        a(list.size(), list);
        f.a.m.a(getSeatAdapterData()).c(new f.a.a0.h() { // from class: e.t.a.h.f.a.o1
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return YYLinkSeatListView.a(list, (List) obj);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new j());
    }

    public final void b(YYLinkApplyEntity yYLinkApplyEntity) {
        int i2 = 4;
        if (yYLinkApplyEntity == null) {
            GlideUtils.loadTargetToImage(this.f3989b, this.f3991d, R$drawable.fq_ic_yy_link_sofa);
            this.f3992e.setText(R$string.fq_text_list_empty_waiting);
            this.f3993f.setVisibility(4);
            this.f3995h.setVisibility(4);
            this.f3996i.setVisibility(4);
            a(this.f3994g, (YYLinkApplyEntity) null);
            return;
        }
        this.f3992e.setText(b0.a(yYLinkApplyEntity.userName, 5));
        Context context = this.f3989b;
        GlideUtils.loadAvatar(context, this.f3991d, yYLinkApplyEntity.userAvatar, 2, ContextCompat.getColor(context, R$color.fq_colorWhite));
        this.f3993f.setText(yYLinkApplyEntity.likeCount);
        this.f3993f.setVisibility(0);
        this.f3995h.setVisibility(yYLinkApplyEntity.isMuteStatus() ? 0 : 4);
        ImageView imageView = this.f3996i;
        if (yYLinkApplyEntity.isMuteStatus()) {
            i2 = 0;
        }
        imageView.setVisibility(i2);
    }

    public static /* synthetic */ Boolean a(List list, List list2) throws Exception {
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                YYLinkApplyEntity yYLinkApplyEntity2 = (YYLinkApplyEntity) it2.next();
                if (TextUtils.equals(yYLinkApplyEntity2.seat, yYLinkApplyEntity.seat)) {
                    yYLinkApplyEntity.rtcUid = yYLinkApplyEntity2.rtcUid;
                    yYLinkApplyEntity.userId = yYLinkApplyEntity2.userId;
                    yYLinkApplyEntity.userName = yYLinkApplyEntity2.userName;
                    yYLinkApplyEntity.sex = yYLinkApplyEntity2.sex;
                    yYLinkApplyEntity.userAvatar = yYLinkApplyEntity2.userAvatar;
                    yYLinkApplyEntity.seat = yYLinkApplyEntity2.seat;
                    yYLinkApplyEntity.likeCount = yYLinkApplyEntity2.likeCount;
                    yYLinkApplyEntity.isQuiet = yYLinkApplyEntity2.isQuiet;
                    yYLinkApplyEntity.seatStatus = yYLinkApplyEntity2.seatStatus;
                    yYLinkApplyEntity.expGrade = yYLinkApplyEntity2.expGrade;
                    yYLinkApplyEntity.guardType = yYLinkApplyEntity2.guardType;
                    yYLinkApplyEntity.userOpenId = yYLinkApplyEntity2.userOpenId;
                    yYLinkApplyEntity.userAppId = yYLinkApplyEntity2.userAppId;
                    yYLinkApplyEntity.role = yYLinkApplyEntity2.role;
                }
            }
        }
        return true;
    }

    public final boolean b(String str) {
        return c() && TextUtils.equals(getUserEntityByDoubleLinkMode().userId, str);
    }

    public void b(final String str, final String str2) {
        f.a.m.a(getSeatAdapterData()).c(new f.a.a0.h() { // from class: e.t.a.h.f.a.r1
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return YYLinkSeatListView.b(str, str2, (List) obj);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new e(str, str2));
    }

    public static /* synthetic */ Boolean b(String str, String str2, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.guardType = str2;
            }
        }
        return true;
    }

    public void a(int i2) {
        List<YYLinkApplyEntity> seatAdapterData = getSeatAdapterData();
        if (i2 == 1) {
            this.f3990c.setVisibility(0);
            this.j.setVisibility(4);
            this.x.setVisibility(4);
            b(getAnchorEntityByDoubleLinkMode());
            if (seatAdapterData == null || seatAdapterData.size() < 1) {
                setSeatAdapterData(b(1));
            } else {
                setSeatAdapterData(seatAdapterData.subList(0, 1));
            }
            a(this.w, false);
            a(this.p, false);
        } else if (i2 == 2) {
            this.f3990c.setVisibility(4);
            this.j.setVisibility(0);
            this.x.setVisibility(4);
            a(getAnchorEntityByDoubleLinkMode());
            c(getUserEntityByDoubleLinkMode());
            if (seatAdapterData == null || seatAdapterData.size() < 2) {
                setSeatAdapterData(b(2));
            } else {
                setSeatAdapterData(seatAdapterData.subList(0, 2));
            }
            a(this.f3994g, false);
        } else if (i2 == 4 || i2 == 8) {
            this.f3990c.setVisibility(4);
            this.j.setVisibility(4);
            this.x.setVisibility(0);
            if (seatAdapterData == null || seatAdapterData.size() <= i2) {
                setSeatAdapterData(b(i2));
            } else {
                setSeatAdapterData(seatAdapterData.subList(0, i2));
            }
            a(this.w, false);
            a(this.p, false);
            a(this.f3994g, false);
        }
        this.z = i2;
    }

    public void a(final String str, final boolean z) {
        f.a.m.a(getSeatAdapterData()).c(new f.a.a0.h() { // from class: e.t.a.h.f.a.k1
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return YYLinkSeatListView.a(str, z, (List) obj);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new k(str, z));
    }

    public static /* synthetic */ Boolean a(String str, boolean z, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.setMuteStatus(true ^ z);
            }
        }
        return true;
    }

    public void a(final int i2, final String str) {
        f.a.m.a(getSeatAdapterData()).c(new f.a.a0.h() { // from class: e.t.a.h.f.a.l1
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return YYLinkSeatListView.a(i2, str, (List) obj);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new l(i2));
    }

    public static /* synthetic */ Boolean a(int i2, String str, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            if (TextUtils.equals(String.valueOf(i2), yYLinkApplyEntity.seat)) {
                yYLinkApplyEntity.seatStatus = str;
            }
        }
        return true;
    }

    public /* synthetic */ Boolean a(String str, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.userId = null;
                yYLinkApplyEntity.userName = this.f3989b.getString(R$string.fq_text_list_empty_waiting);
                yYLinkApplyEntity.isQuiet = "0";
                yYLinkApplyEntity.likeCount = "0";
                yYLinkApplyEntity.seatStatus = "1";
            }
        }
        return true;
    }

    public void a(final String str, final String str2) {
        f.a.m.a(getSeatAdapterData()).c(new f.a.a0.h() { // from class: e.t.a.h.f.a.p1
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return YYLinkSeatListView.a(str, str2, (List) obj);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new n(str));
    }

    public static /* synthetic */ Boolean a(String str, String str2, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.likeCount = String.valueOf(NumberUtils.string2int(yYLinkApplyEntity.likeCount) + NumberUtils.string2int(str2));
            }
        }
        return true;
    }

    public static /* synthetic */ Boolean a(YYLinkApplyEntity yYLinkApplyEntity, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity2 = (YYLinkApplyEntity) it.next();
            if (TextUtils.equals(yYLinkApplyEntity.seat, yYLinkApplyEntity2.seat)) {
                yYLinkApplyEntity2.rtcUid = yYLinkApplyEntity.rtcUid;
                yYLinkApplyEntity2.userId = yYLinkApplyEntity.userId;
                yYLinkApplyEntity2.userName = yYLinkApplyEntity.userName;
                yYLinkApplyEntity2.sex = yYLinkApplyEntity.sex;
                yYLinkApplyEntity2.userAvatar = yYLinkApplyEntity.userAvatar;
                yYLinkApplyEntity2.likeCount = yYLinkApplyEntity.likeCount;
                yYLinkApplyEntity2.isQuiet = yYLinkApplyEntity.isQuiet;
                yYLinkApplyEntity2.seatStatus = yYLinkApplyEntity.seatStatus;
                yYLinkApplyEntity2.expGrade = yYLinkApplyEntity.expGrade;
                yYLinkApplyEntity2.guardType = yYLinkApplyEntity.guardType;
                yYLinkApplyEntity2.nobilityType = yYLinkApplyEntity.nobilityType;
                yYLinkApplyEntity2.userOpenId = yYLinkApplyEntity.userOpenId;
                yYLinkApplyEntity2.userAppId = yYLinkApplyEntity.userAppId;
                yYLinkApplyEntity2.role = yYLinkApplyEntity.role;
            }
        }
        return true;
    }

    public void a() {
        int i2 = this.z;
        if (i2 == 1) {
            b((YYLinkApplyEntity) null);
        } else if (i2 == 2) {
            c((YYLinkApplyEntity) null);
            a((YYLinkApplyEntity) null);
        } else {
            f.a.m.a(getSeatAdapterData()).c(new f.a.a0.h() { // from class: e.t.a.h.f.a.q1
                @Override // f.a.a0.h
                public final Object apply(Object obj) {
                    return YYLinkSeatListView.this.b((List) obj);
                }
            }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new b());
        }
    }

    public final void a(int i2, List<YYLinkApplyEntity> list) {
        this.z = i2;
        setSeatAdapterData(list);
        if (i2 == 1) {
            this.f3990c.setVisibility(0);
            this.j.setVisibility(4);
            this.x.setVisibility(4);
            b(getAnchorEntityByDoubleLinkMode());
        } else if (i2 == 2) {
            this.f3990c.setVisibility(4);
            this.j.setVisibility(0);
            this.x.setVisibility(4);
            a(getAnchorEntityByDoubleLinkMode());
            c(getUserEntityByDoubleLinkMode());
        } else if (i2 == 4 || i2 == 8) {
            this.f3990c.setVisibility(4);
            this.j.setVisibility(4);
            this.x.setVisibility(0);
        }
    }

    public final void a(YYLinkApplyEntity yYLinkApplyEntity) {
        int i2 = 4;
        if (yYLinkApplyEntity == null) {
            GlideUtils.loadTargetToImage(this.f3989b, this.k, R$drawable.fq_ic_yy_link_sofa);
            this.l.setText(R$string.fq_text_list_empty_waiting);
            this.m.setVisibility(4);
            this.n.setVisibility(4);
            this.o.setVisibility(4);
            a(this.p, (YYLinkApplyEntity) null);
            return;
        }
        this.l.setText(b0.a(yYLinkApplyEntity.userName, 5));
        Context context = this.f3989b;
        GlideUtils.loadAvatar(context, this.k, yYLinkApplyEntity.userAvatar, 2, ContextCompat.getColor(context, R$color.fq_colorWhite));
        this.m.setText(yYLinkApplyEntity.likeCount);
        this.n.setVisibility(yYLinkApplyEntity.isMuteStatus() ? 0 : 4);
        ImageView imageView = this.o;
        if (yYLinkApplyEntity.isMuteStatus()) {
            i2 = 0;
        }
        imageView.setVisibility(i2);
        this.m.setVisibility(0);
    }

    public final void a(MicVoiceView micVoiceView, YYLinkApplyEntity yYLinkApplyEntity) {
        if (yYLinkApplyEntity == null) {
            micVoiceView.setVisibility(4);
            micVoiceView.c();
        } else if (!yYLinkApplyEntity.isSpeak || yYLinkApplyEntity.isMuteStatus() || TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
            micVoiceView.setVisibility(4);
            micVoiceView.c();
        } else {
            micVoiceView.setVisibility(0);
            micVoiceView.b();
        }
    }

    public final void a(MicVoiceView micVoiceView, boolean z) {
        if (z) {
            micVoiceView.setVisibility(0);
            micVoiceView.b();
            return;
        }
        micVoiceView.setVisibility(4);
        micVoiceView.c();
    }

    public final boolean a(String str) {
        return c() && TextUtils.equals(getAnchorEntityByDoubleLinkMode().userId, str);
    }

    public void a(final String str, final int i2) {
        f.a.m.a(getSeatAdapterData()).c(new f.a.a0.h() { // from class: e.t.a.h.f.a.h1
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return YYLinkSeatListView.a(str, i2, (List) obj);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new f(str, i2));
    }

    public static /* synthetic */ Boolean a(String str, int i2, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            YYLinkApplyEntity yYLinkApplyEntity = (YYLinkApplyEntity) it.next();
            if (TextUtils.equals(str, yYLinkApplyEntity.userId)) {
                yYLinkApplyEntity.nobilityType = i2;
            }
        }
        return true;
    }
}
