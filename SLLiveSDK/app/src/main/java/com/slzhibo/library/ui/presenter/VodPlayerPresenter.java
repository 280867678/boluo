package com.slzhibo.library.ui.presenter;

import android.content.Context;
//import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.google.gson.reflect.TypeToken;
import com.slzhibo.library.R;
//import com.slzhibo.library.R$color;
//import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.HJProductUrlEntity;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.ui.view.iview.IVodPlayerView;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.UserInfoManager;
import java.util.List;

public class VodPlayerPresenter extends BasePresenter<IVodPlayerView> {
    public VodPlayerPresenter(Context context, IVodPlayerView iVodPlayerView) {
        super(context, iVodPlayerView);
    }

    public void getUrl(String str, final boolean z) {
        addMapSubscription(this.mApiService.getPlayUrlService(new RequestParams().getPlayUrlParam(str)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            /* class com.slzhibo.library.ui.presenter.VodPlayerPresenter.AnonymousClass1 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                List<HJProductUrlEntity> list = (List) GsonUtils.fromJson(GsonUtils.toJson(obj), new TypeToken<List<HJProductUrlEntity>>() {
                    /* class com.slzhibo.library.ui.presenter.VodPlayerPresenter.AnonymousClass1.AnonymousClass1 */
                }.getType());
                if (list != null && list.size() > 0) {
                    ((IVodPlayerView) VodPlayerPresenter.this.getView()).onUrlSuccess(list, z);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                if (i == 210089) {
                    ((IVodPlayerView) VodPlayerPresenter.this.getView()).onUrlFail();
                }
            }
        }));
    }

    public void submitReport(final View view, String str, String str2, String str3) {
        addMapSubscription(this.mApiService.submitProductReportService(new RequestParams().getSubmitProductReport(str, str2, str3)), new HttpRxObserver(getContext(), new ResultCallBack() {
            /* class com.slzhibo.library.ui.presenter.VodPlayerPresenter.AnonymousClass2 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                TextView textView = (TextView) view;
                textView.setEnabled(false);
                textView.setText(R.string.fq_hj_submitted_report);
                textView.setTextColor(ContextCompat.getColor(VodPlayerPresenter.this.getContext(), R.color.fq_msg_C7C7C7));
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                if (i == 200002) {
                    onSuccess(null);
                    return;
                }
                TextView textView = (TextView) view;
                textView.setEnabled(true);
                textView.setText(R.string.fq_hj_submit_report);
                textView.setTextColor(-1);
            }
        }));
    }

    public void getReport(String str) {
        addMapSubscription(this.mApiService.getProductReportService(new RequestParams().getPlayUrlParam(str)), new HttpRxObserver(getContext(), new ResultCallBack<ReportTypeEntity>() {
            /* class com.slzhibo.library.ui.presenter.VodPlayerPresenter.AnonymousClass3 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            public void onSuccess(ReportTypeEntity reportTypeEntity) {
                if (TextUtils.equals(reportTypeEntity.reportUserId, UserInfoManager.getInstance().getUserId())) {
                    ((IVodPlayerView) VodPlayerPresenter.this.getView()).alreadyReportSuccess();
                }
            }
        }));
    }

    public void addWatchTime(String str) {
        addMapSubscription(this.mApiService.addWatchTimesReportService(new RequestParams().getPlayUrlParam(str)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            /* class com.slzhibo.library.ui.presenter.VodPlayerPresenter.AnonymousClass4 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
            }
        }));
    }
}
