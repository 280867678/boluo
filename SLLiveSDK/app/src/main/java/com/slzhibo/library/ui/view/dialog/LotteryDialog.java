package com.slzhibo.library.ui.view.dialog;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
//import android.support.annotation.StringRes;
//import android.support.v4.content.ContextCompat;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blankj.utilcode.util.CacheDiskUtils;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.SPUtils;
import com.bumptech.glide.Glide;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.download.GiftDownLoadManager;
import com.slzhibo.library.download.ResHotLoadManager;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.exception.ApiException;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.LotteryBoomDetailEntity;
import com.slzhibo.library.model.LotteryLuckReportEntity;
import com.slzhibo.library.model.LotteryPrizeEntity;
import com.slzhibo.library.model.LotteryRecordEntity;
import com.slzhibo.library.model.LotteryTurntableDrawEntity;
import com.slzhibo.library.model.LotteryTurntableInfoEntity;
import com.slzhibo.library.model.LotteryUserRankEntity;
import com.slzhibo.library.model.LuckValueEntity;
import com.slzhibo.library.model.TurntableMode;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.adapter.LotteryRecordAdapter;
import com.slzhibo.library.ui.adapter.LotteryTopAnchorAdapter;
import com.slzhibo.library.ui.adapter.LotteryTopUserAdapter;
import com.slzhibo.library.ui.interfaces.OnLotteryBoomCallback;
import com.slzhibo.library.ui.interfaces.impl.SimpleSVGACallBack;
import com.slzhibo.library.ui.view.custom.LotteryBoomView;
import com.slzhibo.library.ui.view.custom.LotteryTicketBtnView;
import com.slzhibo.library.ui.view.custom.MarqueeLotteryNoticeView;
import com.slzhibo.library.ui.view.custom.luckpan.LuckPanView;
import com.slzhibo.library.ui.view.custom.luckpan.RotateListener;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.divider.RVDividerLotteryRecord;
import com.slzhibo.library.ui.view.emptyview.LotteryTopEmptyView;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.LotteryAnchorTopHeadView;
import com.slzhibo.library.ui.view.headview.LotteryRecordHeadView;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.ui.view.widget.marqueen.MarqueeFactory;
import com.slzhibo.library.ui.view.widget.marqueen.MarqueeView;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.ui.view.widget.svga.SVGAImageView;
import com.slzhibo.library.ui.view.widget.svga.SVGAParser;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SvgaUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.WebView;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

public class LotteryDialog extends BaseBottomDialogFragment {
    private LotteryTopAnchorAdapter anchorAdapter;
    private LotteryAnchorTopHeadView anchorTopHeadView;
    private ArrayList<LotteryPrizeEntity> awardList;
    private int contentType = 1;
    private Bitmap defaultPrizeBitmap;
    private LotteryTopEmptyView emptyViewAnchor;
    private LotteryTopEmptyView emptyViewUser;
    private FrameLayout flDialogBg;
    private FrameLayout flRotateContentView;
    private LotteryBoomView generalBoomView;
    private LuckPanView generalLuckPanView;
    private int generalProgress = 0;
    private int generalTicketType = 1;
    private String generalVersion;
    private boolean isGeneralBooming;
    private boolean isGeneralClick;
    private boolean isGeneralLoading = true;
    private boolean isLoadingGeneralSuccess = false;
    private boolean isLoadingLuxurySuccess = false;
    private boolean isLuxury = false;
    private boolean isLuxuryBooming;
    private boolean isLuxuryClick;
    private boolean isLuxuryLoading = true;
    private ImageView ivBack;
    private ImageView ivFullStars;
    private ImageView ivLotteryTopLuck;
    private ImageView ivNoticeDot;
    private String liveId;
    private LinearLayout llLoadingFailBg;
    private LinearLayout llLotteryContentBg;
    private LinearLayout llMoreContentBg;
    private LinearLayout llTicketBtnContentBg;
    private LinearLayout llTopAnchorBg;
    private LinearLayout llTopContentBg;
    private String localGeneralVersion;
    private String localLuxuryVersion;
    private LotteryTicketBtnView lotteryTicketBtnView1;
    private LotteryTicketBtnView lotteryTicketBtnView10;
    private LotteryTicketBtnView lotteryTicketBtnView100;
    private LotteryBoomView luxuryBoomView;
    private LuckPanView luxuryLuckPanView;
    private int luxuryProgress = 0;
    private int luxuryTicketType = 1;
    private String luxuryVersion;
    private MarqueeFactory<LinearLayout, LotteryLuckReportEntity> marqueeFactory;
    private final List<LotteryLuckReportEntity> marqueeList = new ArrayList();
    private MarqueeView marqueeViewNotice;
    private View marqueeViewRoot;
    private MorePopDialog morePopDialog;
    private double myBalance;
    private OnLotteryDialogCallback onLotteryDialogCallback;
    private LotteryRecordAdapter recordAdapter;
    private String recordDateStr;
    private LotteryRecordHeadView recordHeadView;
    private SmartRefreshLayout recordRefreshLayout;
    private RecyclerView recyclerViewAnchor;
    private RecyclerView recyclerViewRecord;
    private RecyclerView recyclerViewUser;
    private RelativeLayout rlNoticeBellBg;
    private SimpleSVGACallBack simpleSVGACallBack;
    private SVGAImageView svLuckAnim;
    private SVGAParser svgaParser;
    private TextView tvGeneralRoulette;
    private TextView tvLoadingText;
    private TextView tvLuckyValue;
    private TextView tvLuxuryRoulette;
    private TextView tvMore;
    private TextView tvMoreTitle;
    private TextView tvPrice;
    private TextView tvTicketTips;
    private TextView tvTopAnchor;
    private TextView tvTopTips;
    private TextView tvTopUser;
    private LotteryTopUserAdapter userAdapter;
    private Html5WebView webView;

    public interface OnLotteryDialogCallback {
        void onClickAnchorAvatarListener(AnchorEntity anchorEntity);

        void onClickUserAvatarListener(UserEntity userEntity);

        void onJumpBackpackDialogListener();
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    public static LotteryDialog newInstance(String str, OnLotteryDialogCallback onLotteryDialogCallback2) {
        Bundle bundle = new Bundle();
        LotteryDialog lotteryDialog = new LotteryDialog();
        bundle.putString(ConstantUtils.RESULT_ITEM, str);
        lotteryDialog.setArguments(bundle);
        lotteryDialog.setOnLotteryDialogCallback(onLotteryDialogCallback2);
        return lotteryDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ITEM);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_lottery;
    }

