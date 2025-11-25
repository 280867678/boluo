package com.slzhibo.library;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.os.Bundle;

import com.slzhibo.library.model.UserEntity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);


        //SplashActivity
        SLLiveSDK.getSingleton().initSDK(getApplication(),
                "getApp_id()", "getApp_key()", "getApp_name()", "getBase_api_url()", "getUpload_url()",
                "getDownload_url()", "getBranch_channel_id()", "", true, false, true,
                "getGame_channel()", "", "getReport_url()", new C0677e());

        //MainActivity
        SLLiveSDK.getSingleton().loadOperationActivityDialog(this);
        SLLiveSDK.getSingleton().initAnim();

        //HttpUtil
        SLLiveSDK.getSingleton().loginSDK(getApplication(), new C4223c());

    }

    public class C0677e implements SLLiveSDK.SLLiveSDKCallbackListener {

        /* renamed from: com.blmvl.blvl.activity.SplashActivity$e$a */
        /* loaded from: classes.dex */
//        public class C0678a extends CommonCallback<UserBean> {
//            public C0678a(C0677e eVar) {
//            }
//
//            /* renamed from: a  reason: avoid collision after fix types in other method */
//            public void mo9799a(UserBean userBean) {
//            }
//        }

//        public C0677e(SplashActivity splashActivity) {
//        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onAdClickListener(Context context, String str) {
//            L.m9079a("----------onAdClickListener--------");
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onAdvChannelHitsListener(Context context, String str, String str2) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onAdvChannelListener(Context context, String str, SLLiveSDK.OnAdvChannelCallbackListener onAdvChannelCallbackListener) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onAdvChannelLiveNoticeListener(Context context, SLLiveSDK.OnAdvChannelCallbackListener onAdvChannelCallbackListener) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onAppCommonCallbackListener(Context context, int i, SLLiveSDK.OnCommonCallbackListener onCommonCallbackListener) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public boolean onEnterLivePermissionListener(Context context, int i) {
            if (i != 1) {
                return false;
            }
//            CustomDialogUtil.m9483a(context);
            return false;
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onGiftRechargeListener(Context context) {
//            L.m9079a("----------onGiftRechargeListener--------");
//            CoinRechargeActivity.m21240a(context);
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onIncomeWithdrawalListener(Context context) {
//            L.m9079a("----------onIncomeWithdrawalListener--------");
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onLiveGameJSListener(Context context, String str) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onLoginListener(Context context) {
//            L.m9079a("----------onLoginListener--------");
//            HttpUtil.m9737b(new C0678a(this));
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onScoreListener(Context context) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onUserHomepageListener(Context context, UserEntity userEntity) {
            if (userEntity != null) {
                try {
//                    HomePageActivity.m21102a(context, Integer.parseInt(userEntity.getUserId()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onUserOfflineListener(Context context) {
//            L.m9079a("----------onUserOfflineListener--------");
        }
    }


    public static class C4223c implements SLLiveSDK.LiveSDKLoginCallbackListener {
        @Override // com.slzhibo.library.SLLiveSDK.LiveSDKLoginCallbackListener
        public void onLoginFailListener(Context context) {
//            L.m9079a("---------onLoginFail---------");
        }

        @Override // com.slzhibo.library.SLLiveSDK.LiveSDKLoginCallbackListener
        public void onLoginSuccessListener(Context context) {
//            L.m9079a("---------onLoginSuccess---------");
        }
    }

}