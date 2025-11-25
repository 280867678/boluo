package com.slzhibo.library.ui.view.custom;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
//import android.support.v4.widget.NestedScrollView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import androidx.core.widget.NestedScrollView;

import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.SPUtils;
import com.j256.ormlite.stmt.query.SimpleComparison;
//import com.slzhibo.library.R$drawable;
//import com.slzhibo.library.R$id;
//import com.slzhibo.library.R$layout;
import com.slzhibo.library.R;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.ui.interfaces.OnLiveFloatingWindowCallback;
import com.slzhibo.library.ui.view.custom.TaskBoxView;
import com.slzhibo.library.ui.view.task.TaskBoxUtils;
import com.slzhibo.library.ui.view.widget.BannerWebView;
import com.slzhibo.library.ui.view.widget.bgabanner.BGABanner;
import com.slzhibo.library.ui.view.widget.bgabanner.BGAViewPager;
import com.slzhibo.library.ui.view.widget.bgabanner.TopBannerUtils;
import com.slzhibo.library.utils.AnimUtils;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.UserInfoManager;
import io.agora.rtc.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class LiveAdBannerBottomView extends LinearLayout {
    private BGABanner bannerView;
    private ObjectAnimator bluetoothAnimator;
    private View hjProductView;
    private ImageView ivBannerArrow;
    private ImageView ivBannerClose;
    private ImageView ivBannerTopClose;
    private ImageView ivBluetoothClose;
    private ImageView ivHJProductClose;
    private ImageView ivUpDownArrowView;
    private final Context mContext;
    private TaskBoxView mTaskBoxView;
    private NestedScrollView nestedScrollView;
    private OnLiveFloatingWindowCallback onAdBannerClickListener;
    private HJProductWindowView productDetailWindowView;
    private HJProductEntity productEntity = null;
    private LinearLayout rlBannerBottomBg;
    private RelativeLayout rlBannerTopBg;
    private View rlBluetoothView;
    private RelativeLayout rlBottomWindowBg;
    private int scrollChangeStatus = 33;
    private final List<QMInteractTaskEntity> taskEntityList = new ArrayList();
    private TopBannerUtils topBannerUtils;
    private View upDownArrowView;
    private BGAViewPager vpTop;
    private YYLinkSmallWindow yyLinkSmallWindow;
    private YYLinkApplyEntity yyLinkUserEntity = null;

    public LiveAdBannerBottomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        initView();
        initListener();
    }

    private void initView() {
        setOrientation(LinearLayout.VERTICAL);
        LinearLayout.inflate(this.mContext, R.layout.fq_layout_live_banner_bottom_view, this);
        this.bannerView = (BGABanner) findViewById(R.id.banner_bottom);
        this.ivBannerClose = (ImageView) findViewById(R.id.iv_banner_close);
        this.ivHJProductClose = (ImageView) findViewById(R.id.iv_product_close);
        this.rlBannerBottomBg = (LinearLayout) findViewById(R.id.rl_banner_bottom_bg);
        this.mTaskBoxView = (TaskBoxView) findViewById(R.id.task_view);
        this.rlBannerTopBg = (RelativeLayout) findViewById(R.id.rl_banner_top_bg);
        this.ivBannerTopClose = (ImageView) findViewById(R.id.iv_banner_top_close);
        this.vpTop = (BGAViewPager) findViewById(R.id.vp_top);
        this.yyLinkSmallWindow = (YYLinkSmallWindow) findViewById(R.id.yy_link_small_window);
        this.productDetailWindowView = (HJProductWindowView) findViewById(R.id.hj_product_window);
        this.hjProductView = findViewById(R.id.rl_product_bg);
        this.nestedScrollView = (NestedScrollView) findViewById(R.id.sv_scroll_view);
        this.upDownArrowView = findViewById(R.id.rl_arrow_bg);
        this.ivUpDownArrowView = (ImageView) findViewById(R.id.iv_sv_arrow);
        this.ivBannerArrow = (ImageView) findViewById(R.id.iv_banner_arrow);
        this.rlBottomWindowBg = (RelativeLayout) findViewById(R.id.rl_bottom_window_bg);
        this.ivBluetoothClose = (ImageView) findViewById(R.id.iv_bluetooth_close);
        this.rlBluetoothView = findViewById(R.id.rl_bluetooth_bg);
        this.topBannerUtils = new TopBannerUtils(this.vpTop, this.mContext);
        initContentView(1);
    }

    private void initListener() {
        this.ivBannerClose.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.custom.$$Lambda$LiveAdBannerBottomView$EebBWJvxAxxEMvSzt7a0pq02aHc */

            public final void onClick(View view) {
                LiveAdBannerBottomView.this.lambda$initListener$0$LiveAdBannerBottomView(view);
            }
        });
        this.ivBannerTopClose.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.custom.$$Lambda$LiveAdBannerBottomView$tytm4MnjDRVg1HsI5IELXcgi3nY */

            public final void onClick(View view) {
                LiveAdBannerBottomView.this.lambda$initListener$1$LiveAdBannerBottomView(view);
            }
        });
        this.yyLinkSmallWindow.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView.AnonymousClass1 */

            public void onClick(View view) {
                if (LiveAdBannerBottomView.this.onAdBannerClickListener != null) {
                    LiveAdBannerBottomView.this.onAdBannerClickListener.onYYLinkWindowClickListener(LiveAdBannerBottomView.this.yyLinkUserEntity);
                }
            }
        });
        this.productDetailWindowView.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView.AnonymousClass2 */

            public void onClick(View view) {
                if (LiveAdBannerBottomView.this.onAdBannerClickListener != null) {
                    LiveAdBannerBottomView.this.onAdBannerClickListener.onHJProductWindowClickListener(true, LiveAdBannerBottomView.this.productEntity);
                }
            }
        });
        this.productDetailWindowView.setProductWindowCloseListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView.AnonymousClass3 */

            public void onClick(View view) {
                LiveAdBannerBottomView.this.productDetailWindowView.setVisibility(View.GONE);
            }
        });
        this.ivHJProductClose.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView.AnonymousClass4 */

            public void onClick(View view) {
                LiveAdBannerBottomView.this.hjProductView.setVisibility(View.GONE);
                LiveAdBannerBottomView.this.updateArrowViewStatus();
            }
        });
        this.hjProductView.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView.AnonymousClass5 */

            public void onClick(View view) {
                if (LiveAdBannerBottomView.this.onAdBannerClickListener != null) {
                    LiveAdBannerBottomView.this.onAdBannerClickListener.onHJProductWindowClickListener(false, LiveAdBannerBottomView.this.productEntity);
                }
            }
        });
        this.nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() {
            /* class com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView.AnonymousClass6 */

            @Override // android.support.v4.widget.NestedScrollView.OnScrollChangeListener
            public void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                if (i2 == 0) {
                    LiveAdBannerBottomView.this.ivUpDownArrowView.setImageResource(R.drawable.fq_icon_arrow_up_white);
                    LiveAdBannerBottomView.this.scrollChangeStatus = 33;
                } else if (i2 == nestedScrollView.getChildAt(0).getMeasuredHeight() - nestedScrollView.getMeasuredHeight()) {
                    LiveAdBannerBottomView.this.ivUpDownArrowView.setImageResource(R.drawable.fq_icon_arrow_down_white);
                    LiveAdBannerBottomView.this.scrollChangeStatus = Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED;
                } else {
                    LiveAdBannerBottomView.this.ivUpDownArrowView.setImageResource(R.drawable.fq_icon_arrow_up_white);
                    LiveAdBannerBottomView.this.scrollChangeStatus = 33;
                }
            }
        });
        this.upDownArrowView.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView.AnonymousClass7 */

            public void onClick(View view) {
                if (LiveAdBannerBottomView.this.scrollChangeStatus == 33) {
                    LiveAdBannerBottomView.this.nestedScrollView.fullScroll(Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED);
                } else {
                    LiveAdBannerBottomView.this.nestedScrollView.fullScroll(33);
                }
            }
        });
        this.ivBluetoothClose.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView.AnonymousClass8 */

            public void onClick(View view) {
                LiveAdBannerBottomView.this.rlBluetoothView.setVisibility(View.GONE);
                LiveAdBannerBottomView.this.updateArrowViewStatus();
            }
        });
        this.rlBluetoothView.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView.AnonymousClass9 */

            public void onClick(View view) {
                if (LiveAdBannerBottomView.this.onAdBannerClickListener != null) {
                    LiveAdBannerBottomView.this.onAdBannerClickListener.onLYBluetoothWindowClickListener();
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$LiveAdBannerBottomView(View view) {
        this.rlBannerBottomBg.setVisibility(View.GONE);
    }

    public /* synthetic */ void lambda$initListener$1$LiveAdBannerBottomView(View view) {
        SPUtils.getInstance().put(ConstantUtils.IS_CLOSE_QM_WINDOW, true);
        closeBannerTop();
    }

    public void showYYSmallWindow(YYLinkApplyEntity yYLinkApplyEntity, String str) {
        this.yyLinkUserEntity = yYLinkApplyEntity;
        showYYSmallWindow(yYLinkApplyEntity.userAvatar, yYLinkApplyEntity.userName, yYLinkApplyEntity.isMuteStatus(), str);
    }

    public void showYYSmallWindow(String str, String str2, boolean z, String str3) {
        initContentView(2);
        this.yyLinkSmallWindow.show(str, str2, str3);
        muteMic(z);
    }

    public void dismissYYSmallWindow() {
        this.yyLinkUserEntity = null;
        stopYYVoiceAnim();
        this.yyLinkSmallWindow.setVisibility(View.GONE);
        this.rlBannerBottomBg.setVisibility(View.VISIBLE);
    }

    public void muteMic(boolean z) {
        this.yyLinkSmallWindow.muteMic(z);
        if (z) {
            stopYYVoiceAnim();
        }
    }

    public void showYYVoiceAnim() {
        this.yyLinkSmallWindow.startMicAnim();
    }

    public void stopYYVoiceAnim() {
        this.yyLinkSmallWindow.stopMicAnim();
    }

    public void updateYYLinkMuteStatus(String str) {
        YYLinkApplyEntity yYLinkApplyEntity = this.yyLinkUserEntity;
        if (yYLinkApplyEntity != null) {
            yYLinkApplyEntity.isQuiet = str;
            muteMic(TextUtils.equals(str, "1"));
        }
    }

    private void closeBannerTop() {
        this.rlBannerTopBg.setVisibility(View.GONE);
        this.ivBannerTopClose.setVisibility(View.GONE);
        this.topBannerUtils.onReleaseData();
        this.taskEntityList.clear();
        updateArrowViewStatus();
    }

    public void addHdLotteryWindowView(boolean z, String str, long j) {
        if (!SPUtils.getInstance().getBoolean(ConstantUtils.IS_CLOSE_QM_WINDOW)) {
            showTopBannerView(z);
            this.topBannerUtils.addHdLotteryWindowView(z, str, j);
        }
    }

    public void onDeleteHdLotteryWindowView() {
        this.topBannerUtils.onDeleteHdLotteryWindowView();
        if (this.topBannerUtils.isEmpty()) {
            closeBannerTop();
        }
    }

    @SuppressLint("WrongConstant")
    private void showTopBannerView(boolean z) {
        int i = 0;
        this.rlBannerTopBg.setVisibility(View.VISIBLE);
        ImageView imageView = this.ivBannerTopClose;
        if (z) {
            i = 4;
        }
        imageView.setVisibility(i);
        updateArrowViewStatus();
    }

    public void setOnInteractWindowClickListener(TopBannerUtils.InteractWindowListener interactWindowListener) {
        this.topBannerUtils.setListener(interactWindowListener);
    }

    @SuppressLint("WrongConstant")
    public void initAdBannerImages(final String str, final String str2, List<BannerEntity> list) {
        if (this.bannerView != null) {
            List<BannerEntity> imgBannerItem = AppUtils.getImgBannerItem(list);
            if (imgBannerItem == null || imgBannerItem.isEmpty()) {
                this.rlBannerBottomBg.setVisibility(View.GONE);
                return;
            }
            int i = 4;
            boolean z = false;
            this.ivBannerArrow.setVisibility(imgBannerItem.size() > 1 ? View.VISIBLE : View.INVISIBLE);
            ImageView imageView = this.ivBannerClose;
            if (isAllowClose(list)) {
                i = 0;
            }
            imageView.setVisibility(i);
            this.bannerView.setAdapter(new BGABanner.Adapter() { // from class: com.slzhibo.library.ui.view.custom.-$$Lambda$LiveAdBannerBottomView$GWTqr8-U4FXlaV26LT4_bLyns-o
                @Override // com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.Adapter
                public final void fillBannerItem(BGABanner bGABanner, View view, Object obj, int i2) {
                    LiveAdBannerBottomView.this.lambda$initAdBannerImages$2$LiveAdBannerBottomView(str, str2, bGABanner, view, (BannerEntity) obj, i2);
                }
            });
            BGABanner bGABanner = this.bannerView;
            if (imgBannerItem.size() > 1) {
                z = true;
            }
            bGABanner.setAutoPlayAble(z);
            this.bannerView.setDataWithWebView(getBannerView(imgBannerItem), imgBannerItem);
            this.bannerView.setDelegate(new BGABanner.Delegate() { // from class: com.slzhibo.library.ui.view.custom.-$$Lambda$LiveAdBannerBottomView$it64DhXhgnycPP1JIFZErXdEnyc
                @Override // com.slzhibo.library.ui.view.widget.bgabanner.BGABanner.Delegate
                public final void onBannerItemClick(BGABanner bGABanner2, View view, Object obj, int i2) {
                    LiveAdBannerBottomView.this.lambda$initAdBannerImages$3$LiveAdBannerBottomView(bGABanner2, view, (BannerEntity) obj, i2);
                }
            });
        }
    }

    public /* synthetic */ void lambda$initAdBannerImages$2$LiveAdBannerBottomView(String str, String str2, BGABanner bGABanner, View view, BannerEntity bannerEntity, int i) {
        if (view instanceof ImageView) {
            loadImg(bannerEntity.img, (ImageView) view);
        }
        if (view instanceof BannerWebView) {
            BannerWebView bannerWebView = (BannerWebView) view;
            if (!bannerWebView.isLoadBoolean()) {
                bannerWebView.loadUrl(getWebH5Url(bannerEntity.img, str, str2));
            }
        }
    }

    public /* synthetic */ void lambda$initAdBannerImages$3$LiveAdBannerBottomView(BGABanner bGABanner, View view, BannerEntity bannerEntity, int i) {
        onAdBannerClick(bannerEntity);
    }

    private List<View> getBannerView(List<BannerEntity> list) {
        ArrayList arrayList = new ArrayList();
        for (BannerEntity bannerEntity : list) {
            if (bannerEntity.isWebH5View()) {
                arrayList.add(new BannerWebView(getContext()));
            } else {
                ImageView imageView = new ImageView(getContext());
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                arrayList.add(imageView);
            }
        }
        return arrayList;
    }

    private void onAdBannerClick(BannerEntity bannerEntity) {
        AppUtils.onAdvChannelHitsListener(this.mContext, bannerEntity.id, "2");
        OnLiveFloatingWindowCallback onLiveFloatingWindowCallback = this.onAdBannerClickListener;
        if (onLiveFloatingWindowCallback != null) {
            onLiveFloatingWindowCallback.onAdBannerClickListener(bannerEntity);
        }
    }

    private void loadImg(String str, ImageView imageView) {
        GlideUtils.loadAdBannerImageForRoundView(this.mContext, imageView, str, R.drawable.fq_shape_default_banner_cover_bg);
    }

    public void setOnAdBannerClickListener(OnLiveFloatingWindowCallback onLiveFloatingWindowCallback) {
        this.onAdBannerClickListener = onLiveFloatingWindowCallback;
    }

    private String getWebH5Url(String str, String str2, String str3) {
        return str + "?" + "appId" + SimpleComparison.EQUAL_TO_OPERATION + str2 + "&" + "openId" + SimpleComparison.EQUAL_TO_OPERATION + str3;
    }

    private boolean isAllowClose(List<BannerEntity> list) {
        boolean z = true;
        for (BannerEntity bannerEntity : list) {
            if (bannerEntity.isAllowClose()) {
                z = false;
            }
        }
        return z;
    }

    public void setTaskBoxVisibility(int i) {
        TaskBoxView taskBoxView = this.mTaskBoxView;
        if (taskBoxView != null) {
            taskBoxView.setVisibility(i);
            updateArrowViewStatus();
        }
    }

    public void changeRedCountForTaskBox(boolean z) {
        TaskBoxView taskBoxView = this.mTaskBoxView;
        if (taskBoxView != null) {
            taskBoxView.changeRedCount(z);
        }
    }

    public void checkToCountdownForTaskBox() {
        TaskBoxView taskBoxView = this.mTaskBoxView;
        if (taskBoxView != null) {
            taskBoxView.checkToCountdown();
        }
    }

    public void refreshTaskButtonForTaskBox() {
        TaskBoxView taskBoxView = this.mTaskBoxView;
        if (taskBoxView != null) {
            taskBoxView.refreshTaskButton();
        }
    }

    public void releaseForTaskBox() {
        TaskBoxView taskBoxView = this.mTaskBoxView;
        if (taskBoxView != null) {
            taskBoxView.release();
        }
        TaskBoxUtils.getInstance().clear();
    }

    public void setOnRefreshTaskListener(TaskBoxView.OnRefreshTaskListener onRefreshTaskListener) {
        TaskBoxView taskBoxView = this.mTaskBoxView;
        if (taskBoxView != null) {
            taskBoxView.setOnRefreshTaskListener(onRefreshTaskListener);
        }
    }

    public void onDestroyWebView() {
        BGABanner bGABanner = this.bannerView;
        if (bGABanner != null) {
            bGABanner.onDestroyWebView();
        }
    }

    public void onReleaseAllView() {
        dismissYYSmallWindow();
        setTaskBoxVisibility(8);
        releaseForTaskBox();
        onReleaseTopBanner();
        this.hjProductView.setVisibility(View.GONE);
        this.productDetailWindowView.setVisibility(View.GONE);
        this.rlBluetoothView.setVisibility(View.GONE);
        ObjectAnimator objectAnimator = this.bluetoothAnimator;
        if (objectAnimator != null) {
            AnimUtils.stopAnim(objectAnimator, this.rlBluetoothView);
            this.bluetoothAnimator = null;
        }
    }

    public void onReleaseTopBanner() {
        closeBannerTop();
    }

    public void onReleaseHdLotteryWindowView() {
        this.topBannerUtils.onReleaseLotteryWindowView();
    }

    public void onLotteryEnd() {
        this.topBannerUtils.onLotteryEnd();
    }

    public boolean hasQMTaskView() {
        return this.topBannerUtils.hasQMTaskView();
    }

    public void showRedPoint() {
        this.topBannerUtils.showRedPoint();
    }

    public void hideRedPoint() {
        this.topBannerUtils.hideRedPoint();
    }

    public QMInteractTaskEntity getCurTaskEntity() {
        return this.topBannerUtils.getCurTaskEntity();
    }

    public void initIntimateTaskList(boolean z, List<QMInteractTaskEntity> list) {
        this.taskEntityList.clear();
        this.taskEntityList.addAll(list);
        dealIntimateTaskShow(z, true, this.taskEntityList.get(0));
        if (this.taskEntityList.size() > 1) {
            for (QMInteractTaskEntity qMInteractTaskEntity : this.taskEntityList) {
                if (!TextUtils.equals(qMInteractTaskEntity.putUserId, UserInfoManager.getInstance().getUserId())) {
                    showRedPoint();
                    return;
                }
            }
        }
    }

    public void dealIntimateTaskShowFromSocket(boolean z, SocketMessageEvent.ResultData resultData) {
        QMInteractTaskEntity formatQMInteractTaskEntity = formatQMInteractTaskEntity(resultData);
        if (resultData.isDisPlayWindow()) {
            if (isAddTask(formatQMInteractTaskEntity)) {
                this.taskEntityList.add(formatQMInteractTaskEntity);
            }
            if (!hasQMTaskView()) {
                dealIntimateTaskShow(z, true, this.taskEntityList.get(0));
                return;
            }
            return;
        }
        removeTaskList(formatQMInteractTaskEntity.taskId);
        dealIntimateTaskShow(z, false, formatQMInteractTaskEntity);
    }

    public void dealIntimateTaskShow(boolean z, boolean z2, QMInteractTaskEntity qMInteractTaskEntity) {
        if (!z2) {
            QMInteractTaskEntity curTaskEntity = getCurTaskEntity();
            if (curTaskEntity != null && TextUtils.equals(qMInteractTaskEntity.taskId, curTaskEntity.taskId)) {
                if (this.taskEntityList.isEmpty()) {
                    onDeleteQMNoticeWindow();
                } else {
                    addQMNoticeWindow(z, this.taskEntityList.get(0));
                }
            }
        } else {
            addQMNoticeWindow(z, qMInteractTaskEntity);
        }
    }

    public void dealIntimateTaskChargeFormSocket(SocketMessageEvent.ResultData resultData) {
        List<QMInteractTaskEntity> list = resultData.intimateTaskChargeList;
        synchronized (LiveAdBannerBottomView.class) {
            for (QMInteractTaskEntity qMInteractTaskEntity : this.taskEntityList) {
                for (QMInteractTaskEntity qMInteractTaskEntity2 : list) {
                    if (TextUtils.equals(qMInteractTaskEntity.taskId, qMInteractTaskEntity2.taskId)) {
                        qMInteractTaskEntity.giftMarkId = qMInteractTaskEntity2.giftMarkId;
                        qMInteractTaskEntity.giftNum = qMInteractTaskEntity2.giftNum;
                        qMInteractTaskEntity.chargeGiftNum = qMInteractTaskEntity2.chargeGiftNum;
                    }
                }
            }
        }
        QMInteractTaskEntity curTaskEntity = getCurTaskEntity();
        if (curTaskEntity != null) {
            for (QMInteractTaskEntity qMInteractTaskEntity3 : list) {
                if (TextUtils.equals(qMInteractTaskEntity3.taskId, curTaskEntity.taskId)) {
                    setChargeProgress(NumberUtils.string2int(qMInteractTaskEntity3.chargeGiftNum));
                }
            }
        }
    }

    public void dealIntimateTaskChargeCompleteFromSocket(SocketMessageEvent.ResultData resultData) {
        synchronized (LiveAdBannerBottomView.class) {
            for (QMInteractTaskEntity qMInteractTaskEntity : this.taskEntityList) {
                if (TextUtils.equals(resultData.taskId, qMInteractTaskEntity.taskId)) {
                    qMInteractTaskEntity.chargeGiftNum = qMInteractTaskEntity.giftNum;
                }
            }
        }
        QMInteractTaskEntity curTaskEntity = getCurTaskEntity();
        if (curTaskEntity != null && TextUtils.equals(resultData.taskId, curTaskEntity.taskId)) {
            setChargeProgress(NumberUtils.string2int(curTaskEntity.giftNum));
        }
    }

    public int getTaskListSize() {
        return this.taskEntityList.size();
    }

    public boolean isOneselfInitiateTask() {
        List<QMInteractTaskEntity> list = this.taskEntityList;
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (QMInteractTaskEntity qMInteractTaskEntity : this.taskEntityList) {
            if (TextUtils.equals(qMInteractTaskEntity.putUserId, UserInfoManager.getInstance().getUserId())) {
                return true;
            }
        }
        return false;
    }

    private void removeTaskList(String str) {
        synchronized (LiveAdBannerBottomView.class) {
            Iterator<QMInteractTaskEntity> it2 = this.taskEntityList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                QMInteractTaskEntity next = it2.next();
                if (TextUtils.equals(str, next.taskId)) {
                    this.taskEntityList.remove(next);
                    break;
                }
            }
        }
    }

    private void onDeleteQMNoticeWindow() {
        this.topBannerUtils.onReleaseQMNoticeWindow();
        if (this.topBannerUtils.isEmpty()) {
            closeBannerTop();
        }
    }

    private void addQMNoticeWindow(boolean z, QMInteractTaskEntity qMInteractTaskEntity) {
        if (!SPUtils.getInstance().getBoolean(ConstantUtils.IS_CLOSE_QM_WINDOW)) {
            showTopBannerView(z);
            this.topBannerUtils.addQMNoticeWindow(qMInteractTaskEntity);
        }
    }

    private void setChargeProgress(int i) {
        this.topBannerUtils.setProgressValue(i);
    }

    private boolean isAddTask(QMInteractTaskEntity qMInteractTaskEntity) {
        for (QMInteractTaskEntity qMInteractTaskEntity2 : this.taskEntityList) {
            if (TextUtils.equals(qMInteractTaskEntity.taskId, qMInteractTaskEntity2.taskId)) {
                return false;
            }
        }
        return true;
    }

    private QMInteractTaskEntity formatQMInteractTaskEntity(SocketMessageEvent.ResultData resultData) {
        QMInteractTaskEntity qMInteractTaskEntity = new QMInteractTaskEntity();
        String str = resultData.taskId;
        qMInteractTaskEntity.id = str;
        qMInteractTaskEntity.taskId = str;
        qMInteractTaskEntity.taskType = resultData.taskType;
        qMInteractTaskEntity.taskName = resultData.taskName;
        qMInteractTaskEntity.putName = resultData.putName;
        qMInteractTaskEntity.giftMarkId = resultData.giftMarkId;
        qMInteractTaskEntity.giftNum = resultData.giftNum;
        qMInteractTaskEntity.chargeGiftNum = resultData.chargeGiftNum;
        qMInteractTaskEntity.giftUrl = resultData.giftUrl;
        qMInteractTaskEntity.putUserId = resultData.putUserId;
        qMInteractTaskEntity.createTime = resultData.createTime;
        return qMInteractTaskEntity;
    }

    private boolean isWindowViewVisible(View view) {
        return view.getVisibility() == View.VISIBLE;
    }

    private void initContentView(int i) {
        if (i == 1) {
            this.rlBannerBottomBg.setVisibility(View.VISIBLE);
            this.yyLinkSmallWindow.setVisibility(View.GONE);
        } else if (i == 2) {
            this.rlBannerBottomBg.setVisibility(View.GONE);
            this.yyLinkSmallWindow.setVisibility(View.VISIBLE);
            this.rlBottomWindowBg.bringChildToFront(this.yyLinkSmallWindow);
        } else if (i == 3) {
            this.productDetailWindowView.setVisibility(View.VISIBLE);
            this.rlBottomWindowBg.bringChildToFront(this.productDetailWindowView);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void updateArrowViewStatus() {
        ArrayList<Boolean> arrayList = new ArrayList();
        arrayList.add(Boolean.valueOf(isWindowViewVisible(this.hjProductView)));
        arrayList.add(Boolean.valueOf(isWindowViewVisible(this.rlBannerTopBg)));
        arrayList.add(Boolean.valueOf(isWindowViewVisible(this.mTaskBoxView)));
        arrayList.add(Boolean.valueOf(isWindowViewVisible(this.rlBluetoothView)));
        int i = 0;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        for (Boolean bool : arrayList) {
            if (bool.booleanValue()) {
                atomicInteger.incrementAndGet();
            }
        }
        final boolean z = atomicInteger.get() >= 3;
        View view = this.upDownArrowView;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
        this.nestedScrollView.post(new Runnable() {
            /* class com.slzhibo.library.ui.view.custom.LiveAdBannerBottomView.AnonymousClass10 */

            public void run() {
                ViewGroup.LayoutParams layoutParams = LiveAdBannerBottomView.this.nestedScrollView.getLayoutParams();
                if (z) {
                    layoutParams.height = ConvertUtils.dp2px(130.0f);
                } else {
                    layoutParams.height = ConvertUtils.dp2px(115.0f);
                }
                LiveAdBannerBottomView.this.nestedScrollView.setLayoutParams(layoutParams);
            }
        });
    }

    public void showHJProductWindow(boolean z, HJProductEntity hJProductEntity) {
        if (hJProductEntity != null) {
            showHJProductShelfWindow(z, !TextUtils.isEmpty(hJProductEntity.shelfId));
            showHJProductDetailWindow(hJProductEntity);
        }
    }

    @SuppressLint("WrongConstant")
    public void showHJProductShelfWindow(boolean z, boolean z2) {
        int i = 8;
        if (z2) {
            ImageView imageView = this.ivHJProductClose;
            if (!z) {
                i = 0;
            }
            imageView.setVisibility(i);
            this.hjProductView.setVisibility(View.VISIBLE);
        } else {
            this.ivHJProductClose.setVisibility(View.GONE);
            this.hjProductView.setVisibility(View.GONE);
        }
        updateArrowViewStatus();
    }

    public void showHJProductDetailWindow(HJProductEntity hJProductEntity) {
        if (hJProductEntity == null) {
            this.productDetailWindowView.setVisibility(View.GONE);
            return;
        }
        this.productEntity = hJProductEntity;
        if (hJProductEntity.isHotFlag()) {
            initContentView(3);
            this.productDetailWindowView.initProductDetailData(hJProductEntity);
        }
    }

    public void showLYBluetoothView(boolean z) {
        if (z) {
            this.bluetoothAnimator = AnimUtils.startShakeByPropertyAnim(this.rlBluetoothView, 10.0f, 1200);
            this.rlBluetoothView.setVisibility(View.VISIBLE);
            ObjectAnimator objectAnimator = this.bluetoothAnimator;
            if (objectAnimator != null) {
                objectAnimator.start();
            }
        } else {
            AnimUtils.stopAnim(this.bluetoothAnimator, this.rlBluetoothView);
            this.rlBluetoothView.setVisibility(View.GONE);
        }
        updateArrowViewStatus();
    }
}
