package com.blmvl.blvl.activity;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentManager;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.AppContext;
import com.blmvl.blvl.activity.MainActivity;
import com.blmvl.blvl.bean.AppConfig;
import com.blmvl.blvl.bean.ConfigBean;
import com.blmvl.blvl.fragment.GameFragment;
import com.blmvl.blvl.fragment.HomeFragment;
import com.blmvl.blvl.fragment.MainVideoFeaturedFragment;
import com.blmvl.blvl.fragment.MineFragment;
import com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.ui.fragment.LiveHomeFragment;
import e.c.a.f.i0;
import e.c.a.f.w;
import e.c.a.i.d;
import e.c.a.k.b0;
import e.c.a.k.n;
import e.c.a.k.p;
import e.c.a.k.s;
import e.c.a.k.v;
import e.f.a.d.a0;
import e.f.a.d.g;
import e.f.a.d.m0;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class MainActivity extends AbsActivity {

    /* renamed from: e  reason: collision with root package name */
    public g f351e;

    /* renamed from: f  reason: collision with root package name */
    public ImageView f352f;

    /* renamed from: g  reason: collision with root package name */
    public ImageView f353g;

    /* renamed from: h  reason: collision with root package name */
    public FrameLayout f354h;

    /* renamed from: b  reason: collision with root package name */
    public long f348b = 0;

    /* renamed from: c  reason: collision with root package name */
    public List<String> f349c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public List<Integer> f350d = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public int f355i = 0;
    public boolean j = false;

    /* loaded from: classes.dex */
    public class b implements i0.a {
        public b() {
        }

        @Override // e.c.a.f.i0.a
        public void a() {
            MainActivity.this.U();
            AppCenterActivity.a(MainActivity.this);
        }

        @Override // e.c.a.f.i0.a
        public void c() {
            MainActivity.this.U();
        }
    }

    /* loaded from: classes.dex */
    public class c extends e.c.a.i.a {
        public c() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            MainActivity.this.V();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            MainActivity.this.V();
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            MainActivity.this.V();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                MainActivity.this.V();
            } catch (Exception e2) {
                e2.printStackTrace();
                MainActivity.this.V();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void B() {
        super.B();
        e.k.a.g b2 = e.k.a.g.b(this);
        b2.D();
        b2.a(true, R.color.white);
        b2.b(true, 0.2f);
        b2.c(R.color.white);
        b2.w();
    }

    public final void G() {
        this.f349c.add(n.a((int) R.string.str_home));
        this.f349c.add(n.a((int) R.string.featured));
        if (b0.D().y()) {
            this.f349c.add(n.a((int) R.string.live));
        }
        if (b0.D().C() == 1) {
            this.f349c.add(n.a((int) R.string.str_game));
        }
        this.f349c.add(n.a((int) R.string.mine));
        ArrayList arrayList = new ArrayList();
        arrayList.add(HomeFragment.newInstance());
        arrayList.add(MainVideoFeaturedFragment.newInstance());
        if (b0.D().y()) {
            arrayList.add(LiveHomeFragment.newInstance(false));
        }
        if (b0.D().C() == 1) {
            arrayList.add(GameFragment.b("/api/game/index", 2));
        }
        arrayList.add(MineFragment.newInstance());
        this.f350d.add(Integer.valueOf((int) R.drawable.ic_video_seletor));
        this.f350d.add(Integer.valueOf((int) R.drawable.ic_featured_seletor));
        if (b0.D().y()) {
            this.f350d.add(Integer.valueOf((int) R.drawable.ic_live_seletor));
        }
        if (b0.D().C() == 1) {
            this.f350d.add(Integer.valueOf((int) R.drawable.ic_game_seletor));
        }
        this.f350d.add(Integer.valueOf((int) R.drawable.ic_mine_seletor));
        this.f351e = new a(this, this, this.f349c, arrayList, this.f350d, getSupportFragmentManager());
    }

    public void N() {
        if (System.currentTimeMillis() - this.f348b > 2000) {
            m0.c(this, n.a((int) R.string.exit_app_hint));
            this.f348b = System.currentTimeMillis();
            return;
        }
        AppContext.a().b();
    }

    public final void Q() {
        try {
            ConfigBean config = AppConfig.getInstance().getConfig();
            if (config != null) {
                int maintainSwitch = config.getMaintainSwitch();
                String maintainTips = config.getMaintainTips();
                if (maintainSwitch != 1 || TextUtils.isEmpty(maintainTips)) {
                    U();
                } else {
                    i0 i0Var = new i0(this, maintainTips);
                    i0Var.a(new b());
                    p.a(this, i0Var);
                }
            } else {
                U();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            U();
        }
    }

    public final void R() {
        this.f352f = (ImageView) findViewById(R.id.img_game);
        this.f353g = (ImageView) findViewById(R.id.img_close);
        this.f353g.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.this.a(view);
            }
        });
        this.f354h = (FrameLayout) findViewById(R.id.layout_game);
        this.f354h.setVisibility(8);
        if (b0.D().C() == 1) {
            if (!(AppConfig.getInstance().getConfig() == null || AppConfig.getInstance().getConfig().getGame_float() == null || TextUtils.isEmpty(AppConfig.getInstance().getConfig().getGame_float().getIcon()))) {
                this.f354h.setVisibility(0);
                s.b(AppConfig.getInstance().getConfig().getGame_float().getIcon(), this.f352f, (int) R.drawable.bg_square_default);
            }
            this.f354h.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.h0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainActivity.this.b(view);
                }
            });
        }
    }

    public final void U() {
        try {
            ClipboardManager clipboardManager = (ClipboardManager) getSystemService("clipboard");
            if (clipboardManager.getPrimaryClip() != null) {
                ClipData primaryClip = clipboardManager.getPrimaryClip();
                if (primaryClip != null) {
                    int itemCount = primaryClip.getItemCount();
                    if (itemCount > 0) {
                        String str = "";
                        int i2 = 0;
                        while (true) {
                            if (i2 >= itemCount) {
                                break;
                            }
                            ClipData.Item itemAt = primaryClip.getItemAt(i2);
                            if (itemAt != null && !TextUtils.isEmpty(itemAt.getText())) {
                                String charSequence = itemAt.getText().toString();
                                if (!TextUtils.isEmpty(charSequence)) {
                                    if (!charSequence.startsWith("bluo_aff:")) {
                                        if (charSequence.startsWith("#") && charSequence.endsWith("#")) {
                                            str = charSequence.substring(1, charSequence.length() - 1);
                                            break;
                                        }
                                    } else {
                                        str = charSequence.substring(9);
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i2++;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            h(str);
                        } else {
                            V();
                        }
                    } else {
                        V();
                    }
                } else {
                    V();
                }
            } else {
                V();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            V();
        }
    }

    public final void V() {
        try {
            ConfigBean config = AppConfig.getInstance().getConfig();
            if (config != null && !TextUtils.isEmpty(config.getActivityImg())) {
                p.a(this, new w(this, config));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void h(String str) {
        d.d(str, new c());
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i2, KeyEvent keyEvent) {
        if (i2 != 4) {
            return super.onKeyDown(i2, keyEvent);
        }
        N();
        return true;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_main;
    }

    public /* synthetic */ void b(View view) {
        if (a0.a(this.f351e)) {
            this.f351e.c(this.f355i);
        }
    }

    public static void a(Context context) {
        e.f.a.d.s.a(context, MainActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        G();
        R();
        Q();
        SLLiveSDK.getSingleton().loadOperationActivityDialog(this);
        SLLiveSDK.getSingleton().initAnim();
        v.a("BL_MAIN_PAGE");
    }

    public /* synthetic */ void a(View view) {
        this.j = true;
        if (this.f354h.getVisibility() == 0) {
            this.f354h.setVisibility(8);
        }
    }

    /* loaded from: classes.dex */
    public class a extends g {

        /* renamed from: com.blmvl.blvl.activity.MainActivity$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0008a implements CommonPagerTitleView.b {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ImageView f357a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ TextView f358b;

            public C0008a(a aVar, ImageView imageView, TextView textView) {
                this.f357a = imageView;
                this.f358b = textView;
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void a(int i2, int i3) {
                this.f357a.setSelected(false);
                this.f358b.setSelected(false);
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void a(int i2, int i3, float f2, boolean z) {
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void b(int i2, int i3) {
                this.f357a.setSelected(true);
                this.f358b.setSelected(true);
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.b
            public void b(int i2, int i3, float f2, boolean z) {
            }
        }

        public a(Context context, Activity activity, List list, List list2, List list3, FragmentManager fragmentManager) {
            super(context, activity, list, list2, list3, fragmentManager);
        }

        @Override // e.f.a.d.g
        public e.f.b.a.e.c.a.d a(Context context, final int i2, ViewPager viewPager, List<String> list, List<Integer> list2) {
            CommonPagerTitleView commonPagerTitleView = new CommonPagerTitleView(context);
            View inflate = LayoutInflater.from(context).inflate(R.layout.view_main_bottom_tab, (ViewGroup) null);
            TextView textView = (TextView) inflate.findViewById(R.id.tv_tab);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.img_tab);
            ImageView imageView2 = (ImageView) inflate.findViewById(R.id.img_badge);
            textView.setText((CharSequence) MainActivity.this.f349c.get(i2));
            if (((String) MainActivity.this.f349c.get(i2)).equals(n.a((int) R.string.str_game))) {
                MainActivity.this.f355i = i2;
                imageView2.setVisibility(0);
            } else {
                imageView2.setVisibility(4);
            }
            textView.setTextColor(MainActivity.this.getResources().getColorStateList(R.color.main_tab_text_dark_selector));
            imageView.setImageResource(list2.get(i2).intValue());
            commonPagerTitleView.setContentView(inflate);
            commonPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.g0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.this.a(i2, view);
                }
            });
            commonPagerTitleView.setOnPagerTitleChangeListener(new C0008a(this, imageView, textView));
            return commonPagerTitleView;
        }

        @Override // e.f.a.d.g
        public boolean a() {
            return true;
        }

        @Override // e.f.a.d.g
        public void b(int i2) {
            super.b(i2);
            if (b0.D().C() == 1) {
                if (i2 == MainActivity.this.f355i) {
                    if (MainActivity.this.f354h.getVisibility() == 0) {
                        MainActivity.this.f354h.setVisibility(8);
                    }
                } else if (!MainActivity.this.j && MainActivity.this.f354h.getVisibility() == 8) {
                    if (AppConfig.getInstance().getConfig() == null || AppConfig.getInstance().getConfig().getGame_float() == null || TextUtils.isEmpty(AppConfig.getInstance().getConfig().getGame_float().getIcon())) {
                        MainActivity.this.f354h.setVisibility(8);
                    } else {
                        MainActivity.this.f354h.setVisibility(0);
                    }
                }
            }
            if (i2 == c() - 1) {
                e.k.a.g b2 = e.k.a.g.b(MainActivity.this);
                b2.D();
                b2.b(true, 0.8f);
                b2.c(R.color.white);
                b2.w();
                return;
            }
            e.k.a.g b3 = e.k.a.g.b(MainActivity.this);
            b3.D();
            b3.a(true, R.color.white);
            b3.b(true, 0.2f);
            b3.c(R.color.white);
            b3.w();
        }

        public /* synthetic */ void a(int i2, View view) {
            c(i2);
        }
    }
}
