package com.slzhibo.library.ui.view.custom;

import android.annotation.SuppressLint;
import android.content.Context;
//import android.support.annotation.Nullable;
//import android.support.v4.view.ViewPager;
//import android.support.v7.widget.GridLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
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
//import com.slzhibo.library.R.drawable;
//import com.slzhibo.library.R.id;
//import com.slzhibo.library.R.layout;
//import com.slzhibo.library.R.string;
import com.slzhibo.library.R;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.ui.view.dialog.ComponentsDialog;
import com.slzhibo.library.ui.view.gift.giftpanel.ViewPagerAdapter;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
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

public class ComponentsPanelControl {
    private final int columns = 4;
    private boolean isScrolling = false;
    private int lastValue = -1;
    private final Context mContext;
    private List<ComponentsEntity> mDatas;
    private final LinearLayout mDotsLayout;
    private final LayoutInflater mInflater;
    private ViewPagerAdapter mViewPagerAdapter;
    private final ViewPager mViewpager;
    private int mViewpagerPosition = 0;
    private List<View> mViews = new ArrayList();
    private ComponentsDialog.OnGameItemClickListener onItemClickListener;
    private final int rows = 2;

    public ComponentsPanelControl(Context context, ViewPager viewPager, LinearLayout linearLayout, List<ComponentsEntity> list) {
        this.mContext = context;
        this.mDatas = list;
        this.mInflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        this.mViewpager = viewPager;
        this.mDotsLayout = linearLayout;
        if (list != null && !list.isEmpty()) {
            initPortraitGift();
        }
    }

    public void updateDataList(List<ComponentsEntity> list) {
        this.mDatas = list;
        this.mDotsLayout.removeAllViews();
        this.mViewpager.removeAllViews();
        initPortraitGift();
    }

    public void notifyDataAdapter(final boolean z) {
        List<View> list = this.mViews;
        if (list != null && !list.isEmpty()) {
            Observable.fromIterable(this.mViews).flatMap(new Function<View, ObservableSource<RecyclerView.Adapter>>() {
                /* class com.slzhibo.library.ui.view.custom.ComponentsPanelControl.AnonymousClass2 */

                public ObservableSource<RecyclerView.Adapter> apply(View view) throws Exception {
                    RecyclerView.Adapter adapter = ((RecyclerView) view).getAdapter();
                    if (adapter instanceof GameAdapter) {
                        for (ComponentsEntity componentsEntity : ((GameAdapter) adapter).getData()) {
                            if (componentsEntity.isCacheLotteryComponents()) {
                                componentsEntity.isRedDot = z;
                            } else {
                                componentsEntity.isRedDot = false;
                            }
                        }
                    }
                    return Observable.just(adapter);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<RecyclerView.Adapter>() {
                /* class com.slzhibo.library.ui.view.custom.ComponentsPanelControl.AnonymousClass1 */

                public void accept(RecyclerView.Adapter adapter) throws Exception {
                    adapter.notifyDataSetChanged();
                }
            });
        }
    }

    public void setOnItemClickListener(ComponentsDialog.OnGameItemClickListener onGameItemClickListener) {
        this.onItemClickListener = onGameItemClickListener;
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
        this.mViewpager.addOnPageChangeListener(new PageChangeListener());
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

    private View viewPagerItem(Context context, int i, List<ComponentsEntity> list, int i2, int i3) {
        RecyclerView recyclerView = (RecyclerView) ((LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE)).inflate(R.layout.fq_face_gridview, (ViewGroup) null).findViewById(R.id.chart_face_gv);
        recyclerView.setLayoutManager(new GridLayoutManager(context, i2));
        int i4 = i2 * i3;
        int i5 = i * i4;
        int i6 = i4 * (i + 1);
        if (i6 > list.size()) {
            i6 = list.size();
        }
        GameAdapter gameAdapter = new GameAdapter(this, new ArrayList(list.subList(i5, i6)));
        recyclerView.setAdapter(gameAdapter);
        gameAdapter.bindToRecyclerView(recyclerView);
        gameAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.custom.ComponentsPanelControl.AnonymousClass3 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                ComponentsEntity componentsEntity = (ComponentsEntity) baseQuickAdapter.getItem(i);
                if (ComponentsPanelControl.this.onItemClickListener != null) {
                    ComponentsPanelControl.this.onItemClickListener.onItemClick(i, componentsEntity);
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

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            if (ComponentsPanelControl.this.isScrolling && ComponentsPanelControl.this.lastValue <= i2 && ComponentsPanelControl.this.lastValue >= i2) {
                int i3 = ComponentsPanelControl.this.lastValue;
            }
            ComponentsPanelControl.this.lastValue = i2;
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            ComponentsPanelControl.this.mViewpagerPosition = i;
            for (int i2 = 0; i2 < ComponentsPanelControl.this.mDotsLayout.getChildCount(); i2++) {
                ComponentsPanelControl.this.mDotsLayout.getChildAt(i2).setSelected(false);
            }
            ComponentsPanelControl.this.mDotsLayout.getChildAt(i).setSelected(true);
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            ComponentsPanelControl componentsPanelControl = ComponentsPanelControl.this;
            boolean z = i == 1;
            componentsPanelControl.isScrolling = z;
        }
    }

    /* access modifiers changed from: private */
    public class GameAdapter extends BaseQuickAdapter<ComponentsEntity, BaseViewHolder> {
        public GameAdapter(@Nullable ComponentsPanelControl componentsPanelControl, List<ComponentsEntity> list) {
            super(R.layout.fq_item_grid_game_view, list);
        }

        /* access modifiers changed from: protected */
        @SuppressLint("WrongConstant")
        public void convert(BaseViewHolder baseViewHolder, ComponentsEntity componentsEntity) {
            baseViewHolder.setText(R.id.tv_name, StringUtils.formatStrLen(componentsEntity.name, 7));
            ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_dot);
            int i = 4;
            if (!componentsEntity.isCacheLotteryComponents() || !TextUtils.equals(componentsEntity.name, this.mContext.getString(R.string.fq_lottery_menu))) {
                imageView2.setVisibility(View.INVISIBLE);
                GlideUtils.loadImage(this.mContext, imageView, componentsEntity.imgUrl, R.drawable.fq_ic_live_game_placeholder);
                return;
            }
            GlideUtils.loadTargetToImage(this.mContext, imageView, R.drawable.fq_ic_lottery);
            if (componentsEntity.isRedDot) {
                i = 0;
            }
            imageView2.setVisibility(i);
        }
    }
}
