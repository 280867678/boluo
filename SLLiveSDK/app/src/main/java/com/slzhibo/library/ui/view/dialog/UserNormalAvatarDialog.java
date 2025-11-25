package com.slzhibo.library.ui.view.dialog;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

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

public class UserNormalAvatarDialog extends BaseDialogFragment {
    private AnchorEntity anchorEntity;
    private String appId;
    private String avatar;
    private String expGrade;
    private int fansCount = 0;
    private FrameLayout flManageBg;
    private String gender;
    private boolean isManager;
    private boolean isReport = false;
    private boolean isShowImpression = false;
    private ImageView ivAvatar;
    private ImageView ivGender;
    private ImageView ivMore;
    private int liveType = 2;
    private LinearLayout llBottomBg;
    private LinearLayout llRoomNumFansBg;
    private LinearLayout llUserIconBg;
    private String nickName;
    private OnUserCardCallback onUserCardCallback;
    private String openId;
    private String role;
    private String totalAchieveCount = "0";
    private TextView tvAttention;
    private TextView tvFansNum;
    private TextView tvHomepage;
    private TextView tvMarkContent;
    private TextView tvNickname;
    private TextView tvReport;
    private TextView tvRoomNumber;
    private UserCardFunctionView userCardFunctionView;
    private UserGradeView userGradeView;
    private String userId;
    private String userRole;

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.73d;
    }

    public static UserNormalAvatarDialog newInstance(UserEntity userEntity, boolean z, OnUserCardCallback onUserCardCallback2) {
        AnchorEntity formatAnchorEntity = AppUtils.formatAnchorEntity(userEntity);
        if (AppUtils.isAnchor(userEntity.getUserRole())) {
            return newInstance(formatAnchorEntity, 2, z, false, false, onUserCardCallback2);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_MANAGER, z);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_IMPRESSION, false);
        bundle.putBoolean(ConstantUtils.BUNDLE_VALUE_REPORT, false);
        bundle.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, formatAnchorEntity);
        UserNormalAvatarDialog userNormalAvatarDialog = new UserNormalAvatarDialog();
        userNormalAvatarDialog.setArguments(bundle);
        userNormalAvatarDialog.setOnUserCardCallback(onUserCardCallback2);
        return userNormalAvatarDialog;
    }

    public static UserNormalAvatarDialog newInstance(AnchorEntity anchorEntity2, OnUserCardCallback onUserCardCallback2) {
        return newInstance(anchorEntity2, 2, onUserCardCallback2);
    }

    public static UserNormalAvatarDialog newInstance(AnchorEntity anchorEntity2, int i, OnUserCardCallback onUserCardCallback2) {
        return newInstance(anchorEntity2, i, true, true, true, onUserCardCallback2);
    }

    public static UserNormalAvatarDialog newInstance(AnchorEntity anchorEntity2, int i, boolean z, boolean z2, boolean z3, OnUserCardCallback onUserCardCallback2) {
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
        UserNormalAvatarDialog userNormalAvatarDialog = new UserNormalAvatarDialog();
        userNormalAvatarDialog.setArguments(bundle);
        userNormalAvatarDialog.setOnUserCardCallback(onUserCardCallback2);
        return userNormalAvatarDialog;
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
        }
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_live_user_normal_avatar;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.ivAvatar = (ImageView) view.findViewById(R.id.iv_avatar);
        this.ivGender = (ImageView) view.findViewById(R.id.iv_gender);
        this.tvNickname = (TextView) view.findViewById(R.id.tv_nick_name);
        this.tvRoomNumber = (TextView) view.findViewById(R.id.tv_room_number);
        this.llBottomBg = (LinearLayout) view.findViewById(R.id.ll_bottom_bg);
        this.llRoomNumFansBg = (LinearLayout) view.findViewById(R.id.ll_attention_fans_bg);
        this.llUserIconBg = (LinearLayout) view.findViewById(R.id.ll_user_icon_bg);
        this.ivMore = (ImageView) view.findViewById(R.id.iv_more);
        this.userCardFunctionView = (UserCardFunctionView) view.findViewById(R.id.corner_user_grade);
        this.tvReport = (TextView) view.findViewById(R.id.tv_report);
        this.tvFansNum = (TextView) view.findViewById(R.id.tv_fans_num);
        this.tvAttention = (TextView) view.findViewById(R.id.tv_manage);
        this.flManageBg = (FrameLayout) view.findViewById(R.id.rl_manage_btn);
        this.tvHomepage = (TextView) view.findViewById(R.id.tv_homepage);
        this.tvMarkContent = (TextView) view.findViewById(R.id.tv_mark_content);
        this.userGradeView = (UserGradeView) view.findViewById(R.id.user_grade_view);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R.id.iv_close).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$UserNormalAvatarDialog$akWKPp2_IDQ_tpPu_DhCxPtKCzQ */

            public final void onClick(View view) {
                UserNormalAvatarDialog.this.lambda$initListener$0$UserNormalAvatarDialog(view);
            }
        });
        this.tvAttention.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$UserNormalAvatarDialog$IBGtf3Qvnl69i9wg3zqJ3RtzNg */

            public final void onClick(View view) {
                UserNormalAvatarDialog.this.lambda$initListener$1$UserNormalAvatarDialog(view);
            }
        });
        this.flManageBg.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$UserNormalAvatarDialog$xGkBdrP0kt11VF4fXPu76ZoRg5M */

            public final void onClick(View view) {
                UserNormalAvatarDialog.this.lambda$initListener$2$UserNormalAvatarDialog(view);
            }
        });
        this.tvHomepage.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$UserNormalAvatarDialog$Wx7om20e_LWi8jRuOrTuBxOreBs */

            public final void onClick(View view) {
                UserNormalAvatarDialog.this.lambda$initListener$3$UserNormalAvatarDialog(view);
            }
        });
        this.userCardFunctionView.setOnFunctionViewListener(new UserCardFunctionView.UserCardFunctionViewListener() {
            /* class com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog.AnonymousClass1 */

            @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.UserCardFunctionViewListener
            public void onGuardClickListener() {
                if (UserNormalAvatarDialog.this.onUserCardCallback != null) {
                    UserNormalAvatarDialog.this.onUserCardCallback.onClickGuardListener();
                }
            }

            @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.UserCardFunctionViewListener
            public void onAchieveClickListener() {
                if (UserNormalAvatarDialog.this.onUserCardCallback != null) {
                    UserNormalAvatarDialog.this.dismiss();
                    UserNormalAvatarDialog.this.onUserCardCallback.onUserAchieveListener(UserNormalAvatarDialog.this.getUserAchieveUser(), UserNormalAvatarDialog.this.totalAchieveCount);
                }
            }

            @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.UserCardFunctionViewListener
            public void onGiftWallClickListener() {
                if (UserNormalAvatarDialog.this.onUserCardCallback != null) {
                    UserNormalAvatarDialog.this.dismiss();
                    UserNormalAvatarDialog.this.onUserCardCallback.onGiftWallClickListener(UserNormalAvatarDialog.this.anchorEntity);
                }
            }

            @Override // com.slzhibo.library.ui.view.custom.UserCardFunctionView.UserCardFunctionViewListener
            public void onImpressionClickListener() {
                if (UserNormalAvatarDialog.this.isRestrictionUser() && !AppUtils.isAnchorLiveType(UserNormalAvatarDialog.this.liveType)) {
                    UserNormalAvatarDialog.this.dismiss();
                    Intent intent = new Intent(( UserNormalAvatarDialog.this).mContext, AnchorImpressionActivity.class);
                    intent.putExtra(ConstantUtils.RESULT_ITEM, AppUtils.getAnchorImpressionEntity(UserNormalAvatarDialog.this.anchorEntity));
                    ( UserNormalAvatarDialog.this).mContext.startActivity(intent);
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$UserNormalAvatarDialog(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initListener$1$UserNormalAvatarDialog(View view) {
        if (this.onUserCardCallback == null) {
            return;
        }
        if (AppUtils.isAnchorLiveType(this.liveType)) {
            this.onUserCardCallback.onClickAttentionListener(view);
        } else if (isRestrictionUser() && this.anchorEntity != null && AppUtils.isAttentionUser(getContext(), this.anchorEntity.userId)) {
            this.onUserCardCallback.onClickAttentionListener(view);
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

    public /* synthetic */ void lambda$initListener$2$UserNormalAvatarDialog(View view) {
        if (this.onUserCardCallback != null && isRestrictionUser()) {
            this.onUserCardCallback.onClickManageListener(view);
        }
    }

    public /* synthetic */ void lambda$initListener$3$UserNormalAvatarDialog(View view) {
        if (isRestrictionUser()) {
            dismiss();
            AppUtils.onUserHomepageListener(this.mContext, this.anchorEntity);
        }
    }

    @Override // android.support.v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onResume() {
        super.onResume();
        updateData();
        sendRequest();
    }

    private void updateData() {
        boolean isAnchor = AppUtils.isAnchor(this.userRole);
        boolean z = SysConfigInfoManager.getInstance().isEnableUserHomepage() && !TextUtils.isEmpty(this.openId) && !TextUtils.isEmpty(this.appId);
        this.flManageBg.setVisibility(this.isManager ? View.VISIBLE : View.INVISIBLE);
        this.tvHomepage.setVisibility(SysConfigInfoManager.getInstance().isEnableAnchorHomepage() ? View.VISIBLE : View.GONE);
        this.tvNickname.setText(this.nickName);
        if (AppUtils.getGenderRes(this.gender) != -1) {
            this.ivGender.setImageResource(AppUtils.getGenderRes(this.gender));
        }
        AnchorEntity anchorEntity2 = this.anchorEntity;
        if (anchorEntity2 == null || !isAnchor) {
            this.llUserIconBg.setVisibility(View.VISIBLE);
            this.llRoomNumFansBg.setVisibility(View.GONE);
            this.tvReport.setVisibility(View.INVISIBLE);
            this.ivMore.setVisibility(View.VISIBLE);
            if (z) {
                this.llBottomBg.setVisibility(View.VISIBLE);
                this.tvAttention.setVisibility(View.GONE);
                this.tvHomepage.setVisibility(View.VISIBLE);
            } else {
                this.llBottomBg.setVisibility(View.GONE);
            }
        } else {
            this.nickName = anchorEntity2.nickname;
            this.gender = anchorEntity2.sex;
            this.expGrade = anchorEntity2.expGrade;
            this.llUserIconBg.setVisibility(View.GONE);
            this.llBottomBg.setVisibility(View.VISIBLE);
            this.llRoomNumFansBg.setVisibility(View.VISIBLE);
            this.fansCount = NumberUtils.string2int(this.anchorEntity.followerCount, 0);
            this.tvRoomNumber.setText(getString(R.string.fq_room_id, this.anchorEntity.liveId));
            this.tvFansNum.setText(getFansStr());
            this.tvAttention.setText(this.anchorEntity.isAttention() ? R.string.fq_home_btn_attention_yes : R.string.fq_home_btn_attention);
            this.tvAttention.setVisibility(TextUtils.equals(this.anchorEntity.userId, UserInfoManager.getInstance().getUserId()) ? View.GONE : View.VISIBLE);
            this.tvAttention.setSelected(this.anchorEntity.isAttention());
            this.tvHomepage.setVisibility(z ? View.VISIBLE : View.GONE);
            if (this.isReport) {
                this.ivMore.setVisibility(View.INVISIBLE);
                this.tvReport.setVisibility((TextUtils.equals(this.anchorEntity.userId, UserInfoManager.getInstance().getUserId()) || !SysConfigInfoManager.getInstance().isEnableReport()) ? View.GONE : View.VISIBLE);
            } else {
                this.ivMore.setVisibility(View.VISIBLE);
                this.tvReport.setVisibility(View.INVISIBLE);
            }
            if (AppUtils.isAnchorLiveType(this.liveType)) {
                this.flManageBg.setVisibility(View.GONE);
                this.llBottomBg.setVisibility(View.GONE);
            } else if (TextUtils.isEmpty(this.anchorEntity.liveId)) {
                this.llUserIconBg.setVisibility(View.VISIBLE);
                this.llRoomNumFansBg.setVisibility(View.GONE);
                this.tvReport.setVisibility(View.INVISIBLE);
                this.ivMore.setVisibility(View.VISIBLE);
                if (z) {
                    this.tvAttention.setVisibility(View.GONE);
                    this.tvHomepage.setVisibility(View.VISIBLE);
                } else {
                    this.llBottomBg.setVisibility(View.GONE);
                }
            }
        }
        if (this.llUserIconBg.getVisibility() == View.VISIBLE) {
            this.tvMarkContent.setText("");
            this.userGradeView.initUserGrade(this.expGrade);
        }
    }

    private void sendRequest() {
        ApiRetrofit.getInstance().getApiService().getUserCardService(new RequestParams().getUserCardParams(this.userId)).map(new ServerResultFunction<UserCardEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog.AnonymousClass3 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<UserCardEntity>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.UserNormalAvatarDialog.AnonymousClass2 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                UserNormalAvatarDialog.this.userCardFunctionView.setVisibility(View.INVISIBLE);
            }

            public void accept(UserCardEntity userCardEntity) {
                boolean z = false;
                UserNormalAvatarDialog.this.userCardFunctionView.setVisibility(View.VISIBLE);
                boolean isAnchor = AppUtils.isAnchor(UserNormalAvatarDialog.this.userRole);
                if (isAnchor && UserNormalAvatarDialog.this.isShowImpression) {
                    z = true;
                }
                UserNormalAvatarDialog.this.totalAchieveCount = userCardEntity == null ? "0" : userCardEntity.getAchievementTotalNum();
                String str = UserNormalAvatarDialog.this.expGrade;
                if (userCardEntity != null && !TextUtils.isEmpty(userCardEntity.getAnchorGrade())) {
                    str = userCardEntity.getAnchorGrade();
                    isAnchor = true;
                }
                UserNormalAvatarDialog.this.userCardFunctionView.initData(isAnchor, z, str, userCardEntity);
                if (userCardEntity != null) {
                    UserNormalAvatarDialog.this.avatar = userCardEntity.avatar;
                    GlideUtils.loadAvatar(( UserNormalAvatarDialog.this).mContext, UserNormalAvatarDialog.this.ivAvatar, UserNormalAvatarDialog.this.avatar, R.drawable.fq_ic_placeholder_avatar);
                    AppUtils.initUserCardDynamicMark(( UserNormalAvatarDialog.this).mContext, UserNormalAvatarDialog.this.tvMarkContent, UserNormalAvatarDialog.this.userGradeView, UserNormalAvatarDialog.this.role, UserNormalAvatarDialog.this.expGrade, 0, UserNormalAvatarDialog.this.getMarks(userCardEntity.userMark), false);
                }
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                th.printStackTrace();
                UserNormalAvatarDialog.this.userCardFunctionView.setVisibility(View.INVISIBLE);
                UserNormalAvatarDialog.this.totalAchieveCount = "0";
                AppUtils.initUserCardDynamicMark(( UserNormalAvatarDialog.this).mContext, UserNormalAvatarDialog.this.tvMarkContent, UserNormalAvatarDialog.this.userGradeView, UserNormalAvatarDialog.this.role, UserNormalAvatarDialog.this.expGrade, 0, UserNormalAvatarDialog.this.getMarks(null), false);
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
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        arrayList.add(ConstantUtils.EXP_GRADE_ICON_KEY);
        return arrayList;
    }

    public void setOnUserCardCallback(OnUserCardCallback onUserCardCallback2) {
        this.onUserCardCallback = onUserCardCallback2;
    }

    public String getTargetId() {
        return this.userId;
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
