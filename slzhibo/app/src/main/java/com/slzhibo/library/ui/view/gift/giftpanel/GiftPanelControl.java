package com.slzhibo.library.ui.view.gift.giftpanel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.ui.view.divider.RVDividerGiftAdapter;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class GiftPanelControl {
    private GiftClickListener giftClickListener;
    private volatile boolean isBluetoothConnection;
    private boolean isVideoCallMode;
    private Context mContext;
    private List<GiftDownloadItemEntity> mDatas;
    private LinearLayout mDotsLayout;
    private LayoutInflater mInflater;
    private ViewPagerAdapter mViewPagerAdapter;
    private ViewPager mViewpager;
    private int columns = 4;
    private int rows = 2;
    private List<View> mViews = new ArrayList();
    private boolean isScrolling = false;
    private int lastValue = -1;
    private int mViewpagerPosition = 0;

    /* loaded from: classes11.dex */
    public interface GiftClickListener {
        void onClick(int[] iArr, GiftDownloadItemEntity giftDownloadItemEntity);

        void onItemLongClick(GiftDownloadItemEntity giftDownloadItemEntity);

        void onThermometerBombCallback();
    }

    public GiftPanelControl(Context context, ViewPager viewPager, LinearLayout linearLayout, List<GiftDownloadItemEntity> list, boolean z, boolean z2) {
        this.mContext = context;
        this.mDatas = list;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.mViewpager = viewPager;
        this.mDotsLayout = linearLayout;
        this.isBluetoothConnection = z;
        this.isVideoCallMode = z2;
        initPortraitGift();
    }

    public void updateGiftList(List<GiftDownloadItemEntity> list, boolean z) {
        this.mDatas = list;
        this.isBluetoothConnection = z;
        this.mDotsLayout.removeAllViews();
        this.mViewpager.removeAllViews();
        initPortraitGift();
    }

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

    private View viewPagerItem(Context context, int i, List<GiftDownloadItemEntity> list, int i2, int i3) {
        RecyclerView.ItemDecoration rVDividerGiftAdapter = new RVDividerGiftAdapter(context, R.color.fq_view_divider_color66);
        RecyclerView recyclerView = (RecyclerView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.fq_face_gridview, (ViewGroup) null).findViewById(R.id.chart_face_gv);
        recyclerView.setLayoutManager(new GridLayoutManager(context, i2));
        recyclerView.addItemDecoration(rVDividerGiftAdapter);
        int i4 = i2 * i3;
        int i5 = i * i4;
        int i6 = i4 * (i + 1);
        if (i6 > list.size()) {
            i6 = list.size();
        }
        ArrayList arrayList = new ArrayList(list.subList(i5, i6));
        ((DefaultItemAnimator) recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        final GiftAdapter giftAdapter = new GiftAdapter(arrayList, this.isBluetoothConnection, this.isVideoCallMode);
        recyclerView.setAdapter(giftAdapter);
        giftAdapter.bindToRecyclerView(recyclerView);
        giftAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.slzhibo.library.ui.view.gift.giftpanel.-$$Lambda$GiftPanelControl$IJhtFi6NZxbAl5nsuCmfBYC6-CY
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                GiftPanelControl.this.lambda$viewPagerItem$0$GiftPanelControl(giftAdapter, baseQuickAdapter, view, i7);
            }
        });
        giftAdapter.setOnItemLongClickListener(new BaseQuickAdapter.OnItemLongClickListener() { // from class: com.slzhibo.library.ui.view.gift.giftpanel.GiftPanelControl.1
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemLongClickListener
            public boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) baseQuickAdapter.getItem(i7);
                if (giftDownloadItemEntity == null || giftDownloadItemEntity.isStayTuned) {
                    return true;
                }
                if (GiftPanelControl.this.giftClickListener == null) {
                    return false;
                }
                GiftPanelControl.this.giftClickListener.onItemLongClick(giftDownloadItemEntity);
                return true;
            }
        });
        return recyclerView;
    }

    public /* synthetic */ void lambda$viewPagerItem$0$GiftPanelControl(GiftAdapter giftAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) baseQuickAdapter.getItem(i);
        if (giftDownloadItemEntity != null && !giftDownloadItemEntity.isStayTuned) {
            clearSelectedPosition();
            giftAdapter.setSelectedPosition(i);
            GiftClickListener giftClickListener = this.giftClickListener;
            if (giftClickListener != null) {
                giftClickListener.onClick(iArr, giftDownloadItemEntity);
            }
        }
    }

    public void updateThermometerScale(String str, boolean z) {
        try {
            GiftDownloadItemEntity findGiftEntityById = findGiftEntityById(str);
            if (findGiftEntityById != null) {
                if (!z) {
                    findGiftEntityById.currentSendTotalNum = "0";
                }
                findGiftEntityById.showThermometer = z;
                int string2int = NumberUtils.string2int(findGiftEntityById.boomModeNum, 0);
                int string2int2 = NumberUtils.string2int(findGiftEntityById.currentSendTotalNum, 0) + 1;
                findGiftEntityById.currentSendTotalNum = String.valueOf(string2int2);
                if (string2int2 >= string2int) {
                    if (string2int2 == string2int) {
                        findGiftEntityById.currentSendTotalNum = String.valueOf(string2int);
                        if (this.giftClickListener != null) {
                            findGiftEntityById.isBoom = true;
                            this.giftClickListener.onThermometerBombCallback();
                        }
                    } else {
                        findGiftEntityById.currentSendTotalNum = "1";
                    }
                }
                notifySingleGift(findGiftEntityById);
            }
        } catch (Exception unused) {
        }
    }

    public void updateBluetoothConnectionStatus(final boolean z) {
        this.isBluetoothConnection = z;
        List<View> list = this.mViews;
        if (list != null && !list.isEmpty()) {
            Observable.fromIterable(this.mViews).flatMap(new Function<View, ObservableSource<GiftAdapter>>() { // from class: com.slzhibo.library.ui.view.gift.giftpanel.GiftPanelControl.3
                public ObservableSource<GiftAdapter> apply(View view) throws Exception {
                    if (!(view instanceof RecyclerView)) {
                        return null;
                    }
                    GiftAdapter giftAdapter = (GiftAdapter) ((RecyclerView) view).getAdapter();
                    giftAdapter.setBluetoothConnection(z);
                    return Observable.just(giftAdapter);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<GiftAdapter>() { // from class: com.slzhibo.library.ui.view.gift.giftpanel.GiftPanelControl.2
                public void accept(GiftAdapter giftAdapter) {
                    if (giftAdapter != null) {
                        giftAdapter.notifyDataSetChanged();
                    }
                }
            });
        }
    }

    private int getPagerCount(int i, int i2, int i3) {
        int i4 = i2 * i3;
        int i5 = i % i4;
        int i6 = i / i4;
        return i5 == 0 ? i6 : i6 + 1;
    }

    public void setGiftClickListener(GiftClickListener giftClickListener) {
        this.giftClickListener = giftClickListener;
    }

    private void clearSelectedPosition() {
        for (View view : this.mViews) {
            if (view instanceof RecyclerView) {
                RecyclerView.Adapter adapter = ((RecyclerView) view).getAdapter();
                if (adapter instanceof GiftAdapter) {
                    ((GiftAdapter) adapter).clearSelectedPosition();
                }
            }
        }
    }

    public GiftDownloadItemEntity findGiftEntityById(String str) {
        List<GiftDownloadItemEntity> list = this.mDatas;
        if (list == null) {
            return null;
        }
        for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
            if (TextUtils.equals(giftDownloadItemEntity.markId, str)) {
                return giftDownloadItemEntity;
            }
        }
        return null;
    }

    public void notifySingleGift(GiftDownloadItemEntity giftDownloadItemEntity) {
        List<View> list = this.mViews;
        if (list != null) {
            for (View view : list) {
                if (view instanceof RecyclerView) {
                    RecyclerView.Adapter adapter = ((RecyclerView) view).getAdapter();
                    if (adapter instanceof GiftAdapter) {
                        GiftAdapter giftAdapter = (GiftAdapter) adapter;
                        int indexOf = giftAdapter.getData().indexOf(giftDownloadItemEntity);
                        if (indexOf > -1) {
                            giftAdapter.setData(indexOf, giftDownloadItemEntity);
                            return;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }

    public void onDestroy() {
        setGiftClickListener(null);
        List<GiftDownloadItemEntity> list = this.mDatas;
        if (list != null) {
            list.clear();
        }
        List<View> list2 = this.mViews;
        if (list2 != null) {
            list2.clear();
        }
        ViewPagerAdapter viewPagerAdapter = this.mViewPagerAdapter;
        if (viewPagerAdapter != null) {
            viewPagerAdapter.notifyDataSetChanged();
        }
        if (this.mContext != null) {
            this.mContext = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes11.dex */
    public class PageChangeListener implements ViewPager.OnPageChangeListener {
        private boolean left;
        private boolean right;

        private PageChangeListener() {
            this.left = false;
            this.right = false;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            if (GiftPanelControl.this.isScrolling) {
                if (GiftPanelControl.this.lastValue > i2) {
                    this.right = true;
                    this.left = false;
                } else if (GiftPanelControl.this.lastValue < i2) {
                    this.right = false;
                    this.left = true;
                } else if (GiftPanelControl.this.lastValue == i2) {
                    this.left = false;
                    this.right = false;
                }
            }
            GiftPanelControl.this.lastValue = i2;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            GiftPanelControl.this.mViewpagerPosition = i;
            for (int i2 = 0; i2 < GiftPanelControl.this.mDotsLayout.getChildCount(); i2++) {
                GiftPanelControl.this.mDotsLayout.getChildAt(i2).setSelected(false);
            }
            GiftPanelControl.this.mDotsLayout.getChildAt(i).setSelected(true);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            GiftPanelControl giftPanelControl = GiftPanelControl.this;
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            giftPanelControl.isScrolling = z;
            if (i == 2) {
                this.left = false;
                this.right = false;
            }
        }
    }
}
