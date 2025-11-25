package com.blmvl.blvl;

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

import com.blmvl.blvl.activity.AbsActivity;
import com.blmvl.blvl.bean.AppConfig;
import com.blmvl.blvl.bean.ConfigBean;
import com.blmvl.blvl.fragment.GameFragment;
import com.blmvl.blvl.fragment.HomeFragment;
import com.blmvl.blvl.fragment.MainVideoFeaturedFragment;
import com.blmvl.blvl.fragment.MineFragment;
//import com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;
import com.gyf.immersionbar.ImmersionBar;
//import com.slzhibo.library.SLLiveSDK;
//import com.slzhibo.library.ui.fragment.LiveHomeFragment;

//import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;

import java.util.ArrayList;
import java.util.List;

//import p068e.p104c.p105a.p106c.View$OnClickListenerC4007g0;
//import p068e.p104c.p105a.p106c.View$OnClickListenerC4011h0;
//import p068e.p104c.p105a.p106c.View$OnClickListenerC4015i0;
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

public class MainActivity extends AbsActivity {

    /* renamed from: b */
    public long f595b = 0;

    /* renamed from: c */
    public List<String> f596c = new ArrayList();

    /* renamed from: d */
    public List<Integer> f597d = new ArrayList();

    /* renamed from: e */
//    public ComViewPagerHelper f598e;

    /* renamed from: f */
    public ImageView f599f;

    /* renamed from: g */
    public ImageView f600g;

    /* renamed from: h */
    public FrameLayout f601h;

    /* renamed from: i */
    public int f602i = 0;

    /* renamed from: j */
    public boolean f603j = false;

    /* renamed from: com.blmvl.blvl.activity.MainActivity$b */
//    public class C0641b implements NoticeMsgDialog.AbstractC4135a {
//        public C0641b() {
//        }
//
//        @Override // p068e.p104c.p105a.p109f.NoticeMsgDialog.AbstractC4135a
//        /* renamed from: a */
//        public void mo11702a() {
//            MainActivity.this.mo11693U();
//            AppCenterActivity.m375a(MainActivity.this);
//        }
//
//        @Override // p068e.p104c.p105a.p109f.NoticeMsgDialog.AbstractC4135a
//        /* renamed from: c */
//        public void mo11703c() {
//            MainActivity.this.mo11693U();
//        }
//    }

