package com.slzhibo.library.ui.view.custom;

import android.annotation.SuppressLint;
import android.content.Context;
//import android.support.annotation.Nullable;
//import android.support.v4.view.ViewPager;
//import android.support.v7.widget.GridLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.view.dialog.LiveMoreDialog;
import com.slzhibo.library.ui.view.gift.giftpanel.ViewPagerAdapter;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class LiveMorePanelView {
    private final int columns = 4;
    private boolean isScrolling = false;
    private int lastValue = -1;
    private final Context mContext;
    private List<MenuEntity> mDatas;
    private final LinearLayout mDotsLayout;
    private final LayoutInflater mInflater;
    private ViewPagerAdapter mViewPagerAdapter;
    private final ViewPager mViewpager;
    private int mViewpagerPosition = 0;
    private List<View> mViews = new ArrayList();
    private LiveMoreDialog.OnMenuItemClickListener onItemClickListener;
    private final int rows = 2;

    /* access modifiers changed from: package-private */
    /* renamed from: com.slzhibo.library.ui.view.custom.LiveMorePanelView$1  reason: invalid class name */
    public class AnonymousClass1 implements Consumer<RecyclerView.Adapter> {
        public void accept(RecyclerView.Adapter adapter) throws Exception {
            adapter.notifyDataSetChanged();
        }
    }

    public LiveMorePanelView(Context context, ViewPager viewPager, LinearLayout linearLayout, List<MenuEntity> list) {
        this.mContext = context;
        this.mDatas = list;
        this.mInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        this.mViewpager = viewPager;
        this.mDotsLayout = linearLayout;
        initPortraitGift();
    }

    public void updateDataList(List<MenuEntity> list) {
        this.mDatas = list;
        this.mDotsLayout.removeAllViews();
        this.mViewpager.removeAllViews();
        initPortraitGift();
    }

    public void setOnItemClickListener(LiveMoreDialog.OnMenuItemClickListener onMenuItemClickListener) {
        this.onItemClickListener = onMenuItemClickListener;
    }

    public void notifyDataAdapterByPrivateMsgRedDot() {
        List<View> list = this.mViews;
        if (list != null && !list.isEmpty()) {
            Observable.fromIterable(this.mViews).flatMap(new Function<View, ObservableSource<RecyclerView.Adapter>>() {
                /* class com.slzhibo.library.ui.view.custom.LiveMorePanelView.AnonymousClass4 */

                public ObservableSource<RecyclerView.Adapter> apply(View view) throws Exception {
                    return Observable.just(((RecyclerView) view).getAdapter());
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<RecyclerView.Adapter>() {
                /* class com.slzhibo.library.ui.view.custom.LiveMorePanelView.AnonymousClass3 */

                public void accept(RecyclerView.Adapter adapter) throws Exception {
                    adapter.notifyDataSetChanged();
                }
            });
        }
    }

    @SuppressLint("WrongConstant")
    private void initPortraitGift() {
        if (this.mDatas == null) {
            this.mDatas = new ArrayList();
        }
        int pagerCount = getPagerCount(this.mDatas.size(), this.columns, this.rows);
        if (this.mViews == null) {
            this.mViews = new ArrayList();
        }
        this.mViews.clear();
        int i = 0;
        for (int i2 = 0; i2 < pagerCount; i2++) {
            this.mViews.add(viewPagerItem(this.mContext, i2, this.mDatas, this.columns, this.rows));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ConvertUtils.dp2px(6.0f), ConvertUtils.dp2px(6.0f));
            layoutParams.setMargins(8, 0, 8, 0);
            if (pagerCount > 1) {
                this.mDotsLayout.addView(dotsItem(i2), layoutParams);
            }
        }
        this.mViewPagerAdapter = new ViewPagerAdapter(this.mViews);
        this.mViewpager.setAdapter(this.mViewPagerAdapter);
        this.mViewpager.addOnPageChangeListener(new PageChangeListener(this, null));
        this.mViewpager.setCurrentItem(this.mViewpagerPosition);
        if (pagerCount > 1) {
            this.mDotsLayout.getChildAt(this.mViewpagerPosition).setSelected(true);
        }
        LinearLayout linearLayout = this.mDotsLayout;
        if (pagerCount <= 1) {
            i = 8;
        }
        linearLayout.setVisibility(i);
    }

    @SuppressLint({"InflateParams"})
    private ImageView dotsItem(int i) {
        ImageView imageView = (ImageView) this.mInflater.inflate(R.layout.fq_dot_image, (ViewGroup) null).findViewById(R.id.face_dot);
        imageView.setId(i);
        return imageView;
    }

    private View viewPagerItem(Context context, int i, List<MenuEntity> list, int i2, int i3) {
        RecyclerView recyclerView = (RecyclerView) ((LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE)).inflate(R.layout.fq_face_gridview, (ViewGroup) null).findViewById(R.id.chart_face_gv);
        recyclerView.setLayoutManager(new GridLayoutManager(context, i2));
        int i4 = i2 * i3;
        int i5 = i * i4;
        int i6 = i4 * (i + 1);
        if (i6 > list.size()) {
            i6 = list.size();
        }
        MoreAdapter moreAdapter = new MoreAdapter(this, new ArrayList(list.subList(i5, i6)));
        recyclerView.setAdapter(moreAdapter);
        moreAdapter.bindToRecyclerView(recyclerView);
        moreAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.custom.LiveMorePanelView.AnonymousClass5 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
                if (LiveMorePanelView.this.onItemClickListener != null) {
                    LiveMorePanelView.this.onItemClickListener.onItemClick(i, menuEntity);
                }
            }
        });
        return recyclerView;
    }

    private int getPagerCount(int i, int i2, int i3) {
        int i4 = i2 * i3;
        int i5 = i % i4;
        int i6 = i / i4;
        return i5 == 0 ? i6 : i6 + 1;
    }

    /* access modifiers changed from: private */
    public class PageChangeListener implements ViewPager.OnPageChangeListener {
        private PageChangeListener() {
        }

        /* synthetic */ PageChangeListener(LiveMorePanelView liveMorePanelView, AnonymousClass1 r2) {
            this();
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            if (LiveMorePanelView.this.isScrolling && LiveMorePanelView.this.lastValue <= i2 && LiveMorePanelView.this.lastValue >= i2) {
                int i3 = LiveMorePanelView.this.lastValue;
            }
            LiveMorePanelView.this.lastValue = i2;
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            LiveMorePanelView.this.mViewpagerPosition = i;
            for (int i2 = 0; i2 < LiveMorePanelView.this.mDotsLayout.getChildCount(); i2++) {
                LiveMorePanelView.this.mDotsLayout.getChildAt(i2).setSelected(false);
            }
            LiveMorePanelView.this.mDotsLayout.getChildAt(i).setSelected(true);
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            LiveMorePanelView liveMorePanelView = LiveMorePanelView.this;
            boolean z = i == 1;
            liveMorePanelView.isScrolling = z;
        }
    }

    /* access modifiers changed from: private */
    public class MoreAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
        public MoreAdapter(@Nullable LiveMorePanelView liveMorePanelView, List<MenuEntity> list) {
            super(R.layout.fq_item_grid_live_more_view, list);
        }

        /* access modifiers changed from: protected */
        @SuppressLint("WrongConstant")
        public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
            baseViewHolder.setText(R.id.tv_name, menuEntity.getMenuTitle());
            ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_dot);
            int i = 0;
            if (menuEntity.getMenuType() == 274) {
                if (!DBUtils.isUnReadBoolean()) {
                    i = 4;
                }
                imageView2.setVisibility(i);
            } else if (menuEntity.getMenuType() == 275) {
                if (!SysConfigInfoManager.getInstance().isEnableQMInteractRedDot()) {
                    i = 4;
                }
                imageView2.setVisibility(i);
            } else {
                imageView2.setVisibility(View.INVISIBLE);
            }
            if (menuEntity.getMenuType() == 273) {
                imageView.setImageResource(menuEntity.isSelected ? R.drawable.fq_ic_live_more_translate_selected : R.drawable.fq_ic_live_more_translate_def);
            } else {
                imageView.setImageResource(menuEntity.getMenuIcon());
            }
        }
    }
}
