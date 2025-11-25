package com.slzhibo.library.ui.view.dialog;

import android.annotation.SuppressLint;
import android.os.Bundle;
//import android.support.annotation.NonNull;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.ui.adapter.AnchorGuardAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.emptyview.GuardListEmptyView;
import com.slzhibo.library.ui.view.headview.GuardListHeadView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;

public class GuardListDialog extends BaseDialogFragment {
    private GuardListEmptyView emptyView;
    private GuardItemEntity guardItem;
    private GuardListHeadView headView;
    private AnchorGuardAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private StateView mStateView;
    private View.OnClickListener openListener;
    private int pageNum = 1;
    private TextView tvContinue;
    private TextView tvOpen;

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getHeightScale() {
        return 0.65d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.75d;
    }

    static /* synthetic */ int access$008(GuardListDialog guardListDialog) {
        int i = guardListDialog.pageNum;
        guardListDialog.pageNum = i + 1;
        return i;
    }

    public static GuardListDialog newInstance(int i, GuardItemEntity guardItemEntity, View.OnClickListener onClickListener) {
        GuardListDialog guardListDialog = new GuardListDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelable("serItem", guardItemEntity);
        bundle.putInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, i);
        guardListDialog.setOpenGuardListener(onClickListener);
        guardListDialog.setArguments(bundle);
        return guardListDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_anchor_guard;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        GuardItemEntity guardItemEntity;
        this.guardItem = (GuardItemEntity) getArguments().getParcelable("serItem");
        int argumentsInt = getArgumentsInt(ConstantUtils.BUNDLE_VALUE_LIVE_TYPE, 2);
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.tvOpen = (TextView) view.findViewById(R.id.tv_open);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.rl_continue_bg);
        TextView textView = (TextView) view.findViewById(R.id.tv_continue_tips);
        this.tvContinue = (TextView) view.findViewById(R.id.tv_continue);
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(R.id.rl_open_bg);
        View findViewById = view.findViewById(R.id.v_divider);
        this.emptyView = (GuardListEmptyView) view.findViewById(R.id.empty_view);
        this.mStateView = StateView.inject((ViewGroup) ((FrameLayout) view.findViewById(R.id.fl_content_view)));
        ((TextView) view.findViewById(R.id.tv_guard_num)).setText(formatGuardCountStr());
        initAdapter();
        sendRequest(true, true);
        findViewById.setVisibility(AppUtils.isAudienceLiveType(argumentsInt) ? View.VISIBLE : View.INVISIBLE);
        relativeLayout2.setVisibility(AppUtils.isAudienceLiveType(argumentsInt) ? View.VISIBLE : View.INVISIBLE);
        if (AppUtils.isAudienceLiveType(argumentsInt) && (guardItemEntity = this.guardItem) != null) {
            if (TextUtils.equals(guardItemEntity.userGuardType, "0")) {
                relativeLayout.setVisibility(View.INVISIBLE);
                this.tvOpen.setVisibility(View.VISIBLE);
                return;
            }
            relativeLayout.setVisibility(View.VISIBLE);
            this.tvOpen.setVisibility(View.INVISIBLE);
            textView.setText(Html.fromHtml(this.mContext.getString(R.string.fq_guard_open_maturity_date_tips, getGuardType(this.guardItem.userGuardType), this.guardItem.userGuardExpireTime)));
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$GuardListDialog$HY4nvpus6Gz0efAKgitFdDT4fCo */

            @Override // com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                GuardListDialog.this.lambda$initListener$0$GuardListDialog();
            }
        });
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            /* class com.slzhibo.library.ui.view.dialog.GuardListDialog.AnonymousClass1 */

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                GuardListDialog.access$008(GuardListDialog.this);
                GuardListDialog.this.sendRequest(false, false);
            }

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                GuardListDialog.this.pageNum = 1;
                GuardListDialog.this.sendRequest(true, false);
                refreshLayout.finishRefresh();
            }
        });
        this.tvOpen.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$GuardListDialog$kx4J8MOjfEAy9Tr9hfsW1vXHv4 */

            public final void onClick(View view) {
                GuardListDialog.this.lambda$initListener$1$GuardListDialog(view);
            }
        });
        this.tvContinue.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$GuardListDialog$ozf6EWjqPlAPaKuQJOgAu87xOMY */

            public final void onClick(View view) {
                GuardListDialog.this.lambda$initListener$2$GuardListDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$GuardListDialog() {
        this.pageNum = 1;
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$1$GuardListDialog(View view) {
        if (this.openListener != null) {
            dismiss();
            this.openListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initListener$2$GuardListDialog(View view) {
        if (this.openListener != null) {
            dismiss();
            this.openListener.onClick(view);
        }
    }

    private void initAdapter() {
        this.headView = new GuardListHeadView(this.mContext);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new AnchorGuardAdapter(R.layout.fq_item_list_anchor_guard);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.addHeaderView(this.headView);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    public void sendRequest(final boolean z, boolean z2) {
        if (this.guardItem != null) {
            ApiRetrofit.getInstance().getApiService().getAnchorGuardListService(new RequestParams().getAnchorGuardListParams(this.guardItem.anchorId, this.pageNum)).map(new ServerResultFunction<HttpResultPageModel<AnchorEntity>>() { // from class: com.slzhibo.library.ui.view.dialog.GuardListDialog.3
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new HttpRxObserver(this.mContext, new ResultCallBack<HttpResultPageModel<AnchorEntity>>() { // from class: com.slzhibo.library.ui.view.dialog.GuardListDialog.2
                public void onSuccess(HttpResultPageModel<AnchorEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        if (z) {
                            GuardListDialog.this.headView.initData(httpResultPageModel.dataList);
                            if (httpResultPageModel.dataList.size() >= 1) {
                                if (NumberUtils.string2int(httpResultPageModel.dataList.get(0).contribution, 0) > 0) {
                                    AnchorGuardAdapter anchorGuardAdapter = GuardListDialog.this.mAdapter;
                                    List<AnchorEntity> list = httpResultPageModel.dataList;
                                    anchorGuardAdapter.setNewData(list.subList(1, list.size()));
                                } else {
                                    GuardListDialog.this.mAdapter.setNewData(httpResultPageModel.dataList);
                                }
                            }
                        } else {
                            GuardListDialog.this.mAdapter.addData((Collection) httpResultPageModel.dataList);
                        }
                        AppUtils.updateRefreshLayoutFinishStatus(GuardListDialog.this.mSmartRefreshLayout, httpResultPageModel.isMorePage(), z);
                        GuardListDialog.this.showContentView(httpResultPageModel.isNoEmptyData());
                    }
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i, String str) {
                    if (!z) {
                        GuardListDialog.this.mSmartRefreshLayout.finishLoadMore();
                    }
                }
            }, this.mStateView, z2));
        }
    }

    @Override // android.support.v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onDestroy() {
        super.onDestroy();
        setOpenGuardListener(null);
    }

    private void setOpenGuardListener(View.OnClickListener onClickListener) {
        this.openListener = onClickListener;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    private String getGuardType(String str) {
        char c;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 50:
                if (str.equals("2")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 51:
                if (str.equals("3")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return this.mContext.getString(R.string.fq_guard_week);
        }
        if (c == 1) {
            return this.mContext.getString(R.string.fq_guard_month);
        }
        if (c != 2) {
            return "";
        }
        return this.mContext.getString(R.string.fq_guard_year);
    }

    private String formatGuardCountStr() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.mContext.getString(R.string.fq_guard_anchor));
        stringBuffer.append("(");
        stringBuffer.append(this.guardItem.anchorGuardCount);
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void showContentView(boolean z) {
        int i = 4;
        this.emptyView.setVisibility(z ? View.INVISIBLE : View.VISIBLE);
        RecyclerView recyclerView = this.mRecyclerView;
        if (z) {
            i = 0;
        }
        recyclerView.setVisibility(i);
    }
}
