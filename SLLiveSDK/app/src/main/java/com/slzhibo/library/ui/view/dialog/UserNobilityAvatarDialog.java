package com.slzhibo.library.ui.view.dialog;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
//import android.support.annotation.DrawableRes;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.DrawableRes;

import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.UserCardEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.activity.live.AnchorImpressionActivity;
import com.slzhibo.library.ui.interfaces.OnUserCardCallback;
import com.slzhibo.library.ui.view.custom.UserCardFunctionView;
import com.slzhibo.library.ui.view.custom.UserGradeView;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class UserNobilityAvatarDialog extends BaseDialogFragment {
    private AnchorEntity anchorEntity;
    private String appId;
    private String avatar;
    private String expGrade;
    private int fansCount = 0;
    private FrameLayout flAvatarBg;
    private String gender;
    private int guardType;
    private boolean isManager;
    private boolean isReport = false;
    private boolean isShowImpression = false;
    private ImageView ivAvatar;
    private ImageView ivBadge;
    private ImageView ivCardBg;
    private ImageView ivCardFrame;
    private ImageView ivClose;
    private ImageView ivGender;
    private int liveType = 2;
    private LinearLayout llAttentionBg;
    private LinearLayout llRoomNumFansBg;
    private LinearLayout llUserIconBg;
    private String nickName;
    private int nobleGrade;
    private OnUserCardCallback onAnchorCardCallback;
    private String openId;
    private RelativeLayout rlContentBg;
    private String role;
    private String totalAchieveCount = "0";
    private TextView tvAttention;
    private TextView tvFansNum;
    private TextView tvHomepage;
    private TextView tvManage;
    private TextView tvMarkContent;
    private TextView tvNickname;
    private TextView tvRoomNumber;
    private TextView tvToNobility;
    private UserCardFunctionView userCardFunctionView;
    private UserGradeView userGradeView;
    private String userId;
    private String userRole;

    private int getCardBgTopMargin(int i) {
        switch (i) {
            case 1:
                return 12;
            case 2:
            case 3:
                return 25;
            case 4:
                return 20;
            case 5:
                return 25;
            case 6:
                return 35;
            case 7:
                return 30;
            default:
                return 12;
        }
    }

    private int getIVCloseTopMargin(int i) {
        if (i == 1 || i == 2) {
            return 10;
        }
        return (i == 4 || i == 5 || i == 6 || i == 7) ? 12 : 15;
    }

    private int getManageTopMargin(int i) {
        if (i == 1 || i == 2) {
            return 8;
        }
        if (i != 4) {
            return (i == 5 || i == 7) ? 12 : 15;
        }
        return 10;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.83d;
    }

    public static UserNobilityAvatarDialog newInstance(UserEntity userEntity, boolean z, OnUserCardCallback onUserCardCallback) {
        AnchorEntity formatAnchorEntity = AppUtils.formatAnchorEntity(userEntity);
        if (AppUtils.isAnchor(userEntity.getUserRole())) {
            return newInstance(formatAnchorEntity, 2, z, false, false, onUserCardCallback);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
        bundle.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, formatAnchorEntity);
        UserNobilityAvatarDialog userNobilityAvatarDialog = new UserNobilityAvatarDialog();
        userNobilityAvatarDialog.setArguments(bundle);
        userNobilityAvatarDialog.setOnUserCardCallback(onUserCardCallback);
        return userNobilityAvatarDialog;
    }

    public static UserNobilityAvatarDialog newInstance(AnchorEntity anchorEntity2, OnUserCardCallback onUserCardCallback) {
        return newInstance(anchorEntity2, 2, onUserCardCallback);
    }

    public static UserNobilityAvatarDialog newInstance(AnchorEntity anchorEntity2, int i, OnUserCardCallback onUserCardCallback) {
        return newInstance(anchorEntity2, i, true, true, true, onUserCardCallback);
    }

    public static UserNobilityAvatarDialog newInstance(AnchorEntity anchorEntity2, int i, boolean z, boolean z2, boolean z3, OnUserCardCallback onUserCardCallback) {
        Bundle bundle = new Bundle();
        if (AppUtils.isAnchorLiveType(i)) {
            String str = "1";
            anchorEntity2.userRole = str;
            if (!TextUtils.isEmpty(anchorEntity2.role)) {
                str = anchorEntity2.role;
            }
            anchorEntity2.role = str;
        }
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, z2);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, z3);
        bundle.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, i);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity2);
        UserNobilityAvatarDialog userNobilityAvatarDialog = new UserNobilityAvatarDialog();
        userNobilityAvatarDialog.setArguments(bundle);
        userNobilityAvatarDialog.setOnUserCardCallback(onUserCardCallback);
        return userNobilityAvatarDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.anchorEntity = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.isManager = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, true);
        this.isReport = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
        this.isShowImpression = getArgumentsBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
        this.liveType = bundle.getInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
        AnchorEntity anchorEntity2 = this.anchorEntity;
        if (anchorEntity2 != null) {
            this.userId = anchorEntity2.userId;
            this.nickName = anchorEntity2.nickname;
            this.avatar = anchorEntity2.avatar;
            this.gender = anchorEntity2.sex;
            String str = anchorEntity2.signature;
            this.role = anchorEntity2.role;
            this.userRole = anchorEntity2.userRole;
            this.expGrade = anchorEntity2.expGrade;
            this.appId = anchorEntity2.appId;
            this.openId = anchorEntity2.openId;
            this.guardType = NumberUtils.string2int(anchorEntity2.guardType);
            this.nobleGrade = this.anchorEntity.nobilityType;
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_live_nobility_avatar;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.rlContentBg = (RelativeLayout) view.findViewById(R.id.rl_content_bg);
        this.flAvatarBg = (FrameLayout) view.findViewById(R.id.fl_avatar_bg);
        this.ivCardBg = (ImageView) view.findViewById(R.id.iv_card_bg);
        this.ivCardFrame = (ImageView) view.findViewById(R.id.iv_card_frame);
        this.ivAvatar = (ImageView) view.findViewById(R.id.iv_avatar);
        this.ivBadge = (ImageView) view.findViewById(R.id.iv_badge);
        this.ivGender = (ImageView) view.findViewById(R.id.iv_gender);
        this.ivClose = (ImageView) view.findViewById(R.id.iv_close);
        this.tvNickname = (TextView) view.findViewById(R.id.tv_nick_name);
        this.tvRoomNumber = (TextView) view.findViewById(R.id.tv_room_number);
        this.llAttentionBg = (LinearLayout) view.findViewById(R.id.ll_attention_bg);
        this.llRoomNumFansBg = (LinearLayout) view.findViewById(R.id.ll_attention_fans_bg);
        this.llUserIconBg = (LinearLayout) view.findViewById(R.id.ll_user_icon_bg);
        this.tvManage = (TextView) view.findViewById(R.id.tv_manage);
        this.tvToNobility = (TextView) view.findViewById(R.id.tv_know);
        this.tvAttention = (TextView) view.findViewById(R.id.tv_attention);
        this.tvHomepage = (TextView) view.findViewById(R.id.tv_homepage);
        this.tvFansNum = (TextView) view.findViewById(R.id.tv_fans_num);
        this.userCardFunctionView = (UserCardFunctionView) view.findViewById(R.id.corner_user_grade);
        this.tvMarkContent = (TextView) view.findViewById(R.id.tv_mark_content);
        this.userGradeView = (UserGradeView) view.findViewById(R.id.user_grade_view);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.tvManage.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$UserNobilityAvatarDialog$IlSrbhtsvbhFo3d_d4uFm5sVcV8 */

            public final void onClick(View view) {
                UserNobilityAvatarDialog.this.lambda$initListener$0$UserNobilityAvatarDialog(view);
            }
        });
        this.tvToNobility.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$UserNobilityAvatarDialog$yOedCAqA1KKo4vktziyC6amt2M */

            public final void onClick(View view) {
                UserNobilityAvatarDialog.this.lambda$initListener$1$UserNobilityAvatarDialog(view);
            }
        });
        view.findViewById(R.id.iv_close).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$UserNobilityAvatarDialog$9SUHoZCmnSDkMOLbDeMWajLgDDA */

            public final void onClick(View view) {
                UserNobilityAvatarDialog.this.lambda$initListener$2$UserNobilityAvatarDialog(view);
            }
        });
        this.tvAttention.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$UserNobilityAvatarDialog$ggSMHRcoq1859Lu29ifWLn2VxQ */

            public final void onClick(View view) {
                UserNobilityAvatarDialog.this.lambda$initListener$3$UserNobilityAvatarDialog(view);
            }
        });
        this.tvHomepage.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$UserNobilityAvatarDialog$j9mxRrU1JWynA4OzfDDX1scqrwI */

            public final void onClick(View view) {
                UserNobilityAvatarDialog.this.lambda$initListener$4$UserNobilityAvatarDialog(view);
            }
        });
        this.userCardFunctionView.setOnFunctionViewListener(new UserCardFunctionView.UserCardFunctionViewListener() {
            /* class com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog.AnonymousClass1 */

            @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.UserCardFunctionViewListener
            public void onGuardClickListener() {
                if (UserNobilityAvatarDialog.this.onAnchorCardCallback != null) {
                    UserNobilityAvatarDialog.this.onAnchorCardCallback.onClickGuardListener();
                }
            }

            @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.UserCardFunctionViewListener
            public void onAchieveClickListener() {
                if (UserNobilityAvatarDialog.this.onAnchorCardCallback != null) {
                    UserNobilityAvatarDialog.this.dismiss();
                    UserNobilityAvatarDialog.this.onAnchorCardCallback.onUserAchieveListener(UserNobilityAvatarDialog.this.getUserAchieveUser(), UserNobilityAvatarDialog.this.totalAchieveCount);
                }
            }

            @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.UserCardFunctionViewListener
            public void onGiftWallClickListener() {
                if (UserNobilityAvatarDialog.this.onAnchorCardCallback != null) {
                    UserNobilityAvatarDialog.this.dismiss();
                    UserNobilityAvatarDialog.this.onAnchorCardCallback.onGiftWallClickListener(UserNobilityAvatarDialog.this.anchorEntity);
                }
            }

            @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.UserCardFunctionViewListener
            public void onImpressionClickListener() {
                if (UserNobilityAvatarDialog.this.isRestrictionUser() && !AppUtils.isAnchorLiveType(UserNobilityAvatarDialog.this.liveType)) {
                    UserNobilityAvatarDialog.this.dismiss();
                    Intent intent = new Intent(( UserNobilityAvatarDialog.this).mContext, AnchorImpressionActivity.class);
                    intent.putExtra(ConstantUtils.RESULT_ITEM, AppUtils.getAnchorImpressionEntity(UserNobilityAvatarDialog.this.anchorEntity));
                    ( UserNobilityAvatarDialog.this).mContext.startActivity(intent);
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$UserNobilityAvatarDialog(View view) {
        if (this.onAnchorCardCallback != null && isRestrictionUser()) {
            this.onAnchorCardCallback.onClickManageListener(view);
        }
    }

    public /* synthetic */ void lambda$initListener$1$UserNobilityAvatarDialog(View view) {
        if (isRestrictionUser() && !AppUtils.isAnchorLiveType(this.liveType)) {
            dismiss();
            OnUserCardCallback onUserCardCallback = this.onAnchorCardCallback;
            if (onUserCardCallback != null) {
                onUserCardCallback.onClickNobilityListener(view);
            }
        }
    }

    public /* synthetic */ void lambda$initListener$2$UserNobilityAvatarDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initListener$3$UserNobilityAvatarDialog(View view) {
        if (this.onAnchorCardCallback != null && isRestrictionUser() && this.anchorEntity != null && AppUtils.isAttentionUser(getContext(), this.anchorEntity.userId)) {
            this.onAnchorCardCallback.onClickAttentionListener(view);
            boolean isSelected = view.isSelected();
            int i = this.fansCount;
            this.fansCount = isSelected ? i + 1 : i - 1;
            if (this.fansCount < 0) {
                this.fansCount = 0;
            }
            this.tvAttention.setSelected(isSelected);
            this.tvAttention.setText(!isSelected ? R.string.fq_home_btn_attention : R.string.fq_home_btn_attention_yes);
            this.tvFansNum.setText(getFansStr());
        }
    }

    public /* synthetic */ void lambda$initListener$4$UserNobilityAvatarDialog(View view) {
        if (isRestrictionUser()) {
            dismiss();
            if (AppUtils.isAnchor(this.userRole)) {
                AppUtils.onUserHomepageListener(this.mContext, this.anchorEntity);
                return;
            }
            AppUtils.onUserHomepageListener(this.mContext, AppUtils.formatUserEntity(this.anchorEntity));
        }
    }

    @Override // android.support.v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onResume() {
        super.onResume();
        updateData();
        sendRequest();
    }

    @SuppressLint("WrongConstant")
    private void updateData() {
        boolean isAnchor = AppUtils.isAnchor(this.userRole);
        boolean z = SysConfigInfoManager.getInstance().isEnableUserHomepage() && !TextUtils.isEmpty(this.openId) && !TextUtils.isEmpty(this.appId);
        int i = 4;
        this.tvToNobility.setVisibility(AppUtils.isEnableNobility() ? View.VISIBLE : View.INVISIBLE);
        this.tvHomepage.setVisibility(SysConfigInfoManager.getInstance().isEnableAnchorHomepage() ? View.VISIBLE : View.GONE);
        initContentBgViewMarginLayoutParams(this.rlContentBg, this.nobleGrade);
        initViewTopMarginLayoutParams(this.ivCardBg, ConvertUtils.dp2px((float) getCardBgTopMargin(this.nobleGrade)));
        initViewTopMarginLayoutParams(this.tvManage, ConvertUtils.dp2px((float) getManageTopMargin(this.nobleGrade)));
        initViewTopMarginLayoutParams(this.ivClose, ConvertUtils.dp2px((float) getIVCloseTopMargin(this.nobleGrade)));
        this.flAvatarBg.setBackgroundResource(AppUtils.getNobilityAvatarBgDrawableRes(this.nobleGrade));
        this.ivCardBg.setImageResource(AppUtils.getNobilityCardBgDrawableRes(this.nobleGrade));
        this.ivBadge.setImageResource(AppUtils.getNobilityBadgeDrawableRes(this.nobleGrade));
        this.ivCardFrame.setImageResource(getCardFrameDrawableRes(this.nobleGrade));
        TextView textView = this.tvManage;
        if (this.isManager) {
            i = 0;
        }
        textView.setVisibility(i);
        this.tvNickname.setText(this.nickName);
        if (AppUtils.getGenderRes(this.gender) != -1) {
            this.ivGender.setImageResource(AppUtils.getGenderRes(this.gender));
        }
        AnchorEntity anchorEntity2 = this.anchorEntity;
        if (anchorEntity2 == null || !isAnchor) {
            this.llUserIconBg.setVisibility(View.VISIBLE);
            this.llRoomNumFansBg.setVisibility(View.GONE);
            if (z) {
                this.llAttentionBg.setVisibility(View.VISIBLE);
                this.tvAttention.setVisibility(View.GONE);
                this.tvHomepage.setVisibility(View.VISIBLE);
            } else {
                this.llAttentionBg.setVisibility(View.GONE);
            }
        } else {
            this.nickName = anchorEntity2.nickname;
            this.gender = anchorEntity2.sex;
            this.expGrade = anchorEntity2.expGrade;
            this.llUserIconBg.setVisibility(View.GONE);
            this.llAttentionBg.setVisibility(View.VISIBLE);
            this.llRoomNumFansBg.setVisibility(View.VISIBLE);
            this.tvRoomNumber.setText(getString(R.string.fq_room_id, this.anchorEntity.liveId));
            this.tvManage.setText(this.isReport ? R.string.fq_report : R.string.fq_manage);
            if (this.isReport) {
                this.tvManage.setVisibility((TextUtils.equals(this.anchorEntity.userId, UserInfoManager.getInstance().getUserId()) || !SysConfigInfoManager.getInstance().isEnableReport()) ? View.GONE : View.VISIBLE);
            } else {
                this.tvManage.setVisibility((!this.isManager || TextUtils.equals(this.anchorEntity.userId, UserInfoManager.getInstance().getUserId())) ? View.GONE : View.VISIBLE);
            }
            this.fansCount = NumberUtils.string2int(this.anchorEntity.followerCount, 0);
            this.tvFansNum.setText(getFansStr());
            this.tvAttention.setText(this.anchorEntity.isAttention() ? R.string.fq_home_btn_attention_yes : R.string.fq_home_btn_attention);
            this.tvAttention.setVisibility(TextUtils.equals(this.anchorEntity.userId, UserInfoManager.getInstance().getUserId()) ? View.GONE : View.VISIBLE);
            this.tvAttention.setSelected(this.anchorEntity.isAttention());
            this.tvHomepage.setVisibility(z ? View.VISIBLE : View.GONE);
            if (AppUtils.isAnchorLiveType(this.liveType)) {
                this.tvManage.setVisibility(View.GONE);
                this.llAttentionBg.setVisibility(View.GONE);
            } else {
                if (TextUtils.isEmpty(this.anchorEntity.liveId)) {
                    this.llUserIconBg.setVisibility(View.VISIBLE);
                    this.llRoomNumFansBg.setVisibility(View.GONE);
                }
                if (z) {
                    this.llAttentionBg.setVisibility(View.VISIBLE);
                    this.tvAttention.setVisibility(View.GONE);
                    this.tvHomepage.setVisibility(View.VISIBLE);
                } else {
                    this.llAttentionBg.setVisibility(View.GONE);
                }
            }
        }
        if (this.llUserIconBg.getVisibility() == View.VISIBLE) {
            this.tvMarkContent.setText("");
            this.userGradeView.initUserGradeMsg(this.expGrade, true);
        }
    }

    private void sendRequest() {
        ApiRetrofit.getInstance().getApiService().getUserCardService(new RequestParams().getUserCardParams(this.userId)).map(new ServerResultFunction<UserCardEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog.AnonymousClass3 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<UserCardEntity>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.UserNobilityAvatarDialog.AnonymousClass2 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                UserNobilityAvatarDialog.this.userCardFunctionView.setVisibility(View.INVISIBLE);
            }

            public void accept(UserCardEntity userCardEntity) {
                String str;
                boolean z;
                UserNobilityAvatarDialog.this.userCardFunctionView.setVisibility(View.VISIBLE);
                boolean isAnchor = AppUtils.isAnchor(UserNobilityAvatarDialog.this.userRole);
                boolean z2 = isAnchor && UserNobilityAvatarDialog.this.isShowImpression;
                UserNobilityAvatarDialog.this.totalAchieveCount = userCardEntity == null ? "0" : userCardEntity.getAchievementTotalNum();
                String str2 = UserNobilityAvatarDialog.this.expGrade;
                if (userCardEntity == null || TextUtils.isEmpty(userCardEntity.getAnchorGrade())) {
                    z = isAnchor;
                    str = str2;
                } else {
                    str = userCardEntity.getAnchorGrade();
                    z = true;
                }
                UserNobilityAvatarDialog.this.userCardFunctionView.initData(z, z2, str, UserNobilityAvatarDialog.this.nobleGrade, userCardEntity);
                if (userCardEntity != null) {
                    UserNobilityAvatarDialog.this.avatar = userCardEntity.avatar;
                    GlideUtils.loadAvatar(( UserNobilityAvatarDialog.this).mContext, UserNobilityAvatarDialog.this.ivAvatar, UserNobilityAvatarDialog.this.avatar, R.drawable.fq_ic_placeholder_avatar);
                    AppUtils.initUserCardDynamicMark(( UserNobilityAvatarDialog.this).mContext, UserNobilityAvatarDialog.this.tvMarkContent, UserNobilityAvatarDialog.this.userGradeView, UserNobilityAvatarDialog.this.role, UserNobilityAvatarDialog.this.expGrade, UserNobilityAvatarDialog.this.guardType, UserNobilityAvatarDialog.this.getMarks(userCardEntity.userMark), true);
                }
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                UserNobilityAvatarDialog.this.userCardFunctionView.setVisibility(View.INVISIBLE);
                UserNobilityAvatarDialog.this.totalAchieveCount = "0";
                AppUtils.initUserCardDynamicMark(( UserNobilityAvatarDialog.this).mContext, UserNobilityAvatarDialog.this.tvMarkContent, UserNobilityAvatarDialog.this.userGradeView, UserNobilityAvatarDialog.this.role, UserNobilityAvatarDialog.this.expGrade, UserNobilityAvatarDialog.this.guardType, UserNobilityAvatarDialog.this.getMarks(null), true);
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private List<String> getMarks(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (AppUtils.isAnchor(this.role) || AppUtils.isHouseManager(this.role)) {
            arrayList.add(ConstantUtils.ROLE_ICON_KEY);
        }
        if (AppUtils.isGuardUser(this.guardType)) {
            arrayList.add(ConstantUtils.GUARD_TYPE_ICON_KEY);
        }
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        arrayList.add(ConstantUtils.EXP_GRADE_ICON_KEY);
        return arrayList;
    }

    public void setOnUserCardCallback(OnUserCardCallback onUserCardCallback) {
        this.onAnchorCardCallback = onUserCardCallback;
    }

    public String getTargetId() {
        return this.userId;
    }

    private void initContentBgViewMarginLayoutParams(View view, int i) {
        int dp2px = ConvertUtils.dp2px((float) ((i == 1 || i == 2) ? 10 : 13));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.leftMargin = dp2px;
        layoutParams.rightMargin = dp2px;
        view.setLayoutParams(layoutParams);
    }

    private void initViewTopMarginLayoutParams(View view, int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        view.setLayoutParams(layoutParams);
    }

    @DrawableRes
    private int getCardFrameDrawableRes(int i) {
        switch (i) {
            case 1:
                return R.drawable.fq_ic_nobility_card_frame_1;
            case 2:
                return R.drawable.fq_ic_nobility_card_frame_2;
            case 3:
                return R.drawable.fq_ic_nobility_card_frame_3;
            case 4:
                return R.drawable.fq_ic_nobility_card_frame_4;
            case 5:
                return R.drawable.fq_ic_nobility_card_frame_5;
            case 6:
                return R.drawable.fq_ic_nobility_card_frame_6;
            case 7:
                return R.drawable.fq_ic_nobility_card_frame_7;
            default:
                return R.drawable.fq_ic_nobility_card_frame_1;
        }
    }

    private String getFansStr() {
        return getString(R.string.fq_fans) + ConstantUtils.PLACEHOLDER_STR_ONE + AppUtils.formatTenThousandUnit(String.valueOf(this.fansCount));
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private UserEntity getUserAchieveUser() {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(this.userId);
        userEntity.setAvatar(this.avatar);
        userEntity.setName(this.nickName);
        userEntity.setRole(this.role);
        userEntity.setUserRole(this.userRole);
        userEntity.setAppId(this.appId);
        userEntity.setOpenId(this.openId);
        return userEntity;
    }
}
