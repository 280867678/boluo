package com.example.boluouitest2zhibo.Fragment.xinlei.app;

//package com.seven.movie.live.mvp.model.entity.rep;

import android.view.View;

import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.ChannelInfoMgr;
import com.example.boluouitest2zhibo.Fragment.xinlei.LiveManager.SessionManager;
import com.example.boluouitest2zhibo.Fragment.xinlei.entity.SessionUser;
import com.example.boluouitest2zhibo.Fragment.xinlei.utils.ShowToast;
import com.jess.arms.integration.AppManager;
//import com.seven.movie.common.data.ChannelInfoMgr;
//import com.seven.movie.common.utils.StartActivityUtils;
//import com.seven.movie.commonres.widget.dialog.JumpDialog;
//import com.seven.movie.commonsdk.core.RouterHub;
//import com.seven.movie.commonsdk.utils.Utils;
//import com.seven.movie.commonservice.cache.entity.SessionUser;
//import com.seven.movie.commonservice.cache.session.SessionManager;

/* loaded from: classes13.dex */
public class TempOperate {
    public boolean checkVip() {
        if (ChannelInfoMgr.getChannelInfo().getIsLiveToll() == 0 || SessionManager.getDefault().isFreePlayPermissions()) {
            return true;
        }
        tipBecomeVip();
        return false;
    }

    private void tipBecomeVip() {
        String str;
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
//        final JumpDialog jumpDialog = new JumpDialog(AppManager.getAppManager().getTopActivity());
//        jumpDialog.setTtitle("成为VIP会员观看直播");
        if (sessionUser.isPromoteVipSwitch()) {
            str = String.format("成功推广1人送%d天VIP，可无限叠加!当天累积%d人直接送1个月VIP", Integer.valueOf(sessionUser.getPromoteNum1()), Integer.valueOf(sessionUser.getPromoteNum2()));
            ShowToast.showLong("TemOperte:37:"+str);
            //            jumpDialog.setRightText("立即分享");
//            jumpDialog.setLeftText("充值VIP");
//            jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.live.mvp.model.entity.rep.-$$Lambda$TempOperate$RtY6t-EsZzY_CurnvZihFGY3VvU
//                @Override // android.view.View.OnClickListener
//                public final void onClick(View view) {
//                    TempOperate.lambda$tipBecomeVip$0(JumpDialog.this, view);
//                }
//            });
//            jumpDialog.onCancelClickListener(new View.OnClickListener() { // from class: com.seven.movie.live.mvp.model.entity.rep.-$$Lambda$TempOperate$ld7Qu9PVscvMNsroVwHrWwqEPFw
//                @Override // android.view.View.OnClickListener
//                public final void onClick(View view) {
//                    TempOperate.lambda$tipBecomeVip$1(JumpDialog.this, view);
//                }
//            });
        } else {
//            jumpDialog.setStatus(1);
//            jumpDialog.setOneBtnText("充值VIP");
//            jumpDialog.onOneCliclistener(new View.OnClickListener() { // from class: com.seven.movie.live.mvp.model.entity.rep.-$$Lambda$TempOperate$u7HaaFybl8dXZ0FyY9BjisPiXVk
//                @Override // android.view.View.OnClickListener
//                public final void onClick(View view) {
//                    TempOperate.lambda$tipBecomeVip$2(JumpDialog.this, view);
//                }
//            });
            str = "您尚未开启vip特权，无法观看直播";
            ShowToast.showLong("TemOperte:62:"+str);
//        }
//        jumpDialog.setContent(str);
//        jumpDialog.show();
    }

//    /* JADX INFO: Access modifiers changed from: package-private */
//    public static /* synthetic */ void lambda$tipBecomeVip$0(JumpDialog jumpDialog, View view) {
//        jumpDialog.dismiss();
//        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_PROMOTION_VIP);
//    }
//
//    /* JADX INFO: Access modifiers changed from: package-private */
//    public static /* synthetic */ void lambda$tipBecomeVip$1(JumpDialog jumpDialog, View view) {
//        jumpDialog.dismiss();
//        StartActivityUtils.promotionVIPBuy();
//    }
//
//    /* JADX INFO: Access modifiers changed from: package-private */
//    public static /* synthetic */ void lambda$tipBecomeVip$2(JumpDialog jumpDialog, View view) {
//        jumpDialog.dismiss();
//        StartActivityUtils.promotionVIPBuy();
    }
}

