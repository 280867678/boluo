package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.view.iview.ISearchAnchorView;
import com.slzhibo.library.ui.view.widget.StateView;

public class SearchAnchorPresenter extends BasePresenter<ISearchAnchorView> {
    public SearchAnchorPresenter(Context context, ISearchAnchorView iSearchAnchorView) {
        super(context, iSearchAnchorView);
    }

    public void getAnchorList(StateView stateView, String str, int i, boolean z, final boolean z2) {
        addMapSubscription(this.mApiService.getSearchAnchorListService(new RequestParams().getSearchAnchorListParams(str, i)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<AnchorEntity>>() {
            /* class com.slzhibo.library.ui.presenter.SearchAnchorPresenter.AnonymousClass1 */

            public void onSuccess(HttpResultPageModel<AnchorEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    ((ISearchAnchorView) SearchAnchorPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z2);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((ISearchAnchorView) SearchAnchorPresenter.this.getView()).onResultError(i);
            }
        }, stateView, z));
    }

    public void attentionAnchor(String str, int i) {
        addMapSubscription(this.mApiService.getAttentionAnchorService(new RequestParams().getAttentionAnchorParams(str, i)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            /* class com.slzhibo.library.ui.presenter.SearchAnchorPresenter.AnonymousClass2 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                ((ISearchAnchorView) SearchAnchorPresenter.this.getView()).onAttentionSuccess();
            }
        }));
    }
}
