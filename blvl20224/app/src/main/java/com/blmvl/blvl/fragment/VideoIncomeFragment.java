package com.blmvl.blvl.fragment;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.activity.BecomeVideoMakerActivity;
import com.blmvl.blvl.activity.VideoMakerApplySubmitResultActivity;
import com.blmvl.blvl.activity.VideoMakerHomePageActivity;
import com.blmvl.blvl.activity.WithdrawActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.bean.VideoIncomeInfoBean;
import com.blmvl.blvl.fragment.VideoIncomeFragment;
import com.comod.baselib.adapter.CommonPagerAdapter;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.view.CustomTextView;
import com.comod.baselib.view.MyViewPager;
import com.comod.view.magicindicator.MagicIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.comod.view.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import com.comod.view.magicindicator.buildins.commonnavigator.titles.ClipPagerTitleView;
import e.c.a.k.n;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.f.a.d.s;
import e.f.b.a.e.c.a.c;
import e.f.b.a.e.c.a.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.pzyhe.gdlrup.R;

/* loaded from: classes.dex */
public class VideoIncomeFragment extends AbsLazyFragment implements View.OnClickListener {

    /* renamed from: e  reason: collision with root package name */
    public MagicIndicator f898e;

    /* renamed from: f  reason: collision with root package name */
    public MyViewPager f899f;

    /* renamed from: g  reason: collision with root package name */
    public List<String> f900g = null;

    /* renamed from: h  reason: collision with root package name */
    public LinearLayout f901h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f902i;
    public CustomTextView j;
    public CustomTextView k;
    public VideoIncomeInfoBean l;
    public TextView m;
    public TextView n;
    public LinearLayout o;
    public TextView p;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            if (!TextUtils.isEmpty(str)) {
                m0.c(VideoIncomeFragment.this.getContext(), str);
            }
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str)) {
                    VideoIncomeFragment.this.l = (VideoIncomeInfoBean) JSON.parseObject(str, VideoIncomeInfoBean.class);
                    if (VideoIncomeFragment.this.l != null) {
                        VideoIncomeFragment.this.f902i.setText(String.valueOf(VideoIncomeFragment.this.l.getScore()));
                        VideoIncomeFragment.this.j.setText(String.valueOf(VideoIncomeFragment.this.l.getScore_total()));
                        VideoIncomeFragment.this.k.setText(String.valueOf(VideoIncomeFragment.this.l.getToday_score()));
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends e.f.b.a.e.c.a.a {
        public b() {
        }

        @Override // e.f.b.a.e.c.a.a
        public int a() {
            if (VideoIncomeFragment.this.f900g == null) {
                return 0;
            }
            return VideoIncomeFragment.this.f900g.size();
        }

        @Override // e.f.b.a.e.c.a.a
        public d a(Context context, final int i2) {
            ClipPagerTitleView clipPagerTitleView = new ClipPagerTitleView(context);
            clipPagerTitleView.setText((String) VideoIncomeFragment.this.f900g.get(i2));
            clipPagerTitleView.setTextSize(e.f.b.a.e.b.a((Context) Objects.requireNonNull(VideoIncomeFragment.this.getContext()), 13.0d));
            clipPagerTitleView.setTextColor(VideoIncomeFragment.this.getResources().getColor(R.color.color_80));
            clipPagerTitleView.setClipColor(VideoIncomeFragment.this.getResources().getColor(R.color.white));
            clipPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.n0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    b.this.a(i2, view);
                }
            });
            return clipPagerTitleView;
        }

        public /* synthetic */ void a(int i2, View view) {
            VideoIncomeFragment.this.f899f.setCurrentItem(i2);
        }

        @Override // e.f.b.a.e.c.a.a
        public c a(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
            linePagerIndicator.setLineHeight(context.getResources().getDimension(R.dimen.dimen_30dp));
            linePagerIndicator.setRoundRadius(e.f.b.a.e.b.a(context, 5.0d));
            linePagerIndicator.setColors(Integer.valueOf(VideoIncomeFragment.this.getResources().getColor(R.color.color_d7ab64)));
            return linePagerIndicator;
        }
    }

    public static VideoIncomeFragment newInstance() {
        return new VideoIncomeFragment();
    }

    public final void A() {
        e.c.a.i.d.v(new a());
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        b(view);
        w();
        v();
        x();
        A();
        v.a("BL_VIDEO_INCOME_PAGE");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            if (this.l != null) {
                WithdrawActivity.a(getContext(), 1, JSON.toJSONString(this.l));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    public int r() {
        return R.layout.fragment_video_income;
    }

    public final void v() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(LatestWorkIncomeFragment.newInstance());
        arrayList.add(HottestWorkIncomeFragment.newInstance());
        this.f899f.setAdapter(new CommonPagerAdapter(getChildFragmentManager(), arrayList));
    }

    public final void w() {
        this.f900g = new ArrayList();
        this.f900g.add(n.a((int) R.string.str_latest_work_income));
        this.f900g.add(n.a((int) R.string.str_hottest_work_income));
    }

    public final void x() {
        try {
            CommonNavigator commonNavigator = new CommonNavigator(getContext());
            commonNavigator.setAdapter(new b());
            this.f898e.setNavigator(commonNavigator);
            e.f.b.a.c.a(this.f898e, this.f899f);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b(View view) {
        this.f898e = (MagicIndicator) view.findViewById(R.id.indicator);
        this.f898e.setBackgroundResource(R.drawable.bg_income_indicator);
        this.f899f = (MyViewPager) view.findViewById(R.id.viewPager);
        this.f901h = (LinearLayout) view.findViewById(R.id.layout_withdraw);
        this.f901h.setOnClickListener(this);
        this.f902i = (CustomTextView) view.findViewById(R.id.tv_balance);
        this.j = (CustomTextView) view.findViewById(R.id.tv_total_income);
        this.k = (CustomTextView) view.findViewById(R.id.tv_today_income);
        this.m = (TextView) view.findViewById(R.id.tv_mul);
        this.n = (TextView) view.findViewById(R.id.tv_level);
        this.o = (LinearLayout) view.findViewById(R.id.layout_become_video_maker);
        UserBean user = AppUser.getInstance().getUser();
        if (user != null) {
            this.o.setVisibility(0);
            final int auth_status = user.getAuth_status();
            if (auth_status == 4) {
                this.m.setText(String.format("您好，%s", user.getNickname()));
                this.n.setText(String.format("UP主等級LV%s", Integer.valueOf(user.getAuth_level())));
            } else {
                this.m.setText("成為菠蘿UP主，流量更多分成更高");
                this.n.setText("");
            }
            this.o.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.g.o0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    VideoIncomeFragment.this.a(auth_status, view2);
                }
            });
        } else {
            this.o.setVisibility(8);
        }
        this.p = (TextView) view.findViewById(R.id.tv_income_balance_hint);
        this.p.setText("收入餘額(菠蘿幣)");
    }

    public /* synthetic */ void a(int i2, View view) {
        if (i2 == 4) {
            s.a(getContext(), VideoMakerHomePageActivity.class);
        } else if (i2 == 0 || i2 == 2) {
            s.a(getContext(), BecomeVideoMakerActivity.class);
        } else if (i2 == 1 || i2 == 3) {
            s.a(getContext(), VideoMakerApplySubmitResultActivity.class);
        }
    }
}