    /* renamed from: com.blmvl.blvl.activity.MainActivity$c */
//    public class C0642c extends HttpCallback {
//        public C0642c() {
//        }
//
//        @Override // p068e.p104c.p105a.p112i.HttpCallback
//        public void onError() {
//            super.onError();
//            MainActivity.this.mo11694V();
//        }
//
//        @Override // p068e.p104c.p105a.p112i.HttpCallback
//        public void onException(int i, String str) {
//            super.onException(i, str);
//            MainActivity.this.mo11694V();
//        }
//
//        @Override // p068e.p104c.p105a.p112i.HttpCallback
//        public void onNetworkError() {
//            super.onNetworkError();
//            MainActivity.this.mo11694V();
//        }
//
//        @Override // p068e.p104c.p105a.p112i.HttpCallback
//        public void onSuccess(String str, String str2, boolean z, boolean z2) {
//            super.onSuccess(str, str2, z, z2);
//            try {
//                MainActivity.this.mo11694V();
//            } catch (Exception e) {
//                e.printStackTrace();
//                MainActivity.this.mo11694V();
//            }
//        }
//    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo11472B() {
        super.mo11472B();
//        ImmersionBar b = ImmersionBar.m20841b(this);
//        b.mo38186D();
//        b.mo38199a(true, R.color.white);
//        b.mo38207b(true, 0.2f);
//        b.mo38210c(R.color.white);
//        b.mo38239w();
    }

    /* renamed from: G */
    public final void mo11689G() {
//        this.f596c.add(CustomWordUtil.m15364a((int) R.string.str_home));
//        this.f596c.add(CustomWordUtil.m15364a((int) R.string.featured));
//        if (SpUtil.m15244D().mo34973y()) {
//            this.f596c.add(CustomWordUtil.m15364a((int) R.string.live));
//        }
//        if (SpUtil.m15244D().mo34915C() == 1) {
//            this.f596c.add(CustomWordUtil.m15364a((int) R.string.str_game));
//        }
//        this.f596c.add(CustomWordUtil.m15364a((int) R.string.mine));
//        ArrayList arrayList = new ArrayList();
//        arrayList.add(HomeFragment.newInstance());
//        arrayList.add(MainVideoFeaturedFragment.newInstance());
//        if (SpUtil.m15244D().mo34973y()) {
//            arrayList.add(LiveHomeFragment.newInstance(false));
//        }
//        if (SpUtil.m15244D().mo34915C() == 1) {
//            arrayList.add(GameFragment.m1617b("/api/game/index", 2));
//        }
//        arrayList.add(MineFragment.newInstance());
//        this.f597d.add(Integer.valueOf((int) R.drawable.ic_video_seletor));
//        this.f597d.add(Integer.valueOf((int) R.drawable.ic_featured_seletor));
//        if (SpUtil.m15244D().mo34973y()) {
//            this.f597d.add(Integer.valueOf((int) R.drawable.ic_live_seletor));
//        }
//        if (SpUtil.m15244D().mo34915C() == 1) {
//            this.f597d.add(Integer.valueOf((int) R.drawable.ic_game_seletor));
//        }
//        this.f597d.add(Integer.valueOf((int) R.drawable.ic_mine_seletor));
//        this.f598e = new C0639a(this, this, this.f596c, arrayList, this.f597d, getSupportFragmentManager());
    }

    /* renamed from: N */
    public void mo11690N() {
        if (System.currentTimeMillis() - this.f595b > 2000) {
//            ToastUtil.m15756c(this, CustomWordUtil.m15364a((int) R.string.exit_app_hint));
            this.f595b = System.currentTimeMillis();
            return;
        }
        AppContext.m327a().mo11464b();
    }

    /* renamed from: Q */
    public final void mo11691Q() {
        try {
            ConfigBean config = AppConfig.getInstance().getConfig();
            if (config != null) {
                int maintainSwitch = config.getMaintainSwitch();
                String maintainTips = config.getMaintainTips();
                if (maintainSwitch != 1 || TextUtils.isEmpty(maintainTips)) {
                    mo11693U();
                    return;
                }
//                NoticeMsgDialog i0Var = new NoticeMsgDialog(this, maintainTips);
//                i0Var.mo34732a(new C0641b());
//                DialogUtil.m15371a(this, i0Var);
                return;
            }
            mo11693U();
        } catch (Exception e) {
            e.printStackTrace();
            mo11693U();
        }
    }

    /* renamed from: R */
    public final void mo11692R() {
//        this.f599f = (ImageView) findViewById(R.id.img_game);
//        this.f600g = (ImageView) findViewById(R.id.img_close);
//        this.f600g.setOnClickListener(new View$OnClickListenerC4015i0(this));
//        this.f601h = (FrameLayout) findViewById(R.id.layout_game);
//        this.f601h.setVisibility(8);
//        if (SpUtil.m15244D().mo34915C() == 1) {
//            if (!(AppConfig.getInstance().getConfig() == null || AppConfig.getInstance().getConfig().getGame_float() == null || TextUtils.isEmpty(AppConfig.getInstance().getConfig().getGame_float().getIcon()))) {
//                this.f601h.setVisibility(0);
//                ImgLoader.m15403b(AppConfig.getInstance().getConfig().getGame_float().getIcon(), this.f599f, (int) R.drawable.bg_square_default);
//            }
//            this.f601h.setOnClickListener(new View$OnClickListenerC4011h0(this));
//        }
    }

    /* renamed from: U */
    public final void mo11693U() {
        try {
            ClipboardManager clipboardManager = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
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
                            i++;
                        }
                        if (!TextUtils.isEmpty(str)) {
//                            mo11697h(str);
                        } else {
                            mo11694V();
                        }
                    } else {
                        mo11694V();
                    }
                } else {
                    mo11694V();
                }
            } else {
                mo11694V();
            }
        } catch (Exception e) {
            e.printStackTrace();
            mo11694V();
        }
    }

    /* renamed from: V */
    public final void mo11694V() {
        try {
            ConfigBean config = AppConfig.getInstance().getConfig();
            if (config != null && !TextUtils.isEmpty(config.getActivityImg())) {
//                DialogUtil.m15371a(this, new ActivityAdDialog(this, config));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: h */
//    public final void mo11697h(String str) {
//        HttpUtil.m15116d(str, new C0642c());
//    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        mo11690N();
        return true;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo11483z() {
        return R.layout.activity_main;
    }

    /* renamed from: b */
    public /* synthetic */ void mo11696b(View view) {
//        if (ObjUtil.m15630a(this.f598e)) {
//            this.f598e.mo35162c(this.f602i);
//        }
    }

    /* renamed from: a */
    public static void m726a(Context context) {
//        IntentUtil.m15777a(context, MainActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo11475a(Bundle bundle) {
        mo11689G();
        mo11692R();
        mo11691Q();
//        SLLiveSDK.getSingleton().loadOperationActivityDialog(this);
//        SLLiveSDK.getSingleton().initAnim();
//        LogUtil.m15417a("BL_MAIN_PAGE");
    }

    /* renamed from: a */
    public /* synthetic */ void mo11695a(View view) {
        this.f603j = true;
//        if (this.f601h.getVisibility() == 0) {
//            this.f601h.setVisibility(8);
//        }
    }

    /* renamed from: com.blmvl.blvl.activity.MainActivity$a */
//    public class C0639a extends ComViewPagerHelper {
//
//        /* renamed from: com.blmvl.blvl.activity.MainActivity$a$a */
//        public class C0640a implements CommonPagerTitleView.AbstractC0922b {
//
//            /* renamed from: a */
//            public final /* synthetic */ ImageView f605a;
//
//            /* renamed from: b */
//            public final /* synthetic */ TextView f606b;
//
//            public C0640a(C0639a aVar, ImageView imageView, TextView textView) {
//                this.f605a = imageView;
//                this.f606b = textView;
//            }
//
//            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC0922b
//            /* renamed from: a */
//            public void mo11542a(int i, int i2) {
//                this.f605a.setSelected(false);
//                this.f606b.setSelected(false);
//            }
//
//            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC0922b
//            /* renamed from: a */
//            public void mo11543a(int i, int i2, float f, boolean z) {
//            }
//
//            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC0922b
//            /* renamed from: b */
//            public void mo11544b(int i, int i2) {
//                this.f605a.setSelected(true);
//                this.f606b.setSelected(true);
//            }
//
//            @Override // com.comod.view.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.AbstractC0922b
//            /* renamed from: b */
//            public void mo11545b(int i, int i2, float f, boolean z) {
//            }
//        }
//
//        public C0639a(Context context, Activity activity, List list, List list2, List list3, FragmentManager fragmentManager) {
//            super(context, activity, list, list2, list3, fragmentManager);
//        }
//
//        @Override // p068e.p131f.p132a.p136d.ComViewPagerHelper
//        /* renamed from: a */
//        public IPagerTitleView mo11615a(Context context, int i, ViewPager viewPager, List<String> list, List<Integer> list2) {
//            CommonPagerTitleView commonPagerTitleView = new CommonPagerTitleView(context);
//            View inflate = LayoutInflater.from(context).inflate(R.layout.view_main_bottom_tab, (ViewGroup) null);
//            TextView textView = (TextView) inflate.findViewById(R.id.tv_tab);
//            ImageView imageView = (ImageView) inflate.findViewById(R.id.img_tab);
//            ImageView imageView2 = (ImageView) inflate.findViewById(R.id.img_badge);
//            textView.setText((CharSequence) MainActivity.this.f596c.get(i));
//            if (((String) MainActivity.this.f596c.get(i)).equals(CustomWordUtil.m15364a((int) R.string.str_game))) {
//                MainActivity.this.f602i = i;
//                imageView2.setVisibility(0);
//            } else {
//                imageView2.setVisibility(4);
//            }
//            textView.setTextColor(MainActivity.this.getResources().getColorStateList(R.color.main_tab_text_dark_selector));
//            imageView.setImageResource(list2.get(i).intValue());
//            commonPagerTitleView.setContentView(inflate);
//            commonPagerTitleView.setOnClickListener(new View$OnClickListenerC4007g0(this, i));
//            commonPagerTitleView.setOnPagerTitleChangeListener(new C0640a(this, imageView, textView));
//            return commonPagerTitleView;
//        }
//
//        @Override // p068e.p131f.p132a.p136d.ComViewPagerHelper
//        /* renamed from: a */
//        public boolean mo11700a() {
//            return true;
//        }
//
//        @Override // p068e.p131f.p132a.p136d.ComViewPagerHelper
//        /* renamed from: b */
//        public void mo11701b(int i) {
//            super.mo11701b(i);
//            if (SpUtil.m15244D().mo34915C() == 1) {
//                if (i == MainActivity.this.f602i) {
//                    if (MainActivity.this.f601h.getVisibility() == 0) {
//                        MainActivity.this.f601h.setVisibility(8);
//                    }
//                } else if (!MainActivity.this.f603j && MainActivity.this.f601h.getVisibility() == 8) {
//                    if (AppConfig.getInstance().getConfig() == null || AppConfig.getInstance().getConfig().getGame_float() == null || TextUtils.isEmpty(AppConfig.getInstance().getConfig().getGame_float().getIcon())) {
//                        MainActivity.this.f601h.setVisibility(8);
//                    } else {
//                        MainActivity.this.f601h.setVisibility(0);
//                    }
//                }
//            }
//            if (i == mo35161c() - 1) {
//                ImmersionBar b = ImmersionBar.m20841b(MainActivity.this);
//                b.mo38186D();
//                b.mo38207b(true, 0.8f);
//                b.mo38210c(R.color.white);
//                b.mo38239w();
//                return;
//            }
//            ImmersionBar b2 = ImmersionBar.m20841b(MainActivity.this);
//            b2.mo38186D();
//            b2.mo38199a(true, R.color.white);
//            b2.mo38207b(true, 0.2f);
//            b2.mo38210c(R.color.white);
//            b2.mo38239w();
//        }

        /* renamed from: a */
        public /* synthetic */ void mo11699a(int i, View view) {
//            mo35162c(i);
//        }
    }
}