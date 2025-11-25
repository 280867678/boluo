package com.blmvl.blvl.activity;


import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;

import com.blmvl.blvl.AppContext;
import com.blmvl.blvl.bean.AppConfig;
import com.blmvl.blvl.bean.ConfigBean;
import com.blmvl.blvl.fragment.GameFragment;
import com.blmvl.blvl.fragment.HomeFragment;
import com.blmvl.blvl.fragment.MainVideoFeaturedFragment;
import com.blmvl.blvl.fragment.MineFragment;
import com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;
import com.example.blvl.R;
import com.gyf.immersionbar.ImmersionBar;
import com.hanbing.wltc.han;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.ui.fragment.LiveHomeFragment;

import java.util.ArrayList;
import java.util.List;


//import p068e.p104c.p105a.p109f.ActivityAdDialog;
//import p068e.p104c.p105a.p109f.NoticeMsgDialog;
//import p068e.p104c.p105a.p112i.HttpCallback;
//import p068e.p104c.p105a.p112i.HttpUtil;
//import p068e.p104c.p105a.p114k.CustomWordUtil;
//import p068e.p104c.p105a.p114k.DialogUtil;
//import p068e.p104c.p105a.p114k.ImgLoader;
//import p068e.p104c.p105a.p114k.LogUtil;
//import p068e.p104c.p105a.p114k.SpUtil;
//import p068e.p131f.p132a.p136d.ComViewPagerHelper;
//import p068e.p131f.p132a.p136d.IntentUtil;
//import p068e.p131f.p132a.p136d.ObjUtil;
//import p068e.p131f.p132a.p136d.ToastUtil;
//import p068e.p131f.p149b.p150a.p152e.p153c.p154a.IPagerTitleView;
//import p068e.p249k.p250a.ImmersionBar;


/* loaded from: classes4.dex */
public class MainActivity extends AbsActivity {

    /* renamed from: e */
    public ComViewPagerHelper f588e;

    /* renamed from: f */
    public ImageView f589f;

    /* renamed from: g */
    public ImageView f590g;

    /* renamed from: h */
    public FrameLayout f591h;

    /* renamed from: b */
    public long f585b = 0;

    /* renamed from: c */
    public List<String> f586c = new ArrayList();

    /* renamed from: d */
    public List<Integer> f587d = new ArrayList();

    /* renamed from: i */
    public int f592i = 0;

    /* renamed from: j */
    public boolean f593j = false;

    /* renamed from: com.blmvl.blvl.activity.MainActivity$b */
    /* loaded from: classes4.dex */
    public class C0651b implements NoticeMsgDialog.AbstractC4139a {
        public C0651b() {
        }

        @Override // p068e.p104c.p105a.p109f.NoticeMsgDialog.AbstractC4139a
        /* renamed from: a */
        public void mo9919a() {
            MainActivity.this.m21037U();
            AppCenterActivity.m21267a(MainActivity.this);
        }

        @Override // p068e.p104c.p105a.p109f.NoticeMsgDialog.AbstractC4139a
        /* renamed from: c */
        public void mo9918c() {
            MainActivity.this.m21037U();
        }
    }

    /* renamed from: com.blmvl.blvl.activity.MainActivity$c */
    /* loaded from: classes4.dex */
    public class C0652c extends HttpCallback {
        public C0652c() {
        }

        @Override // p068e.p104c.p105a.p112i.HttpCallback
        public void onError() {
            super.onError();
            MainActivity.this.m21036V();
        }

        @Override // p068e.p104c.p105a.p112i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            MainActivity.this.m21036V();
        }