    /* access modifiers changed from: protected */
    @SuppressLint("WrongConstant")
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.generalLuckPanView = (LuckPanView) view.findViewById(R.id.general_rotate);
        this.luxuryLuckPanView = (LuckPanView) view.findViewById(R.id.luxury_rotate);
        this.tvPrice = (TextView) view.findViewById(R.id.tv_price);
        this.svLuckAnim = (SVGAImageView) view.findViewById(R.id.iv_svga);
        this.svgaParser = new SVGAParser(this.mContext);
        this.tvGeneralRoulette = (TextView) view.findViewById(R.id.tv_general_roulette);
        this.tvLuxuryRoulette = (TextView) view.findViewById(R.id.tv_luxury_roulette);
        this.tvLoadingText = (TextView) view.findViewById(R.id.tv_loading_text);
        this.tvMore = (TextView) view.findViewById(R.id.tv_more);
        this.tvLuckyValue = (TextView) view.findViewById(R.id.tv_lucky_value);
        this.tvTicketTips = (TextView) view.findViewById(R.id.tv_ticket_tips);
        this.ivNoticeDot = (ImageView) view.findViewById(R.id.iv_dot);
        this.lotteryTicketBtnView1 = (LotteryTicketBtnView) view.findViewById(R.id.btn_ticket_1);
        this.lotteryTicketBtnView10 = (LotteryTicketBtnView) view.findViewById(R.id.btn_ticket_10);
        this.lotteryTicketBtnView100 = (LotteryTicketBtnView) view.findViewById(R.id.btn_ticket_100);
        this.ivBack = (ImageView) view.findViewById(R.id.iv_back);
        this.ivLotteryTopLuck = (ImageView) view.findViewById(R.id.iv_lottery_top_luck);
        this.ivFullStars = (ImageView) view.findViewById(R.id.iv_full_stars);
        this.marqueeViewNotice = (MarqueeView) view.findViewById(R.id.marquee_notice_tips);
        this.marqueeViewRoot = view.findViewById(R.id.ll_marquee_root);
        this.flDialogBg = (FrameLayout) view.findViewById(R.id.fl_lottery_dialog_bg);
        this.llTopContentBg = (LinearLayout) view.findViewById(R.id.ll_top_content_bg);
        this.llLotteryContentBg = (LinearLayout) view.findViewById(R.id.ll_lottery_content_bg);
        this.llTopAnchorBg = (LinearLayout) view.findViewById(R.id.ll_top_anchor_bg);
        this.llMoreContentBg = (LinearLayout) view.findViewById(R.id.ll_more_content_bg);
        this.flRotateContentView = (FrameLayout) view.findViewById(R.id.fl_rotate_content_view);
        this.llTicketBtnContentBg = (LinearLayout) view.findViewById(R.id.ll_ticket_btn_bg);
        this.llLoadingFailBg = (LinearLayout) view.findViewById(R.id.ll_loading_fail_bg);
        this.rlNoticeBellBg = (RelativeLayout) view.findViewById(R.id.rl_notice_bell_bg);
        this.webView = (Html5WebView) view.findViewById(R.id.web_view);
        this.tvTopAnchor = (TextView) view.findViewById(R.id.tv_top_anchor);
        this.tvTopUser = (TextView) view.findViewById(R.id.tv_top_user);
        this.tvTopTips = (TextView) view.findViewById(R.id.tv_top_tips);
        this.tvMoreTitle = (TextView) view.findViewById(R.id.tv_more_title);
        this.recyclerViewAnchor = (RecyclerView) view.findViewById(R.id.recycler_view_anchor);
        this.recyclerViewUser = (RecyclerView) view.findViewById(R.id.recycler_view_user);
        this.recyclerViewRecord = (RecyclerView) view.findViewById(R.id.recycler_view_record);
        this.recordRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.record_refreshLayout);
        this.generalBoomView = (LotteryBoomView) view.findViewById(R.id.general_boom_view);
        this.luxuryBoomView = (LotteryBoomView) view.findViewById(R.id.luxury_boom_view);
        this.marqueeFactory = new MarqueeLotteryNoticeView(this.mContext);
        this.marqueeViewNotice.setMarqueeFactory(this.marqueeFactory);
        this.tvGeneralRoulette.setSelected(true);
        this.lotteryTicketBtnView1.setTicketName(getString(R.string.fq_lottery_1));
        this.lotteryTicketBtnView10.setTicketName(getString(R.string.fq_lottery_10));
        this.lotteryTicketBtnView100.setTicketName(getString(R.string.fq_lottery_100));
        this.defaultPrizeBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.fq_ic_gift_default);
        int i = 0;
        this.ivNoticeDot.setVisibility(SPUtils.getInstance().getBoolean(ConstantUtils.SHOW_LOTTERY_NOTICE_DOT_TIP, true) ? 0 : 4);
        RelativeLayout relativeLayout = this.rlNoticeBellBg;
        if (!SysConfigInfoManager.getInstance().isEnableTurntableUpdateTip()) {
            i = 4;
        }
        relativeLayout.setVisibility(i);
        setTextViewLeftDrawable(this.tvPrice);
        updateLuckyValue();
        updateTicketTypeViewSelected();
        initMorePopDialog();
        initAnchorAdapter();
        initUserAdapter();
        initRecordAdapter();
        initWebView();
    }

    @Override // android.support.v4.app.DialogFragment, com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        MorePopDialog morePopDialog2 = this.morePopDialog;
        if (morePopDialog2 != null && morePopDialog2.isShowing()) {
            this.morePopDialog.dismiss();
        }
    }

    @Override // android.support.v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onResume() {
        super.onResume();
        if (this.contentType != 1) {
            this.contentType = 1;
            initContentView(this.contentType);
        }
        this.llLotteryContentBg.setVisibility(View.INVISIBLE);
        this.llLoadingFailBg.setVisibility(View.INVISIBLE);
        this.isLoadingGeneralSuccess = false;
        this.isLoadingLuxurySuccess = false;
        sendLuckValueRequest();
        sendLuckReportRequest();
        if (this.isLuxury) {
            sendLuxuryTurntableRequest(true);
        } else {
            sendGeneralRequest(true);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendTurntableDrawRequest(final boolean z) {
        if (isRestrictionUser()) {
            if (getTicketTypeValue() == 0) {
                showToast(R.string.fq_select_lottery_type);
            } else if (GiftDownLoadManager.getInstance().getLuckyGiftItem() == null) {
                showToast(R.string.fq_luck_gift_error_tips);
            } else {
                double mul = NumberUtils.mul((double) ((long) (this.isLuxury ? this.luxuryTicketType * 20 : this.generalTicketType)), (double) getLuckyGiftPrice());
                double d = this.myBalance;
                if (d <= 0.0d || d < mul) {
                    SureCancelDialog.newInstance(getString(R.string.fq_virtual_gold_short), getString(R.string.fq_text_whether_recharge), getString(R.string.fq_btn_cancel), getString(R.string.fq_go_recharge), new View.OnClickListener() {
                        /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass1 */

                        public void onClick(View view) {
                            AppUtils.onRechargeListener(( LotteryDialog.this).mContext);
                            LogEventUtils.uploadRechargeClick(LotteryDialog.this.getString(R.string.fq_lottery_recharge_entrance));
                        }
                    }).show(getChildFragmentManager());
                } else if (!SPUtils.getInstance().getBoolean(ConstantUtils.SHOW_CONSUME_GOLD_LOTTERY_TIP)) {
                    SureCancelDialog.newInstance(getString(R.string.fq_virtual_gold_lottery), getString(R.string.fq_virtual_gold_lottery_tips), getString(R.string.fq_think_again), getString(R.string.fq_allow), new View.OnClickListener() {
                        /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass2 */

                        public void onClick(View view) {
                            SPUtils.getInstance().put(ConstantUtils.SHOW_CONSUME_GOLD_LOTTERY_TIP, true);
                            LotteryDialog.this.loadingSendTurntableDrawRequest(z);
                        }
                    }).show(getChildFragmentManager());
                } else {
                    loadingSendTurntableDrawRequest(z);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void loadingSendTurntableDrawRequest(final boolean z) {
        if (this.isLuxuryClick || this.isGeneralClick) {
            showToast(R.string.fq_luck_draw);
            return;
        }
        if (z) {
            this.isLuxuryClick = true;
        } else {
            this.isGeneralClick = true;
        }
        setDialogCancelable(false);
        turntableDrawEventReport();
        ApiRetrofit.getInstance().getApiService().getTurntableDrawService(new RequestParams().getTurntableDrawParams(this.liveId, this.isLuxury, getTicketTypeValue(), this.isLuxury ? this.luxuryVersion : this.generalVersion)).map(new ServerResultFunction<LotteryTurntableDrawEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass4 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<LotteryTurntableDrawEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass3 */

            @Override // io.reactivex.Observer
            public void onComplete() {
            }

            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
            }

            public void onNext(LotteryTurntableDrawEntity lotteryTurntableDrawEntity) {
                LotteryDialog.this.awardList = (ArrayList) lotteryTurntableDrawEntity.awardList;
                int i = lotteryTurntableDrawEntity.code;
                if (z) {
                    LotteryDialog.this.luxuryLuckPanView.startClickLottery(i);
                    LotteryDialog lotteryDialog = LotteryDialog.this;
                    lotteryDialog.luxuryProgress = Math.max(lotteryDialog.luxuryProgress, lotteryTurntableDrawEntity.luckValue);
                    LotteryDialog.this.luxuryLuckPanView.setProgress((float) LotteryDialog.this.luxuryProgress);
                    if (LotteryDialog.this.isLuxuryBoomStatus()) {
                        LotteryDialog.this.executeBoom(true);
                    }
                } else {
                    LotteryDialog.this.generalLuckPanView.startClickLottery(i);
                    LotteryDialog lotteryDialog2 = LotteryDialog.this;
                    lotteryDialog2.generalProgress = Math.max(lotteryDialog2.generalProgress, lotteryTurntableDrawEntity.luckValue);
                    LotteryDialog.this.generalLuckPanView.setProgress((float) LotteryDialog.this.generalProgress);
                    if (LotteryDialog.this.isGeneralBoomStatus()) {
                        LotteryDialog.this.executeBoom(false);
                    }
                }
                LotteryDialog.this.updateLuckyValue();
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                th.printStackTrace();
                if (z) {
                    LotteryDialog.this.isLuxuryClick = false;
                } else {
                    LotteryDialog.this.isGeneralClick = false;
                }
                LotteryDialog.this.setDialogCancelable(true);
                if (th instanceof ApiException) {
                    ApiException apiException = (ApiException) th;
                    int code = apiException.getCode();
                    String msg = apiException.getMsg();
                    if (!TextUtils.isEmpty(msg)) {
                        LotteryDialog.this.showToast(msg);
                    }
                    if (code != 200038) {
                        return;
                    }
                    if (z) {
                        LotteryDialog.this.sendAgainLuxuryTurntableRequest();
                    } else {
                        LotteryDialog.this.sendAgainTurntableRequest();
                    }
                }
            }
        });
    }

    @Override // android.support.v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onPause() {
        super.onPause();
        if (this.marqueeViewNotice.isFlipping()) {
            this.marqueeViewNotice.stopFlipping();
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        this.tvGeneralRoulette.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass5 */

            public void onClick(View view) {
                if (LotteryDialog.this.isLuxuryClick || LotteryDialog.this.isGeneralClick) {
                    LotteryDialog.this.showToast(R.string.fq_luck_draw);
                    return;
                }
                if (!LotteryDialog.this.isLuxury || !LotteryDialog.this.svLuckAnim.isAnimating()) {
                    LotteryDialog.this.svLuckAnim.setVisibility(View.VISIBLE);
                } else {
                    LotteryDialog.this.svLuckAnim.setVisibility(View.INVISIBLE);
                }
                LotteryDialog.this.initRouletteTagView(false);
                LotteryDialog lotteryDialog = LotteryDialog.this;
                lotteryDialog.initBoomBgViewVisibility(lotteryDialog.isGeneralBoomStatus());
                LotteryDialog.this.initBoomViewVisibility();
                LotteryDialog.this.sendGeneralRequest(true);
            }
        });
        this.tvLuxuryRoulette.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass6 */

            public void onClick(View view) {
                if (LotteryDialog.this.isGeneralClick || LotteryDialog.this.isLuxuryClick) {
                    LotteryDialog.this.showToast(R.string.fq_luck_draw);
                    return;
                }
                if (LotteryDialog.this.isLuxury || !LotteryDialog.this.svLuckAnim.isAnimating()) {
                    LotteryDialog.this.svLuckAnim.setVisibility(View.VISIBLE);
                } else {
                    LotteryDialog.this.svLuckAnim.setVisibility(View.INVISIBLE);
                }
                LotteryDialog.this.initRouletteTagView(true);
                LotteryDialog lotteryDialog = LotteryDialog.this;
                lotteryDialog.initBoomBgViewVisibility(lotteryDialog.isLuxuryBoomStatus());
                LotteryDialog.this.initBoomViewVisibility();
                LotteryDialog.this.sendLuxuryTurntableRequest(true);
            }
        });
        this.lotteryTicketBtnView1.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass7 */

            public void onClick(View view) {
                LotteryDialog.this.updateTicketTypeValue(1);
            }
        });
        this.lotteryTicketBtnView10.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass8 */

            public void onClick(View view) {
                LotteryDialog.this.updateTicketTypeValue(10);
            }
        });
        this.lotteryTicketBtnView100.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass9 */

            public void onClick(View view) {
                LotteryDialog.this.updateTicketTypeValue(100);
            }
        });
        view.findViewById(R.id.tv_lucky_top).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass10 */

            public void onClick(View view) {
                if (LotteryDialog.this.llLoadingFailBg.getVisibility() != View.VISIBLE) {
                    LotteryDialog.this.flDialogBg.setBackgroundResource(R.drawable.fq_shape_lottery_dialog_bg);
                    LotteryDialog.this.ivFullStars.setVisibility(View.INVISIBLE);
                    LotteryDialog.this.tvTopAnchor.setSelected(true);
                    LotteryDialog.this.tvTopUser.setSelected(false);
                    LotteryDialog.this.initContentView(2);
                    LotteryDialog.this.sendAnchorTopRequest();
                }
            }
        });
        this.ivBack.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass11 */

            @SuppressLint("WrongConstant")
            public void onClick(View view) {
                int i = 4;
                if (!LotteryDialog.this.isLuxury) {
                    LotteryDialog.this.flDialogBg.setBackgroundResource(LotteryDialog.this.isGeneralBoomStatus() ? R.drawable.fq_shape_lottery_dialog_full_bg : R.drawable.fq_shape_lottery_dialog_bg);
                    ImageView imageView = LotteryDialog.this.ivFullStars;
                    if (LotteryDialog.this.isGeneralBoomStatus()) {
                        i = 0;
                    }
                    imageView.setVisibility(i);
                } else {
                    LotteryDialog.this.flDialogBg.setBackgroundResource(LotteryDialog.this.isLuxuryBoomStatus() ? R.drawable.fq_shape_lottery_dialog_full_bg : R.drawable.fq_shape_lottery_dialog_bg);
                    ImageView imageView2 = LotteryDialog.this.ivFullStars;
                    if (LotteryDialog.this.isLuxuryBoomStatus()) {
                        i = 0;
                    }
                    imageView2.setVisibility(i);
                }
                LotteryDialog.this.tvTopAnchor.setSelected(true);
                LotteryDialog.this.tvTopUser.setSelected(false);
                LotteryDialog.this.initContentView(1);
            }
        });
        this.tvTopAnchor.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass12 */

            public void onClick(View view) {
                LotteryDialog.this.initTopContentView(true);
                LotteryDialog.this.sendAnchorTopRequest();
            }
        });
        this.tvTopUser.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass13 */

            public void onClick(View view) {
                LotteryDialog.this.initTopContentView(false);
                LotteryDialog.this.sendUserTopRequest();
            }
        });
        this.tvMore.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass14 */

            public void onClick(View view) {
                if (LotteryDialog.this.llLoadingFailBg.getVisibility() != 0 && LotteryDialog.this.morePopDialog != null) {
                    LotteryDialog.this.morePopDialog.showPopupWindow(LotteryDialog.this.tvMore);
                }
            }
        });
        view.findViewById(R.id.tv_my_backpack).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass15 */

            public void onClick(View view) {
                if (LotteryDialog.this.onLotteryDialogCallback != null) {
                    LotteryDialog.this.dismiss();
                    LotteryDialog.this.onLotteryDialogCallback.onJumpBackpackDialogListener();
                }
            }
        });
        this.generalLuckPanView.setRotateListener(new RotateListener() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass16 */

            @Override // com.slzhibo.library.ui.view.custom.luckpan.RotateListener
            public void rotateEnd(int i, String str) {
                LotteryDialog.this.isGeneralClick = false;
                LotteryDialog.this.setDialogCancelable(true);
                if (LotteryDialog.this.isAdded()) {
                    if (LotteryDialog.this.awardList == null || LotteryDialog.this.awardList.isEmpty()) {
                        LotteryDialog.this.showToast(R.string.fq_lottery_no_winning_tips);
                    } else {
                        LotteryResultTipsDialog.newInstance(LotteryDialog.this.awardList, new View.OnClickListener() {
                            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass16.AnonymousClass1 */

                            public void onClick(View view) {
                                LotteryDialog.this.sendTurntableDrawRequest(false);
                            }
                        }).show(LotteryDialog.this.getChildFragmentManager());
                    }
                }
            }

            @Override // com.slzhibo.library.ui.view.custom.luckpan.RotateListener
            public void rotateBefore() {
                LotteryDialog.this.sendTurntableDrawRequest(false);
            }
        });
        this.luxuryLuckPanView.setRotateListener(new RotateListener() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass17 */

            @Override // com.slzhibo.library.ui.view.custom.luckpan.RotateListener
            public void rotateEnd(int i, String str) {
                LotteryDialog.this.isLuxuryClick = false;
                LotteryDialog.this.setDialogCancelable(true);
                if (LotteryDialog.this.isAdded()) {
                    if (LotteryDialog.this.awardList == null || LotteryDialog.this.awardList.isEmpty()) {
                        LotteryDialog.this.showToast(R.string.fq_lottery_no_winning_tips);
                    } else {
                        LotteryResultTipsDialog.newInstance(LotteryDialog.this.awardList, new View.OnClickListener() {
                            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass17.AnonymousClass1 */

                            public void onClick(View view) {
                                LotteryDialog.this.sendTurntableDrawRequest(true);
                            }
                        }).show(LotteryDialog.this.getChildFragmentManager());
                    }
                }
            }

            @Override // com.slzhibo.library.ui.view.custom.luckpan.RotateListener
            public void rotateBefore() {
                LotteryDialog.this.sendTurntableDrawRequest(true);
            }
        });
        this.generalBoomView.setOnLotteryBoomCallback(new OnLotteryBoomCallback() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass18 */

            @Override // com.slzhibo.library.ui.interfaces.OnLotteryBoomCallback
            public void onBoomCountDownEnd() {
                LotteryDialog.this.isGeneralBooming = false;
                LotteryDialog.this.generalProgress = 0;
                if (!LotteryDialog.this.isLuxury) {
                    LotteryDialog lotteryDialog = LotteryDialog.this;
                    lotteryDialog.initBoomBgViewVisibility(lotteryDialog.isGeneralBoomStatus());
                }
                LotteryDialog.this.generalLuckPanView.onReset();
                LotteryDialog.this.sendAgainTurntableRequest();
            }
        });
        this.luxuryBoomView.setOnLotteryBoomCallback(new OnLotteryBoomCallback() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass19 */

            @Override // com.slzhibo.library.ui.interfaces.OnLotteryBoomCallback
            public void onBoomCountDownEnd() {
                LotteryDialog.this.isLuxuryBooming = false;
                LotteryDialog.this.luxuryProgress = 0;
                if (LotteryDialog.this.isLuxury) {
                    LotteryDialog lotteryDialog = LotteryDialog.this;
                    lotteryDialog.initBoomBgViewVisibility(lotteryDialog.isLuxuryBoomStatus());
                }
                LotteryDialog.this.luxuryLuckPanView.onReset();
                LotteryDialog.this.sendAgainLuxuryTurntableRequest();
            }
        });
        this.simpleSVGACallBack = new SimpleSVGACallBack() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass20 */

            @Override // com.slzhibo.library.ui.view.widget.svga.SVGACallback, com.slzhibo.library.ui.interfaces.impl.SimpleSVGACallBack
            public void onFinished() {
                super.onFinished();
                LotteryDialog.this.initBoomViewVisibility();
            }
        };
        this.svLuckAnim.setCallback(this.simpleSVGACallBack);
        view.findViewById(R.id.tv_reload).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass21 */

            public void onClick(View view) {
                LotteryDialog.this.llLoadingFailBg.setVisibility(View.INVISIBLE);
                if (LotteryDialog.this.isLuxury) {
                    LotteryDialog.this.sendLuxuryTurntableRequest(true);
                } else {
                    LotteryDialog.this.sendGeneralRequest(true);
                }
            }
        });
        this.recordRefreshLayout.setOnLoadMoreListener(new OnLoadMoreListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$LotteryDialog$ZW7blLvmoUvz3hrExnmkh8uYDVs */

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                LotteryDialog.this.lambda$initListener$0$LotteryDialog(refreshLayout);
            }
        });
        this.tvLuckyValue.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$LotteryDialog$2W8RDLHBm6ugM3je92XFdZxuDk */

            public final void onClick(View view) {
                LotteryDialog.this.lambda$initListener$1$LotteryDialog(view);
            }
        });
        this.tvPrice.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$LotteryDialog$v7pQivtcJWZA87LGeWQ6kZP6eH0 */

            public final void onClick(View view) {
                LotteryDialog.this.lambda$initListener$3$LotteryDialog(view);
            }
        });
        view.findViewById(R.id.iv_notice_bell).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$LotteryDialog$ZZYAzOSIMNkXsPfmu0f6WU1WX_Y */

            public final void onClick(View view) {
                LotteryDialog.this.lambda$initListener$4$LotteryDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$LotteryDialog(RefreshLayout refreshLayout) {
        this.pageNum++;
        sendRecordRequest(this.recordDateStr, false);
    }

    public /* synthetic */ void lambda$initListener$1$LotteryDialog(View view) {
        LotteryLuckyValueTipsDialog.newInstance().show(getChildFragmentManager());
    }

    public /* synthetic */ void lambda$initListener$3$LotteryDialog(View view) {
        if (isRestrictionUser()) {
            SureCancelDialog.newInstance(getString(R.string.fq_text_whether_recharge), new View.OnClickListener() {
                /* class com.slzhibo.library.ui.view.dialog.$$Lambda$LotteryDialog$9LECtID6vLaBJ1kjnTQ6AYTmsjI */

                public final void onClick(View view) {
                    LotteryDialog.this.lambda$null$2$LotteryDialog(view);
                }
            }).show(getChildFragmentManager());
        }
    }

    public /* synthetic */ void lambda$null$2$LotteryDialog(View view) {
        AppUtils.onRechargeListener(this.mContext);
        LogEventUtils.uploadRechargeClick(getString(R.string.fq_lottery_recharge_entrance));
    }

    public /* synthetic */ void lambda$initListener$4$LotteryDialog(View view) {
        if (SPUtils.getInstance().getBoolean(ConstantUtils.SHOW_LOTTERY_NOTICE_DOT_TIP, true)) {
            this.ivNoticeDot.setVisibility(View.INVISIBLE);
            SPUtils.getInstance().put(ConstantUtils.SHOW_LOTTERY_NOTICE_DOT_TIP, false);
        }
        LotteryNoticeCenterDialog.newInstance().show(getChildFragmentManager());
    }

    public void loadBoomAnim() {
        SvgaUtils.playHotLoadRes(ResHotLoadManager.getInstance().getResHotLoadPath("lottery_anim_boom.svga"), this.svLuckAnim, this.svgaParser, this.simpleSVGACallBack);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return (this.mHeightPixels == 1280 && this.mWidthPixels == 720) ? 0.82d : 0.75d;
    }

    public void setOnLotteryDialogCallback(OnLotteryDialogCallback onLotteryDialogCallback2) {
        this.onLotteryDialogCallback = onLotteryDialogCallback2;
    }

    public void onRelease() {
        this.generalBoomView.onRelease();
        this.luxuryBoomView.onRelease();
        this.generalLuckPanView.onRelease();
        this.luxuryLuckPanView.onRelease();
        this.marqueeViewNotice.stopFlipping();
        SPUtils.getInstance().put(ConstantUtils.LOAD_GENERAL_BOOM_ANIM, false);
        SPUtils.getInstance().put(ConstantUtils.LOAD_LUXURY_BOOM_ANIM, false);
    }

    private void initMorePopDialog() {
        this.morePopDialog = new MorePopDialog(this);
        this.morePopDialog.setBackground(0).setPopupGravity(BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE, 5);
        this.morePopDialog.findViewById(R.id.tv_plate_play).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$LotteryDialog$MZtxeiAHE_SJ8im8gUSOVOMa7E */

            public final void onClick(View view) {
                LotteryDialog.this.lambda$initMorePopDialog$5$LotteryDialog(view);
            }
        });
        this.morePopDialog.findViewById(R.id.tv_lottery_record).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$LotteryDialog$vaEhBybhvJaX3N3XiI3odBmIRw */

            public final void onClick(View view) {
                LotteryDialog.this.lambda$initMorePopDialog$6$LotteryDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initMorePopDialog$5$LotteryDialog(View view) {
        SLLiveSDK.getSingleton().statisticsReport("ZP_more_desc");
        this.flDialogBg.setBackgroundResource(R.drawable.fq_shape_lottery_dialog_bg);
        this.ivFullStars.setVisibility(View.INVISIBLE);
        this.morePopDialog.dismiss();
        this.tvMoreTitle.setText(R.string.fq_lottery_plate_play_desc);
        initContentView(3);
        this.webView.loadUrl(AppUtils.getApiURl() + "static/turntableIntroduce.htm");
    }

    public /* synthetic */ void lambda$initMorePopDialog$6$LotteryDialog(View view) {
        if (isRestrictionUser()) {
            SLLiveSDK.getSingleton().statisticsReport("ZP_more_record");
            this.flDialogBg.setBackgroundResource(R.drawable.fq_shape_lottery_dialog_bg);
            this.ivFullStars.setVisibility(View.INVISIBLE);
            this.morePopDialog.dismiss();
            this.tvMoreTitle.setText(R.string.fq_lottery_record);
            initContentView(4);
            if (TextUtils.isEmpty(this.recordDateStr)) {
                this.recordDateStr = DateUtils.getCurrentDateTime("yyyy-MM-dd");
            }
            sendRecordRequest(this.recordDateStr, true);
        }
    }

    private void initAnchorAdapter() {
        this.emptyViewAnchor = new LotteryTopEmptyView(this.mContext, 43);
        this.anchorTopHeadView = new LotteryAnchorTopHeadView(this.mContext);
        this.anchorAdapter = new LotteryTopAnchorAdapter(R.layout.fq_item_list_lottery_top_anchor);
        this.recyclerViewAnchor.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.recyclerViewAnchor.setAdapter(this.anchorAdapter);
        this.anchorAdapter.bindToRecyclerView(this.recyclerViewAnchor);
        this.anchorAdapter.addHeaderView(this.anchorTopHeadView);
        this.anchorAdapter.setEmptyView(this.emptyViewAnchor);
        this.emptyViewAnchor.setOnEventListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass22 */

            public void onClick(View view) {
                LotteryDialog.this.tvTopAnchor.setSelected(true);
                LotteryDialog.this.tvTopUser.setSelected(false);
                LotteryDialog.this.initContentView(1);
            }
        });
        this.anchorTopHeadView.setOnAvatarClickListener(new LotteryAnchorTopHeadView.OnAvatarClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$LotteryDialog$HUp5kghJqtAsk0k523FW6UJjmI */

            @Override // com.slzhibo.library.ui.view.headview.LotteryAnchorTopHeadView.OnAvatarClickListener
            public final void onAvatarClick(AnchorEntity anchorEntity) {
                LotteryDialog.this.lambda$initAnchorAdapter$7$LotteryDialog(anchorEntity);
            }
        });
        this.anchorAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$LotteryDialog$83m0LxsyAIcwEnKF1lTf5Qu7h8 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                LotteryDialog.this.lambda$initAnchorAdapter$8$LotteryDialog(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$initAnchorAdapter$7$LotteryDialog(AnchorEntity anchorEntity) {
        if (anchorEntity != null && !TextUtils.isEmpty(anchorEntity.nickname) && this.onLotteryDialogCallback != null) {
            dismiss();
            this.onLotteryDialogCallback.onClickAnchorAvatarListener(anchorEntity);
        }
    }

    public /* synthetic */ void lambda$initAnchorAdapter$8$LotteryDialog(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (anchorEntity != null && !TextUtils.isEmpty(anchorEntity.nickname) && this.onLotteryDialogCallback != null) {
            dismiss();
            this.onLotteryDialogCallback.onClickAnchorAvatarListener(anchorEntity);
        }
    }

    private void initUserAdapter() {
        this.emptyViewUser = new LotteryTopEmptyView(this.mContext, 44);
        this.userAdapter = new LotteryTopUserAdapter(R.layout.fq_item_list_lottery_top_user);
        this.recyclerViewUser.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.recyclerViewUser.setAdapter(this.userAdapter);
        this.userAdapter.bindToRecyclerView(this.recyclerViewUser);
        this.userAdapter.setEmptyView(this.emptyViewUser);
        this.emptyViewUser.setOnEventListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass23 */

            public void onClick(View view) {
                LotteryDialog.this.tvTopAnchor.setSelected(true);
                LotteryDialog.this.tvTopUser.setSelected(false);
                LotteryDialog.this.initContentView(1);
            }
        });
        this.userAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$LotteryDialog$fTzbHqxsdBNY4DrJXjo99pPYig */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                LotteryDialog.this.lambda$initUserAdapter$9$LotteryDialog(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$initUserAdapter$9$LotteryDialog(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        OnLotteryDialogCallback onLotteryDialogCallback2;
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (anchorEntity != null) {
            if ((view.getId() == R.id.iv_avatar || view.getId() == R.id.tv_anchor_name) && (onLotteryDialogCallback2 = this.onLotteryDialogCallback) != null) {
                onLotteryDialogCallback2.onClickUserAvatarListener(AppUtils.formatUserEntity(anchorEntity));
            }
        }
    }

    private void initRecordAdapter() {
        this.recordHeadView = new LotteryRecordHeadView(this.mContext);
        this.recordAdapter = new LotteryRecordAdapter(R.layout.fq_item_list_lottery_record);
        this.recyclerViewRecord.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.recyclerViewRecord.addItemDecoration(new RVDividerLotteryRecord(this.mContext));
        this.recyclerViewRecord.setAdapter(this.recordAdapter);
        this.recordAdapter.bindToRecyclerView(this.recyclerViewRecord);
        this.recordAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 45));
        this.recordAdapter.addHeaderView(this.recordHeadView);
        this.recordAdapter.setHeaderAndEmpty(true);
        this.recordHeadView.setOnDateSelectedListener(new LotteryRecordHeadView.OnDateSelectedListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$LotteryDialog$gTAsjJYwVEa8wskDHMm3v4cuyIc */

            @Override // com.slzhibo.library.ui.view.headview.LotteryRecordHeadView.OnDateSelectedListener
            public final void onDateSelected(Date date) {
                LotteryDialog.this.lambda$initRecordAdapter$10$LotteryDialog(date);
            }
        });
    }

    public /* synthetic */ void lambda$initRecordAdapter$10$LotteryDialog(Date date) {
        this.pageNum = 1;
        this.recordDateStr = DateUtils.dateToString(date, "yyyy-MM-dd");
        sendRecordRequest(this.recordDateStr, true);
    }

    private void initWebView() {
        this.webView.setWebViewClient(new Html5WebViewClient());
        this.webView.setBackgroundColor(0);
        this.webView.getBackground().setAlpha(0);
        this.webView.setHorizontalScrollBarEnabled(false);
        this.webView.setVerticalScrollBarEnabled(false);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void initRouletteTagView(boolean z) {
        this.isLuxury = z;
        this.tvGeneralRoulette.setSelected(!z);
        this.tvLuxuryRoulette.setSelected(z);
        int i = 0;
        this.generalLuckPanView.setVisibility(!z ? View.VISIBLE : View.INVISIBLE);
        LuckPanView luckPanView = this.luxuryLuckPanView;
        if (!z) {
            i = 4;
        }
        luckPanView.setVisibility(i);
        updateLuckyValue();
        updateTicketTypeViewSelected();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initBoomBgViewVisibility(boolean z) {
        this.flDialogBg.setBackgroundResource(z ? R.drawable.fq_shape_lottery_dialog_full_bg : R.drawable.fq_shape_lottery_dialog_bg);
        this.ivFullStars.setVisibility(z ? View.VISIBLE : View.INVISIBLE);
        this.lotteryTicketBtnView1.initTicketBtnBg(z);
        this.lotteryTicketBtnView10.initTicketBtnBg(z);
        this.lotteryTicketBtnView100.initTicketBtnBg(z);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void initBoomViewVisibility() {
        int i = 0;
        this.generalBoomView.setVisibility((this.isLuxury || !isGeneralBoomStatus()) ? View.INVISIBLE : View.VISIBLE);
        LotteryBoomView lotteryBoomView = this.luxuryBoomView;
        if (!this.isLuxury || !isLuxuryBoomStatus()) {
            i = 4;
        }
        lotteryBoomView.setVisibility(i);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean isGeneralBoomStatus() {
        return this.generalProgress >= 400;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean isLuxuryBoomStatus() {
        return this.luxuryProgress >= 400;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void updateLuckyValue() {
        int i = this.isLuxury ? this.luxuryProgress : this.generalProgress;
        if (i > 400) {
            i = TbsListener.ErrorCode.INFO_CODE_BASE;
        }
        this.tvLuckyValue.setText(getString(R.string.fq_lottery_lucky_value, String.valueOf(i), String.valueOf((int) TbsListener.ErrorCode.INFO_CODE_BASE)));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initMarqueeViewNotice() {
        this.marqueeFactory.setData(this.marqueeList);
        this.marqueeViewNotice.startFlipping();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendAgainTurntableRequest() {
        this.isLoadingGeneralSuccess = false;
        this.isGeneralLoading = false;
        sendGeneralRequest(false);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendAgainLuxuryTurntableRequest() {
        this.isLoadingLuxurySuccess = false;
        this.isLuxuryLoading = false;
        sendLuxuryTurntableRequest(false);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint({"CheckResult"})
    private void sendGeneralRequest(boolean z) {
        if (this.isLoadingGeneralSuccess) {
            showRotateContentView();
        } else if (z) {
            Observable.just(true).map(new Function() {
                /* class com.slzhibo.library.ui.view.dialog.$$Lambda$LotteryDialog$PhAiKjd01p67YoQ5yq0hPPE0Pf4 */

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) throws Exception {
                    return LotteryDialog.this.lambda$sendGeneralRequest$11$LotteryDialog((Boolean) obj);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<LotteryTurntableInfoEntity>() {
                /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass24 */

                @Override // io.reactivex.Observer
                public void onComplete() {
                }

                @Override // io.reactivex.Observer
                public void onSubscribe(Disposable disposable) {
                    if (LotteryDialog.this.isGeneralLoading) {
                        LotteryDialog.this.showRotateLoadingView();
                    }
                }

                public void onNext(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
                    Map<String, LotteryPrizeEntity> map;
                    if (!(lotteryTurntableInfoEntity == null || (map = lotteryTurntableInfoEntity.turntableAward) == null || map.size() <= 0)) {
                        LotteryDialog.this.isGeneralLoading = false;
                        LotteryDialog.this.localGeneralVersion = lotteryTurntableInfoEntity.version;
                        LotteryDialog.this.dealGeneralTurntableLocalInfo(lotteryTurntableInfoEntity);
                        LotteryDialog.this.isLoadingGeneralSuccess = true;
                        LotteryDialog.this.showRotateContentView();
                    }
                    LotteryDialog.this.getGeneralInfo();
                }

                @Override // io.reactivex.Observer
                public void onError(Throwable th) {
                    LotteryDialog.this.getGeneralInfo();
                }
            });
        } else {
            getGeneralInfo();
        }
    }

    public /* synthetic */ LotteryTurntableInfoEntity lambda$sendGeneralRequest$11$LotteryDialog(Boolean bool) throws Exception {
        return getLocalCacheTurntableInfo(false, ConstantUtils.GENERAL_TURNTABLE_KEY);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void getGeneralInfo() {
        ApiRetrofit.getInstance().getApiService().getTurntableAwardInfoService(new RequestParams().getTurntableAwardInfoParams(this.liveId, false)).map(new ServerResultFunction<LotteryTurntableInfoEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass26 */
        }).flatMap(new Function() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$LotteryDialog$MscYebI5FCtef03nnL085ouxuC4 */

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) throws Exception {
                return LotteryDialog.this.lambda$getGeneralInfo$12$LotteryDialog((LotteryTurntableInfoEntity) obj);
            }
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<LotteryTurntableInfoEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass25 */

            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
                if (LotteryDialog.this.isGeneralLoading) {
                    LotteryDialog.this.showRotateLoadingView();
                }
            }

            public void onNext(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
                if (lotteryTurntableInfoEntity == null) {
                    LotteryDialog.this.isLoadingGeneralSuccess = false;
                    if (LotteryDialog.this.isGeneralLoading) {
                        LotteryDialog.this.showRotateFailView();
                        return;
                    }
                    return;
                }
                LotteryDialog.this.dealGeneralTurntableLocalInfo(lotteryTurntableInfoEntity);
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                th.printStackTrace();
                LotteryDialog.this.isLoadingGeneralSuccess = false;
                if (LotteryDialog.this.isGeneralLoading) {
                    LotteryDialog.this.showRotateFailView();
                }
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                LotteryDialog.this.isLoadingGeneralSuccess = true;
                LotteryDialog.this.showRotateContentView();
            }
        });
    }

    public /* synthetic */ ObservableSource lambda$getGeneralInfo$12$LotteryDialog(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) throws Exception {
        putLocalCacheTurntableInfo(false, ConstantUtils.GENERAL_TURNTABLE_KEY, lotteryTurntableInfoEntity);
        return Observable.just(lotteryTurntableInfoEntity);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void dealGeneralTurntableLocalInfo(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
        this.generalVersion = lotteryTurntableInfoEntity.version;
        TurntableMode turntableMode = lotteryTurntableInfoEntity.turntableInfoData;
        LotteryBoomDetailEntity lotteryBoomDetailEntity = lotteryTurntableInfoEntity.boomDetail;
        int i = lotteryTurntableInfoEntity.luckValue;
        this.generalProgress = i;
        if (i == 0) {
            this.generalProgress = i;
        } else {
            this.generalProgress = Math.max(this.generalProgress, i);
        }
        LuckPanView.Builder builder = new LuckPanView.Builder();
        builder.setmColors(turntableMode.bgColors);
        builder.setmNum(turntableMode.prizeNum);
        builder.setmName(turntableMode.prizeNames);
        builder.setmIcons(turntableMode.bitmaps);
        builder.setmTypeNum(turntableMode.bgColors.length);
        builder.setCodeList(turntableMode.codes);
        builder.setBoomStatus(lotteryBoomDetailEntity == null ? -1 : lotteryBoomDetailEntity.boomStatus);
        builder.setBoomMultiple(lotteryBoomDetailEntity == null ? 0 : lotteryBoomDetailEntity.boomMultiple);
        builder.build();
        this.generalLuckPanView.setConfig(builder);
        this.generalLuckPanView.setProgress((float) this.generalProgress);
        this.generalBoomView.initData(lotteryTurntableInfoEntity.boomDetail);
        updateLuckyValue();
        if (lotteryTurntableInfoEntity.isBoomStatus()) {
            this.isGeneralBooming = true;
            this.generalProgress = TbsListener.ErrorCode.INFO_CODE_BASE;
            this.generalLuckPanView.setProgress((float) this.generalProgress);
            this.generalLuckPanView.startBoom();
            this.generalBoomView.setVisibility(View.INVISIBLE);
            this.generalBoomView.showBoomCountDown();
            if (!this.isLuxury) {
                initBoomBgViewVisibility(isGeneralBoomStatus());
                if (SPUtils.getInstance().getBoolean(ConstantUtils.LOAD_GENERAL_BOOM_ANIM) || lotteryBoomDetailEntity.boomRemainTime < 5) {
                    initBoomViewVisibility();
                    return;
                }
                SPUtils.getInstance().put(ConstantUtils.LOAD_GENERAL_BOOM_ANIM, true);
                loadBoomAnim();
            }
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint({"CheckResult"})
    private void sendLuxuryTurntableRequest(boolean z) {
        if (this.isLoadingLuxurySuccess) {
            showRotateContentView();
        } else if (z) {
            Observable.just(true).map(new Function() {
                /* class com.slzhibo.library.ui.view.dialog.$$Lambda$LotteryDialog$ypaJHx7Y2KhrhIYs0KBz4qz3rM */

                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) throws Exception {
                    return LotteryDialog.this.lambda$sendLuxuryTurntableRequest$13$LotteryDialog((Boolean) obj);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<LotteryTurntableInfoEntity>() {
                /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass27 */

                @Override // io.reactivex.Observer
                public void onComplete() {
                }

                @Override // io.reactivex.Observer
                public void onSubscribe(Disposable disposable) {
                    if (LotteryDialog.this.isLuxuryLoading) {
                        LotteryDialog.this.showRotateLoadingView();
                    }
                }

                public void onNext(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
                    Map<String, LotteryPrizeEntity> map;
                    if (!(lotteryTurntableInfoEntity == null || (map = lotteryTurntableInfoEntity.turntableAward) == null || map.size() <= 0)) {
                        LotteryDialog.this.isLuxuryLoading = false;
                        LotteryDialog.this.localLuxuryVersion = lotteryTurntableInfoEntity.version;
                        LotteryDialog.this.dealLuxuryTurntableInfo(lotteryTurntableInfoEntity);
                        LotteryDialog.this.isLoadingLuxurySuccess = true;
                        LotteryDialog.this.showRotateContentView();
                    }
                    LotteryDialog.this.getLuxuryInfo();
                }

                @Override // io.reactivex.Observer
                public void onError(Throwable th) {
                    LotteryDialog.this.getLuxuryInfo();
                }
            });
        } else {
            getLuxuryInfo();
        }
    }

    public /* synthetic */ LotteryTurntableInfoEntity lambda$sendLuxuryTurntableRequest$13$LotteryDialog(Boolean bool) throws Exception {
        return getLocalCacheTurntableInfo(true, ConstantUtils.LUXURY_TURNTABLE_KEY);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void getLuxuryInfo() {
        ApiRetrofit.getInstance().getApiService().getTurntableAwardInfoService(new RequestParams().getTurntableAwardInfoParams(this.liveId, true)).map(new ServerResultFunction<LotteryTurntableInfoEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass29 */
        }).flatMap(new Function() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$LotteryDialog$Poyw4BSphg7GrwetxJRwJW_tcF0 */

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) throws Exception {
                return LotteryDialog.this.lambda$getLuxuryInfo$14$LotteryDialog((LotteryTurntableInfoEntity) obj);
            }
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<LotteryTurntableInfoEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass28 */

            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
                if (LotteryDialog.this.isLuxuryLoading) {
                    LotteryDialog.this.showRotateLoadingView();
                }
            }

            public void onNext(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
                if (lotteryTurntableInfoEntity == null) {
                    LotteryDialog.this.isLoadingLuxurySuccess = false;
                    if (LotteryDialog.this.isLuxuryLoading) {
                        LotteryDialog.this.showRotateFailView();
                        return;
                    }
                    return;
                }
                LotteryDialog.this.dealLuxuryTurntableInfo(lotteryTurntableInfoEntity);
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                th.printStackTrace();
                LotteryDialog.this.isLoadingLuxurySuccess = false;
                if (LotteryDialog.this.isLuxuryLoading) {
                    LotteryDialog.this.showRotateFailView();
                }
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                LotteryDialog.this.isLoadingLuxurySuccess = true;
                LotteryDialog.this.showRotateContentView();
            }
        });
    }

    public /* synthetic */ ObservableSource lambda$getLuxuryInfo$14$LotteryDialog(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) throws Exception {
        putLocalCacheTurntableInfo(true, ConstantUtils.LUXURY_TURNTABLE_KEY, lotteryTurntableInfoEntity);
        return Observable.just(lotteryTurntableInfoEntity);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void dealLuxuryTurntableInfo(LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
        TurntableMode turntableMode = lotteryTurntableInfoEntity.turntableInfoData;
        LotteryBoomDetailEntity lotteryBoomDetailEntity = lotteryTurntableInfoEntity.boomDetail;
        int i = lotteryTurntableInfoEntity.luckValue;
        if (i == 0) {
            this.luxuryProgress = i;
        } else {
            this.luxuryProgress = Math.max(this.luxuryProgress, i);
        }
        this.luxuryVersion = lotteryTurntableInfoEntity.version;
        LuckPanView.Builder builder = new LuckPanView.Builder();
        builder.setmColors(turntableMode.bgColors);
        builder.setmNum(turntableMode.prizeNum);
        builder.setmName(turntableMode.prizeNames);
        builder.setmIcons(turntableMode.bitmaps);
        builder.setmTypeNum(turntableMode.bgColors.length);
        builder.setCodeList(turntableMode.codes);
        builder.setBoomStatus(lotteryBoomDetailEntity == null ? -1 : lotteryBoomDetailEntity.boomStatus);
        builder.setBoomMultiple(lotteryBoomDetailEntity == null ? 0 : lotteryBoomDetailEntity.boomMultiple);
        builder.build();
        this.luxuryLuckPanView.setConfig(builder);
        this.luxuryLuckPanView.setProgress((float) this.luxuryProgress);
        this.luxuryBoomView.initData(lotteryTurntableInfoEntity.boomDetail);
        updateLuckyValue();
        if (lotteryTurntableInfoEntity.isBoomStatus()) {
            this.luxuryProgress = TbsListener.ErrorCode.INFO_CODE_BASE;
            this.luxuryLuckPanView.setProgress((float) this.luxuryProgress);
            this.luxuryLuckPanView.startBoom();
            this.luxuryBoomView.setVisibility(View.INVISIBLE);
            this.luxuryBoomView.showBoomCountDown();
            if (this.isLuxury) {
                initBoomBgViewVisibility(isLuxuryBoomStatus());
                if (SPUtils.getInstance().getBoolean(ConstantUtils.LOAD_LUXURY_BOOM_ANIM) || lotteryBoomDetailEntity.boomRemainTime < 5) {
                    initBoomViewVisibility();
                    return;
                }
                SPUtils.getInstance().put(ConstantUtils.LOAD_LUXURY_BOOM_ANIM, true);
                loadBoomAnim();
            }
        }
    }

    public void executeBoom(boolean z) {
        if (z) {
            if (!this.isLuxuryBooming) {
                this.isLuxuryBooming = true;
                SPUtils.getInstance().put(ConstantUtils.LOAD_LUXURY_BOOM_ANIM, false);
                sendAgainLuxuryTurntableRequest();
            }
        } else if (!this.isGeneralBooming) {
            this.isGeneralBooming = true;
            SPUtils.getInstance().put(ConstantUtils.LOAD_GENERAL_BOOM_ANIM, false);
            sendAgainTurntableRequest();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendAnchorTopRequest() {
        ApiRetrofit.getInstance().getApiService().getTurntableAnchorRankService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<AnchorEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass31 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<List<AnchorEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass30 */

            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
                LotteryDialog.this.tvLoadingText.setVisibility(View.VISIBLE);
                LotteryDialog.this.llTopAnchorBg.setVisibility(View.INVISIBLE);
                LotteryDialog.this.recyclerViewUser.setVisibility(View.INVISIBLE);
            }

            public void onNext(List<AnchorEntity> list) {
                if (list != null) {
                    LotteryDialog.this.anchorTopHeadView.initData(list);
                    if (!list.isEmpty() && list.size() <= 3) {
                        LotteryDialog.this.anchorAdapter.setNewData(LotteryDialog.this.getEmptyAnchorList());
                    } else if (list.size() > 3) {
                        LotteryDialog.this.anchorAdapter.setNewData(list.subList(3, list.size()));
                    }
                }
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                LotteryDialog.this.tvLoadingText.setVisibility(View.INVISIBLE);
                LotteryDialog lotteryDialog = LotteryDialog.this;
                lotteryDialog.loadTopContentView(lotteryDialog.tvTopAnchor.isSelected());
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                LotteryDialog.this.tvLoadingText.setVisibility(View.INVISIBLE);
                LotteryDialog lotteryDialog = LotteryDialog.this;
                lotteryDialog.loadTopContentView(lotteryDialog.tvTopAnchor.isSelected());
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendUserTopRequest() {
        ApiRetrofit.getInstance().getApiService().getTurntableUserRankService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<List<LotteryUserRankEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass33 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<List<LotteryUserRankEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass32 */

            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
                LotteryDialog.this.tvLoadingText.setVisibility(View.VISIBLE);
                LotteryDialog.this.llTopAnchorBg.setVisibility(View.INVISIBLE);
                LotteryDialog.this.recyclerViewUser.setVisibility(View.INVISIBLE);
            }

            public void onNext(List<LotteryUserRankEntity> list) {
                if (list != null) {
                    LotteryDialog.this.userAdapter.setNewData(list);
                }
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                LotteryDialog.this.tvLoadingText.setVisibility(View.INVISIBLE);
                LotteryDialog lotteryDialog = LotteryDialog.this;
                lotteryDialog.loadTopContentView(lotteryDialog.tvTopAnchor.isSelected());
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                LotteryDialog.this.tvLoadingText.setVisibility(View.INVISIBLE);
                LotteryDialog lotteryDialog = LotteryDialog.this;
                lotteryDialog.loadTopContentView(lotteryDialog.tvTopAnchor.isSelected());
            }
        });
    }

    private void sendRecordRequest(String str, final boolean z) {
        ApiRetrofit.getInstance().getApiService().getLotteryDrawRecordService(new RequestParams().getTurntableDrawRecordParams(this.pageNum, str)).map(new ServerResultFunction<HttpResultPageModel<LotteryRecordEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass35 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<HttpResultPageModel<LotteryRecordEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass34 */

            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
                if (z) {
                    LotteryDialog.this.tvLoadingText.setVisibility(View.VISIBLE);
                    LotteryDialog.this.recordRefreshLayout.setVisibility(View.INVISIBLE);
                    LotteryDialog.this.webView.setVisibility(View.INVISIBLE);
                }
            }

            public void onNext(HttpResultPageModel<LotteryRecordEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    if (z) {
                        LotteryDialog.this.recordAdapter.replaceData(httpResultPageModel.dataList);
                    } else {
                        LotteryDialog.this.recordAdapter.addData((Collection) httpResultPageModel.dataList);
                    }
                    AppUtils.updateRefreshLayoutFinishStatus(LotteryDialog.this.recordRefreshLayout, httpResultPageModel.isMorePage(), z);
                }
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                if (!z) {
                    LotteryDialog.this.recordRefreshLayout.finishLoadMore();
                    return;
                }
                LotteryDialog.this.tvLoadingText.setVisibility(View.INVISIBLE);
                LotteryDialog.this.recordRefreshLayout.setVisibility(View.VISIBLE);
                LotteryDialog.this.webView.setVisibility(View.INVISIBLE);
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                if (z) {
                    LotteryDialog.this.tvLoadingText.setVisibility(View.INVISIBLE);
                    LotteryDialog.this.recordRefreshLayout.setVisibility(View.VISIBLE);
                    LotteryDialog.this.webView.setVisibility(View.INVISIBLE);
                }
            }
        });
    }

    private void sendLuckValueRequest() {
        ApiRetrofit.getInstance().getApiService().getLuckValueService(new RequestParams().getTurntableLuckValueList(this.liveId)).map(new ServerResultFunction<LuckValueEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass38 */
        }).onErrorResumeNext(new HttpResultFunction()).delay(10, TimeUnit.SECONDS).repeatWhen(new Function<Observable<Object>, ObservableSource<?>>() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass37 */

            public ObservableSource<?> apply(Observable<Object> observable) throws Exception {
                return observable.flatMap(new Function<Object, ObservableSource<?>>() {
                    /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass37.AnonymousClass1 */

                    @Override // io.reactivex.functions.Function
                    public ObservableSource<?> apply(Object obj) throws Exception {
                        return Observable.just(1).delay(10, TimeUnit.SECONDS);
                    }
                });
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.PAUSE)).subscribe(new SimpleRxObserver<LuckValueEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass36 */

            public void accept(LuckValueEntity luckValueEntity) {
                if (luckValueEntity != null) {
                    int i = luckValueEntity.normalLuckValue;
                    if (i == 0) {
                        LotteryDialog.this.generalProgress = i;
                    } else {
                        LotteryDialog lotteryDialog = LotteryDialog.this;
                        lotteryDialog.generalProgress = Math.max(lotteryDialog.generalProgress, luckValueEntity.normalLuckValue);
                    }
                    int i2 = luckValueEntity.richLuckValue;
                    if (i2 == 0) {
                        LotteryDialog.this.luxuryProgress = i2;
                    } else {
                        LotteryDialog lotteryDialog2 = LotteryDialog.this;
                        lotteryDialog2.luxuryProgress = Math.max(lotteryDialog2.luxuryProgress, luckValueEntity.richLuckValue);
                    }
                    LotteryDialog.this.luxuryLuckPanView.setProgress((float) LotteryDialog.this.luxuryProgress);
                    LotteryDialog.this.generalLuckPanView.setProgress((float) LotteryDialog.this.generalProgress);
                    LotteryDialog.this.updateLuckyValue();
                }
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }

    private void sendLuckReportRequest() {
        ApiRetrofit.getInstance().getApiService().getTurntableLuckReportService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<HttpResultPageModel<LotteryLuckReportEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass40 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.PAUSE)).subscribe(new Observer<HttpResultPageModel<LotteryLuckReportEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.LotteryDialog.AnonymousClass39 */

            @Override // io.reactivex.Observer
            public void onComplete() {
            }

            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
            }

            public void onNext(HttpResultPageModel<LotteryLuckReportEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    List<LotteryLuckReportEntity> list = httpResultPageModel.dataList;
                    if (LotteryDialog.this.marqueeViewNotice.isFlipping()) {
                        LotteryDialog.this.marqueeViewNotice.stopFlipping();
                    }
                    if (list == null || list.size() <= 0) {
                        LotteryDialog.this.marqueeViewRoot.setVisibility(View.INVISIBLE);
                        return;
                    }
                    LotteryDialog.this.marqueeViewRoot.setVisibility(View.VISIBLE);
                    LotteryDialog.this.marqueeList.clear();
                    LotteryDialog.this.marqueeList.addAll(list);
                    LotteryDialog.this.initMarqueeViewNotice();
                }
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                th.printStackTrace();
                LotteryDialog.this.marqueeViewRoot.setVisibility(View.INVISIBLE);
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void updateTicketTypeValue(int i) {
        if (this.isLuxury) {
            this.luxuryTicketType = i;
        } else {
            this.generalTicketType = i;
        }
        updateTicketTypeViewSelected();
    }

    private void updateTicketTypeViewSelected() {
        String formatTicketTips = getClass().toString();
        int ticketTypeValue = getTicketTypeValue();
        this.lotteryTicketBtnView1.setItemSelected(ticketTypeValue == 1);
        this.lotteryTicketBtnView10.setItemSelected(ticketTypeValue == 10);
        this.lotteryTicketBtnView100.setItemSelected(ticketTypeValue == 100);
        String string = getString(R.string.fq_lottery_use_tips);
        if (ticketTypeValue == 1) {
            formatTicketTips = this.isLuxury ? formatTicketTips(3) : formatTicketTips(0);
        } else if (ticketTypeValue != 10) {
            if (ticketTypeValue == 100) {
                formatTicketTips = formatTicketTips(this.isLuxury ? 5 : 2);
            }
            this.tvTicketTips.setText(string);
        } else {
            formatTicketTips = this.isLuxury ? formatTicketTips(4) : formatTicketTips(1);
        }
        string = formatTicketTips;
        this.tvTicketTips.setText(string);
    }

    private String formatTicketTips(int i) {
        String[] stringArray = getResources().getStringArray(R.array.fq_lottery_ticket_tips);
        String[] stringArray2 = getResources().getStringArray(R.array.fq_lottery_ticket_gold);
        return String.format(stringArray[i], formatTipsPrice(stringArray2[i]));
    }

    private int getTicketTypeValue() {
        return this.isLuxury ? this.luxuryTicketType : this.generalTicketType;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void initContentView(int i) {
        this.contentType = i;
        int i2 = 0;
        this.ivBack.setVisibility(i == 1 ? View.INVISIBLE : View.VISIBLE);
        this.ivLotteryTopLuck.setVisibility(i == 1 ? View.VISIBLE : View.INVISIBLE);
        this.llLotteryContentBg.setVisibility(i == 1 ? View.VISIBLE : View.INVISIBLE);
        this.llTopContentBg.setVisibility(i == 2 ? View.VISIBLE : View.INVISIBLE);
        LinearLayout linearLayout = this.llMoreContentBg;
        if (!(i == 3 || i == 4)) {
            i2 = 4;
        }
        linearLayout.setVisibility(i2);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initTopContentView(boolean z) {
        this.tvTopAnchor.setSelected(z);
        this.tvTopUser.setSelected(!z);
        this.tvTopTips.setText(z ? R.string.fq_lottery_anchor_top_tips : R.string.fq_lottery_user_top_tips);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void loadTopContentView(boolean z) {
        int i = 0;
        this.llTopAnchorBg.setVisibility(z ? View.VISIBLE : View.INVISIBLE);
        RecyclerView recyclerView = this.recyclerViewUser;
        if (z) {
            i = 4;
        }
        recyclerView.setVisibility(i);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showRotateLoadingView() {
        this.tvLoadingText.setVisibility(View.VISIBLE);
        if (this.llLotteryContentBg.getVisibility() == View.VISIBLE) {
            this.flRotateContentView.setVisibility(View.INVISIBLE);
            this.llTicketBtnContentBg.setVisibility(View.INVISIBLE);
            this.tvLuckyValue.setVisibility(View.INVISIBLE);
            return;
        }
        this.llLotteryContentBg.setVisibility(View.INVISIBLE);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void showRotateContentView() {
        int i = 4;
        this.tvLoadingText.setVisibility(View.INVISIBLE);
        this.llLoadingFailBg.setVisibility(View.INVISIBLE);
        if (this.llLotteryContentBg.getVisibility() != View.VISIBLE) {
            LinearLayout linearLayout = this.llLotteryContentBg;
            if (this.contentType == 1) {
                i = 0;
            }
            linearLayout.setVisibility(i);
        }
        if (this.flRotateContentView.getVisibility() != View.VISIBLE) {
            this.flRotateContentView.setVisibility(View.VISIBLE);
            this.llTicketBtnContentBg.setVisibility(View.VISIBLE);
            this.tvLuckyValue.setVisibility(View.VISIBLE);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showRotateFailView() {
        this.tvLoadingText.setVisibility(View.INVISIBLE);
        this.llLoadingFailBg.setVisibility(View.VISIBLE);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private List<AnchorEntity> getEmptyAnchorList() {
        ArrayList arrayList = new ArrayList();
        AnchorEntity anchorEntity = new AnchorEntity();
        anchorEntity.nickname = "";
        arrayList.add(anchorEntity);
        return arrayList;
    }

    public TurntableMode getTurntableDataModel(boolean z, Map<String, LotteryPrizeEntity> map) {
        TurntableMode turntableMode = new TurntableMode();
        if (map == null) {
            return null;
        }
        Integer[] numArr = new Integer[9];
        String[] strArr = new String[9];
        String[] strArr2 = new String[9];
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            numArr[0] = getItemBgColor(0, map);
            strArr[0] = getItemPrizeNum(0, map);
            strArr2[0] = getItemPrizeName(0, map);
            arrayList.add(getItemBitmap(0, map));
            arrayList2.add(0);
            numArr[1] = getItemBgColor(5, map);
            strArr[1] = getItemPrizeNum(5, map);
            strArr2[1] = getItemPrizeName(5, map);
            arrayList.add(getItemBitmap(5, map));
            arrayList2.add(5);
            numArr[2] = getItemBgColor(2, map);
            strArr[2] = getItemPrizeNum(2, map);
            strArr2[2] = getItemPrizeName(2, map);
            arrayList.add(getItemBitmap(2, map));
            arrayList2.add(2);
            numArr[3] = getItemBgColor(7, map);
            strArr[3] = getItemPrizeNum(7, map);
            strArr2[3] = getItemPrizeName(7, map);
            arrayList.add(getItemBitmap(7, map));
            arrayList2.add(7);
            numArr[4] = getItemBgColor(4, map);
            strArr[4] = getItemPrizeNum(4, map);
            strArr2[4] = getItemPrizeName(4, map);
            arrayList.add(getItemBitmap(4, map));
            arrayList2.add(4);
            numArr[5] = getItemBgColor(1, map);
            strArr[5] = getItemPrizeNum(1, map);
            strArr2[5] = getItemPrizeName(1, map);
            arrayList.add(getItemBitmap(1, map));
            arrayList2.add(1);
            numArr[6] = getItemBgColor(8, map);
            strArr[6] = getItemPrizeNum(8, map);
            strArr2[6] = getItemPrizeName(8, map);
            arrayList.add(getItemBitmap(8, map));
            arrayList2.add(8);
            numArr[7] = getItemBgColor(3, map);
            strArr[7] = getItemPrizeNum(3, map);
            strArr2[7] = getItemPrizeName(3, map);
            arrayList.add(getItemBitmap(3, map));
            arrayList2.add(3);
            numArr[8] = getItemBgColor(6, map);
            strArr[8] = getItemPrizeNum(6, map);
            strArr2[8] = getItemPrizeName(6, map);
            arrayList.add(getItemBitmap(6, map));
            arrayList2.add(6);
        } else {
            numArr[0] = getItemBgColor(0, map);
            strArr[0] = getItemPrizeNum(0, map);
            strArr2[0] = getItemPrizeName(0, map);
            arrayList.add(getItemBitmap(0, map));
            arrayList2.add(0);
            numArr[1] = getItemBgColor(7, map);
            strArr[1] = getItemPrizeNum(7, map);
            strArr2[1] = getItemPrizeName(7, map);
            arrayList.add(getItemBitmap(7, map));
            arrayList2.add(7);
            numArr[2] = getItemBgColor(2, map);
            strArr[2] = getItemPrizeNum(2, map);
            strArr2[2] = getItemPrizeName(2, map);
            arrayList.add(getItemBitmap(2, map));
            arrayList2.add(2);
            numArr[3] = getItemBgColor(5, map);
            strArr[3] = getItemPrizeNum(5, map);
            strArr2[3] = getItemPrizeName(5, map);
            arrayList.add(getItemBitmap(5, map));
            arrayList2.add(5);
            numArr[4] = getItemBgColor(6, map);
            strArr[4] = getItemPrizeNum(6, map);
            strArr2[4] = getItemPrizeName(6, map);
            arrayList.add(getItemBitmap(6, map));
            arrayList2.add(6);
            numArr[5] = getItemBgColor(1, map);
            strArr[5] = getItemPrizeNum(1, map);
            strArr2[5] = getItemPrizeName(1, map);
            arrayList.add(getItemBitmap(1, map));
            arrayList2.add(1);
            numArr[6] = getItemBgColor(4, map);
            strArr[6] = getItemPrizeNum(4, map);
            strArr2[6] = getItemPrizeName(4, map);
            arrayList.add(getItemBitmap(4, map));
            arrayList2.add(4);
            numArr[7] = getItemBgColor(8, map);
            strArr[7] = getItemPrizeNum(8, map);
            strArr2[7] = getItemPrizeName(8, map);
            arrayList.add(getItemBitmap(8, map));
            arrayList2.add(8);
            numArr[8] = getItemBgColor(3, map);
            strArr[8] = getItemPrizeNum(3, map);
            strArr2[8] = getItemPrizeName(3, map);
            arrayList.add(getItemBitmap(3, map));
            arrayList2.add(3);
        }
        turntableMode.bgColors = numArr;
        turntableMode.prizeNum = strArr;
        turntableMode.prizeNames = strArr2;
        turntableMode.bitmaps = arrayList;
        turntableMode.codes = arrayList2;
        return turntableMode;
    }

    private LotteryPrizeEntity getLotteryPrizeEntityOfMap(String str, Map<String, LotteryPrizeEntity> map) {
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x004a A[RETURN] */
    private String getAreaBgColor(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode != -734239628) {
            if (hashCode != 112785) {
                if (hashCode == 3027034 && str.equals("blue")) {
                    c = 2;
                    if (c != 0) {
                        return "#FFECA2";
                    }
                    if (c != 1) {
                        return c != 2 ? "#FFFFFF" : "#D4E9FF";
                    }
                    return "#FFD4D4";
                }
            } else if (str.equals("red")) {
                c = 1;
                if (c != 0) {
                }
            }
        } else if (str.equals("yellow")) {
            c = 0;
            if (c != 0) {
            }
        }
        c = 65535;
        if (c != 0) {
        }
        return "#FFD4D4";
    }

    private Bitmap getBitmap(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.defaultPrizeBitmap;
        }
        try {
            return (Bitmap) Glide.with(this).asBitmap().load(GlideUtils.formatDownUrl(str)).submit(80, 80).get();
        } catch (ExecutionException e) {
            e.printStackTrace();
            return this.defaultPrizeBitmap;
        } catch (InterruptedException e2) {
            e2.printStackTrace();
            return this.defaultPrizeBitmap;
        }
    }

    private Integer getItemBgColor(int i, Map<String, LotteryPrizeEntity> map) {
        LotteryPrizeEntity lotteryPrizeEntityOfMap = getLotteryPrizeEntityOfMap(String.valueOf(i), map);
        if (lotteryPrizeEntityOfMap == null) {
            return Integer.valueOf(Color.parseColor("#FFFFFF"));
        }
        try {
            return Integer.valueOf(Color.parseColor(getAreaBgColor(lotteryPrizeEntityOfMap.color)));
        } catch (Exception unused) {
            return Integer.valueOf(Color.parseColor("#FFFFFF"));
        }
    }

    private String getItemPrizeNum(int i, Map<String, LotteryPrizeEntity> map) {
        LotteryPrizeEntity lotteryPrizeEntityOfMap = getLotteryPrizeEntityOfMap(String.valueOf(i), map);
        return lotteryPrizeEntityOfMap != null ? lotteryPrizeEntityOfMap.propNum : "";
    }

    private String getItemPrizeName(int i, Map<String, LotteryPrizeEntity> map) {
        LotteryPrizeEntity lotteryPrizeEntityOfMap = getLotteryPrizeEntityOfMap(String.valueOf(i), map);
        return lotteryPrizeEntityOfMap != null ? lotteryPrizeEntityOfMap.propName : "";
    }

    private Bitmap getItemBitmap(int i, Map<String, LotteryPrizeEntity> map) {
        LotteryPrizeEntity lotteryPrizeEntityOfMap = getLotteryPrizeEntityOfMap(String.valueOf(i), map);
        if (lotteryPrizeEntityOfMap == null) {
            return this.defaultPrizeBitmap;
        }
        if (NumberUtils.string2int(lotteryPrizeEntityOfMap.propNum) == 0) {
            return BitmapFactory.decodeResource(getResources(), R.drawable.fq_ic_lottery_turntable_xxcy);
        }
        return getBitmap(lotteryPrizeEntityOfMap.propUrl);
    }

    private LotteryTurntableInfoEntity getLocalCacheTurntableInfo(boolean z, String str) {
        Map<String, LotteryPrizeEntity> map;
        LotteryTurntableInfoEntity lotteryTurntableInfoEntity = (LotteryTurntableInfoEntity) CacheDiskUtils.getInstance().getParcelable(str, LotteryTurntableInfoEntity.CREATOR);
        if (!(lotteryTurntableInfoEntity == null || (map = lotteryTurntableInfoEntity.turntableAward) == null || map.isEmpty())) {
            lotteryTurntableInfoEntity.turntableInfoData = getTurntableDataModel(z, lotteryTurntableInfoEntity.turntableAward);
        }
        return lotteryTurntableInfoEntity;
    }

    private LotteryTurntableInfoEntity putLocalCacheTurntableInfo(boolean z, String str, LotteryTurntableInfoEntity lotteryTurntableInfoEntity) {
        if (lotteryTurntableInfoEntity.isBoomStatus()) {
            CacheDiskUtils.getInstance().put(str, new LotteryTurntableInfoEntity());
        } else {
            CacheDiskUtils.getInstance().put(str, lotteryTurntableInfoEntity);
        }
        lotteryTurntableInfoEntity.turntableInfoData = getTurntableDataModel(z, lotteryTurntableInfoEntity.turntableAward);
        return lotteryTurntableInfoEntity;
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x0071 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0072  */
    private void turntableDrawEventReport() {
        String str= getClass().toString();
        if (this.isLuxury) {
            if (isLuxuryBoomStatus()) {
                int i = this.luxuryTicketType;
                if (i == 1) {
                    str = "ZP_luxury_eggs_1";
                } else if (i == 10) {
                    str = "ZP_luxury_eggs_10";
                } else if (i == 100) {
                    str = "ZP_luxury_eggs_100";
                }
                if (!TextUtils.isEmpty(str)) {
                    SLLiveSDK.getSingleton().statisticsReport(str);
                    return;
                }
                return;
            }
            int i2 = this.luxuryTicketType;
            if (i2 == 1) {
                str = "ZP_luxury_1";
            } else if (i2 == 10) {
                str = "ZP_luxury_10";
            } else if (i2 == 100) {
                str = "ZP_luxury_100";
            }
            if (!TextUtils.isEmpty(str)) {
            }
        } else if (isGeneralBoomStatus()) {
            int i3 = this.generalTicketType;
            if (i3 == 1) {
                str = "ZP_ordinary_eggs_1";
            } else if (i3 == 10) {
                str = "ZP_ordinary_eggs_10";
            } else if (i3 == 100) {
                str = "ZP_ordinary_eggs_100";
            }
            if (!TextUtils.isEmpty(str)) {
            }
        } else {
            int i4 = this.generalTicketType;
            if (i4 == 1) {
                str = "ZP_ordinary_1";
            } else if (i4 == 10) {
                str = "ZP_ordinary_10";
            } else if (i4 == 100) {
                str = "ZP_ordinary_100";
            }
            if (!TextUtils.isEmpty(str)) {
            }
        }
        str = "";
        if (!TextUtils.isEmpty(str)) {
        }
    }

    /* access modifiers changed from: private */
    public class Html5WebViewClient extends Html5WebView.BaseWebViewClient {
        private Html5WebViewClient() {
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            LotteryDialog.this.tvLoadingText.setVisibility(View.VISIBLE);
            LotteryDialog.this.recordRefreshLayout.setVisibility(View.INVISIBLE);
            LotteryDialog.this.webView.setVisibility(View.INVISIBLE);
        }

        @Override // com.tencent.smtt.sdk.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            LotteryDialog.this.tvLoadingText.setVisibility(View.INVISIBLE);
            LotteryDialog.this.recordRefreshLayout.setVisibility(View.INVISIBLE);
            LotteryDialog.this.webView.setVisibility(View.VISIBLE);
        }
    }

    public void setUserBalanceTip(@StringRes int i) {
        TextView textView = this.tvPrice;
        if (textView != null) {
            textView.setText(i);
        }
    }

    public void setUserBalance(double d) {
        this.myBalance = d;
        TextView textView = this.tvPrice;
        if (textView != null) {
            textView.setText(AppUtils.formatDisplayPrice(d, true));
        }
    }

    private String formatTipsPrice(String str) {
        return String.valueOf(new Double(NumberUtils.mul(AppUtils.changeF2Y(String.valueOf(getLuckyGiftPrice())), NumberUtils.string2Double(str))).longValue());
    }

    private long getLuckyGiftPrice() {
        GiftDownloadItemEntity luckyGiftItem = GiftDownLoadManager.getInstance().getLuckyGiftItem();
        if (luckyGiftItem != null) {
            return NumberUtils.string2long(luckyGiftItem.price);
        }
        return 100;
    }

    private void setTextViewLeftDrawable(TextView textView) {
        Drawable drawable = ContextCompat.getDrawable(this.mContext, R.drawable.fq_ic_placeholder_gold);
        drawable.setBounds(0, 0, ConvertUtils.dp2px(20.0f), ConvertUtils.dp2px(20.0f));
        Drawable drawable2 = ContextCompat.getDrawable(this.mContext, R.drawable.fq_ic_lottery_arrow_y);
        drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
        textView.setCompoundDrawables(drawable, null, drawable2, null);
    }
}
