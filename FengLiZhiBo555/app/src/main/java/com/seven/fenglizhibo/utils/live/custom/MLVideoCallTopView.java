package com.seven.fenglizhibo.utils.live.custom;



import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
//import com.slzhibo.library.C6128R;
//import com.slzhibo.library.model.MLInviteInfoEntity;
//import com.slzhibo.library.p115ui.interfaces.MLCommonCallback;
//import com.slzhibo.library.utils.GlideUtils;
//import com.slzhibo.library.utils.RxViewUtils;

/* renamed from: com.slzhibo.library.ui.view.custom.MLVideoCallTopView */
/* loaded from: classes11.dex */
public class MLVideoCallTopView extends RelativeLayout {
    private String anchorId;
    private MLCommonCallback commonCallback;
    private ImageView ivAddFollow;
    private AppCompatImageView ivAvatar;
    private final Context mContext;
    private TextView tvStatusTips;
    private TextView tvUserName;
    private View view_top_shadow_bg;

    public MLVideoCallTopView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        initView();
    }

    private void initView() {
//        RelativeLayout.inflate(this.mContext, C6128R.C6135layout.fq_ml_include_video_call_top, this);
//        this.ivAvatar = (AppCompatImageView) findViewById(C6128R.C6133id.iv_avatar);
//        this.tvUserName = (TextView) findViewById(C6128R.C6133id.tv_name);
//        this.tvStatusTips = (TextView) findViewById(C6128R.C6133id.tv_status_tips);
//        this.ivAddFollow = (ImageView) findViewById(C6128R.C6133id.iv_add_follow);
//        this.view_top_shadow_bg = findViewById(C6128R.C6133id.view_top_shadow_bg);
//        RxViewUtils.getInstance().throttleFirst(this.ivAddFollow, 500, new RxViewUtils.RxViewAction() { // from class: com.slzhibo.library.ui.view.custom.-$$Lambda$MLVideoCallTopView$-rMDzTBcJsNyaygJGIvTMXKLBns
//            @Override // com.slzhibo.library.utils.RxViewUtils.RxViewAction
//            public final void action(Object obj) {
//                MLVideoCallTopView.this.lambda$initView$0$MLVideoCallTopView(obj);
//            }
//        });
    }

//    public /* synthetic */ void lambda$initView$0$MLVideoCallTopView(Object obj) {
//        MLCommonCallback mLCommonCallback = this.commonCallback;
//        if (mLCommonCallback != null) {
//            mLCommonCallback.onAttentionAnchorCallback(this.anchorId, this.ivAddFollow);
//        }
//    }
//
//    public void initData(MLInviteInfoEntity mLInviteInfoEntity, int i) {
//        initData(mLInviteInfoEntity, i, false);
//    }
//
//    public void initData(MLInviteInfoEntity mLInviteInfoEntity, int i, boolean z) {
//        if (mLInviteInfoEntity != null) {
//            int i2 = 0;
//            this.view_top_shadow_bg.setVisibility(0);
//            String str = mLInviteInfoEntity.inviterAvatar;
//            String str2 = mLInviteInfoEntity.inviterNickname;
//            if (i == 1) {
//                this.tvStatusTips.setText(C6128R.string.fq_ml_call_in_tips);
//                this.ivAddFollow.setVisibility(4);
//                str = mLInviteInfoEntity.inviterAvatar;
//                str2 = mLInviteInfoEntity.inviterNickname;
//                this.anchorId = mLInviteInfoEntity.inviterId;
//            } else if (i == 2) {
//                this.tvStatusTips.setText(C6128R.string.fq_ml_call_out_tips);
//                this.ivAddFollow.setVisibility(4);
//                str = mLInviteInfoEntity.inviteeAvatar;
//                str2 = mLInviteInfoEntity.inviteeNickname;
//                this.anchorId = mLInviteInfoEntity.inviteeId;
//            }
//            if (z) {
//                this.view_top_shadow_bg.setVisibility(4);
//                this.tvStatusTips.setText(C6128R.string.fq_ml_call_ing_tips);
//                ImageView imageView = this.ivAddFollow;
//                if (mLInviteInfoEntity.isFollowFlag()) {
//                    i2 = 4;
//                }
//                imageView.setVisibility(i2);
//            }
//            GlideUtils.loadRoundCornersImage(this.mContext, this.ivAvatar, str, 14, C6128R.C6132drawable.fq_ic_placeholder_corners);
//            this.tvUserName.setText(str2);
//        }
//    }
//
//    public void setCommonCallback(MLCommonCallback mLCommonCallback) {
//        this.commonCallback = mLCommonCallback;
//    }
}