        @Override // p068e.p104c.p105a.p112i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            MainActivity.this.m21036V();
        }

        @Override // p068e.p104c.p105a.p112i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                MainActivity.this.m21036V();
            } catch (Exception e) {
                e.printStackTrace();
                MainActivity.this.m21036V();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20622B() {
        super.mo20622B();
        ImmersionBar b = ImmersionBar.m5085b(this);
        b.m5112D();
        b.m5089a(true, R.color.white);
        b.m5082b(true, 0.2f);
        b.m5079c(R.color.white);
        b.m5052w();
    }

    /* renamed from: G */
    public final void m21041G() {
        this.f586c.add(CustomWordUtil.m9470a((int) R.string.str_home));
        this.f586c.add(CustomWordUtil.m9470a((int) R.string.featured));
        if (SpUtil.m9580D().m9522y()) {
            this.f586c.add(CustomWordUtil.m9470a((int) R.string.live));
        }
        if (SpUtil.m9580D().m9581C() == 1) {
            this.f586c.add(CustomWordUtil.m9470a((int) R.string.str_game));
        }
        this.f586c.add(CustomWordUtil.m9470a((int) R.string.mine));
        ArrayList arrayList = new ArrayList();
        arrayList.add(HomeFragment.newInstance());
        arrayList.add(MainVideoFeaturedFragment.newInstance());
        if (SpUtil.m9580D().m9522y()) {
            arrayList.add(LiveHomeFragment.newInstance(false));
        }
        if (SpUtil.m9580D().m9581C() == 1) {
            arrayList.add(GameFragment.m20458b("/api/game/index", 2));
        }
        arrayList.add(MineFragment.newInstance());
        this.f587d.add(Integer.valueOf((int) R.drawable.ic_video_seletor));
        this.f587d.add(Integer.valueOf((int) R.drawable.ic_featured_seletor));
        if (SpUtil.m9580D().m9522y()) {
            this.f587d.add(Integer.valueOf((int) R.drawable.ic_live_seletor));
        }
        if (SpUtil.m9580D().m9581C() == 1) {
            this.f587d.add(Integer.valueOf((int) R.drawable.ic_game_seletor));
        }
        this.f587d.add(Integer.valueOf((int) R.drawable.ic_mine_seletor));
        this.f588e = new C0649a(this, this, this.f586c, arrayList, this.f587d, getSupportFragmentManager());
    }

    /* renamed from: N */
    public void m21040N() {
        if (System.currentTimeMillis() - this.f585b > 2000) {
            ToastUtil.m9109c(this, CustomWordUtil.m9470a((int) R.string.exit_app_hint));
            this.f585b = System.currentTimeMillis();
            return;
        }
        AppContext.m21298a().m21297b();
    }

    /* renamed from: Q */
    public final void m21039Q() {
        try {
            ConfigBean config = AppConfig.getInstance().getConfig();
            if (config != null) {
                int maintainSwitch = config.getMaintainSwitch();
                String maintainTips = config.getMaintainTips();
                if (maintainSwitch != 1 || TextUtils.isEmpty(maintainTips)) {
                    m21037U();
                } else {
                    NoticeMsgDialog h0Var = new NoticeMsgDialog(this, maintainTips);
                    h0Var.m9921a(new C0651b());
                    DialogUtil.m9464a(this, h0Var);
                }
            } else {
                m21037U();
            }
        } catch (Exception e) {
            e.printStackTrace();
            m21037U();
        }
    }

    /* renamed from: R */
    public final void m21038R() {
        this.f589f = (ImageView) findViewById(R.id.img_game);
        this.f590g = (ImageView) findViewById(R.id.img_close);
        this.f590g.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.this.m21034a(view);
            }
        });
        this.f591h = (FrameLayout) findViewById(R.id.layout_game);
        this.f591h.setVisibility(8);
        if (SpUtil.m9580D().m9581C() == 1) {
            if (!(AppConfig.getInstance().getConfig() == null || AppConfig.getInstance().getConfig().getGame_float() == null || TextUtils.isEmpty(AppConfig.getInstance().getConfig().getGame_float().getIcon()))) {
                this.f591h.setVisibility(0);
                ImgLoader.m9431b(AppConfig.getInstance().getConfig().getGame_float().getIcon(), this.f589f, (int) R.drawable.bg_square_default);
            }
            this.f591h.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.h0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainActivity.this.m21031b(view);
                }
            });
        }
    }

    /* renamed from: U */
    public final void m21037U() {
        try {
            ClipboardManager clipboardManager = (ClipboardManager) getSystemService("clipboard");
            if (clipboardManager.getPrimaryClip() != null) {
                ClipData primaryClip = clipboardManager.getPrimaryClip();
                if (primaryClip != null) {
                    int itemCount = primaryClip.getItemCount();
                    if (itemCount > 0) {
                        String str = "";
                        int i = 0;
                        while (true) {
                            if (i >= itemCount) {
                                break;
                            }
                            ClipData.Item itemAt = primaryClip.getItemAt(i);
                            if (itemAt != null) {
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
                            i++;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            m21025h(str);
                        } else {
                            m21036V();
                        }
                    } else {
                        m21036V();
                    }
                } else {
                    m21036V();
                }
            } else {
                m21036V();
            }
        } catch (Exception e) {
            e.printStackTrace();
            m21036V();
        }
    }

    /* renamed from: V */
    public final void m21036V() {
        try {
            ConfigBean config = AppConfig.getInstance().getConfig();
            if (config != null && !TextUtils.isEmpty(config.getActivityImg())) {
                DialogUtil.m9464a(this, new ActivityAdDialog(this, config));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: h */
    public final void m21025h(String str) {
        HttpUtil.m9709d(str, new C0652c());
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        m21040N();
        return true;
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        han.diaoyon(this);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20590z() {
        return R.layout.activity_main;
    }

    /* renamed from: b */
    public /* synthetic */ void m21031b(View view) {
        if (ObjUtil.m9231a(this.f588e)) {
            this.f588e.m9152c(this.f592i);
        }
    }

    /* renamed from: a */
    public static void m21035a(Context context) {
        IntentUtil.m9088a(context, MainActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20594a(Bundle bundle) {
        m21041G();
        m21038R();
        m21039Q();
        SLLiveSDK.getSingleton().loadOperationActivityDialog(this);
        SLLiveSDK.getSingleton().initAnim();
        LogUtil.m9417a("BL_MAIN_PAGE");
    }

    /* renamed from: a */
    public /* synthetic */ void m21034a(View view) {
        this.f593j = true;
        if (this.f591h.getVisibility() == 0) {
            this.f591h.setVisibility(8);
        }
    }

    /* renamed from: com.blmvl.blvl.activity.MainActivity$a */
    /* loaded from: classes4.dex */
    public class C0649a extends ComViewPagerHelper {

        /* renamed from: com.blmvl.blvl.activity.MainActivity$a$a */
        /* loaded from: classes4.dex */
        public class C0650a implements CommonPagerTitleView.AbstractC0930b {

            /* renamed from: a */
            public final /* synthetic */ ImageView f595a;

            /* renamed from: b */
            public final /* synthetic */ TextView f596b;

            public C0650a(C0649a aVar, ImageView imageView, TextView textView) {
                this.f595a = imageView;
                this.f596b = textView;
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC0930b
            /* renamed from: a */
            public void mo19972a(int i, int i2) {
                this.f595a.setSelected(false);
                this.f596b.setSelected(false);
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC0930b
            /* renamed from: a */
            public void mo19971a(int i, int i2, float f, boolean z) {
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC0930b
            /* renamed from: b */
            public void mo19970b(int i, int i2) {
                this.f595a.setSelected(true);
                this.f596b.setSelected(true);
            }

            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC0930b
            /* renamed from: b */
            public void mo19969b(int i, int i2, float f, boolean z) {
            }
        }

        public C0649a(Context context, Activity activity, List list, List list2, List list3, FragmentManager fragmentManager) {
            super(context, activity, list, list2, list3, fragmentManager);
        }

        @Override // p068e.p131f.p132a.p136d.ComViewPagerHelper
        /* renamed from: a */
        public IPagerTitleView mo9160a(Context context, final int i, ViewPager viewPager, List<String> list, List<Integer> list2) {
            CommonPagerTitleView commonPagerTitleView = new CommonPagerTitleView(context);
            View inflate = LayoutInflater.from(context).inflate(R.layout.view_main_bottom_tab, (ViewGroup) null);
            TextView textView = (TextView) inflate.findViewById(R.id.tv_tab);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.img_tab);
            ImageView imageView2 = (ImageView) inflate.findViewById(R.id.img_badge);
            textView.setText((CharSequence) MainActivity.this.f586c.get(i));
            if (((String) MainActivity.this.f586c.get(i)).equals(CustomWordUtil.m9470a((int) R.string.str_game))) {
                MainActivity.this.f592i = i;
                imageView2.setVisibility(0);
            } else {
                imageView2.setVisibility(4);
            }
            textView.setTextColor(MainActivity.this.getResources().getColorStateList(R.color.main_tab_text_dark_selector));
            imageView.setImageResource(list2.get(i).intValue());
            commonPagerTitleView.setContentView(inflate);
            commonPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.g0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MainActivity.C0649a.this.m21024a(i, view);
                }
            });
            commonPagerTitleView.setOnPagerTitleChangeListener(new C0650a(this, imageView, textView));
            return commonPagerTitleView;
        }

        @Override // p068e.p131f.p132a.p136d.ComViewPagerHelper
        /* renamed from: a */
        public boolean mo9164a() {
            return true;
        }

        @Override // p068e.p131f.p132a.p136d.ComViewPagerHelper
        /* renamed from: b */
        public void mo9155b(int i) {
            super.mo9155b(i);
            if (SpUtil.m9580D().m9581C() == 1) {
                if (i == MainActivity.this.f592i) {
                    if (MainActivity.this.f591h.getVisibility() == 0) {
                        MainActivity.this.f591h.setVisibility(8);
                    }
                } else if (!MainActivity.this.f593j && MainActivity.this.f591h.getVisibility() == 8) {
                    if (AppConfig.getInstance().getConfig() == null || AppConfig.getInstance().getConfig().getGame_float() == null || TextUtils.isEmpty(AppConfig.getInstance().getConfig().getGame_float().getIcon())) {
                        MainActivity.this.f591h.setVisibility(8);
                    } else {
                        MainActivity.this.f591h.setVisibility(0);
                    }
                }
            }
            if (i == m9153c() - 1) {
                ImmersionBar b = ImmersionBar.m5085b(MainActivity.this);
                b.m5112D();
                b.m5082b(true, 0.8f);
                b.m5079c(R.color.white);
                b.m5052w();
                return;
            }
            ImmersionBar b2 = ImmersionBar.m5085b(MainActivity.this);
            b2.m5112D();
            b2.m5089a(true, R.color.white);
            b2.m5082b(true, 0.2f);
            b2.m5079c(R.color.white);
            b2.m5052w();
        }

        /* renamed from: a */
        public /* synthetic */ void m21024a(int i, View view) {
            m9152c(i);
        }
    }
}