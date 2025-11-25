package com.slzhibo.library.ui.view.dialog;

import android.annotation.SuppressLint;
import android.os.Bundle;
//import android.support.annotation.NonNull;
//import android.support.v4.content.ContextCompat;
//import android.support.v7.widget.DefaultItemAnimator;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.QMInteractTaskEntity;
import com.slzhibo.library.ui.adapter.QMTaskListAdapter;
import com.slzhibo.library.ui.interfaces.OnQMInteractCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.emptyview.QMTaskListEmptyView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class QMTaskListDialog extends BaseBottomDialogFragment {
    private QMTaskListAdapter acceptTaskListAdapter;
    private ImageView ivAdd;
    private ImageView ivDialogBg;
    private String liveId;
    private OnQMInteractCallback onQMInteractCallback;
    private SureCancelDialog qmTaskStartPlayAnimDialog;
    private SmartRefreshLayout refreshSelectedList;
    private View rlSelectedListBg;
    private RecyclerView rvAcceptedList;
    private RecyclerView rvSelectedList;
    private QMTaskListAdapter selectTaskListAdapter;
    private Disposable timerDisposable;
    private TextView tvAccepted;
    private TextView tvSelected;

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean isStartTimer(int i) {
        return i == 200074 || i == 200006 || i == 200073 || i == 200503;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ID);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_qm_task;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.ivDialogBg = (ImageView) view.findViewById(R.id.iv_dialog_bg);
        this.tvSelected = (TextView) view.findViewById(R.id.tv_selected);
        this.tvAccepted = (TextView) view.findViewById(R.id.tv_accepted);
        this.rvSelectedList = (RecyclerView) view.findViewById(R.id.rv_selected_list);
        this.rvAcceptedList = (RecyclerView) view.findViewById(R.id.rv_accepted_list);
        this.ivAdd = (ImageView) view.findViewById(R.id.iv_add);
        this.refreshSelectedList = (SmartRefreshLayout) view.findViewById(R.id.refresh_selected_list);
        this.rlSelectedListBg = view.findViewById(R.id.rl_selected_list_bg);
        GlideUtils.loadRoundCornersImage(this.mContext, this.ivDialogBg, R.drawable.fq_ic_qm_dialog_bg, 10, RoundedCornersTransformation.CornerType.TOP);
        initSelectedTaskListAdapter();
        initAcceptTaskListAdapter();
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.ivAdd.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMTaskListDialog.AnonymousClass1 */

            public void onClick(View view) {
                if (QMTaskListDialog.this.onQMInteractCallback != null) {
                    QMTaskListDialog.this.onQMInteractCallback.onBackQMInteractConfigListener();
                }
            }
        });
        this.tvSelected.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMTaskListDialog.AnonymousClass2 */

            public void onClick(View view) {
                if (!QMTaskListDialog.this.tvSelected.isSelected()) {
                    QMTaskListDialog.this.changeTaskTabView(true);
                }
            }
        });
        this.tvAccepted.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMTaskListDialog.AnonymousClass3 */

            public void onClick(View view) {
                if (!QMTaskListDialog.this.tvAccepted.isSelected()) {
                    QMTaskListDialog.this.changeTaskTabView(false);
                }
            }
        });
        this.refreshSelectedList.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMTaskListDialog.AnonymousClass4 */

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                QMTaskListDialog qMTaskListDialog = QMTaskListDialog.this;
                qMTaskListDialog.pageNum++;
                qMTaskListDialog.sendSelectedTaskListRequest(false);
            }

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                QMTaskListDialog.this.sendSelectedTaskListRequest(true);
                refreshLayout.finishRefresh();
            }
        });
        this.selectTaskListAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMTaskListDialog.AnonymousClass5 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                int id = view.getId();
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (qMInteractTaskEntity != null) {
                    if (id == R.id.tv_refuse) {
                        QMTaskListDialog.this.sendTaskStatusUpdateRequest(false, ConstantUtils.QM_TASK_STATUS_202, i, baseQuickAdapter, qMInteractTaskEntity);
                    } else if (id == R.id.tv_accept) {
                        QMTaskListDialog.this.sendTaskStatusUpdateRequest(true, ConstantUtils.QM_TASK_STATUS_203, i, baseQuickAdapter, qMInteractTaskEntity);
                    }
                }
            }
        });
        this.acceptTaskListAdapter.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMTaskListDialog.AnonymousClass6 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                String str;
                String str2;
                int id = view.getId();
                QMInteractTaskEntity qMInteractTaskEntity = (QMInteractTaskEntity) baseQuickAdapter.getItem(i);
                if (qMInteractTaskEntity != null && id == R.id.tv_status) {
                    if (TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_203)) {
                        str = ConstantUtils.QM_TASK_STATUS_204;
                    } else {
                        if (TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_204)) {
                            str2 = ConstantUtils.QM_TASK_STATUS_205;
                        } else if (TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_103)) {
                            str2 = ConstantUtils.QM_TASK_STATUS_104;
                        } else {
                            str2 = TextUtils.equals(qMInteractTaskEntity.status, ConstantUtils.QM_TASK_STATUS_101) ? ConstantUtils.QM_TASK_STATUS_102 : "";
                        }
                        str = str2;
                    }
                    QMTaskListDialog.this.sendTaskStatusUpdateRequest(false, str, i, baseQuickAdapter, qMInteractTaskEntity);
                }
            }
        });
    }

    @Override // android.support.v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onResume() {
        super.onResume();
        changeTaskTabView(true);
    }

    @Override // android.support.v4.app.DialogFragment, com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void dismiss() {
        super.dismiss();
        dismissDialogFragment(this.qmTaskStartPlayAnimDialog);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void changeTaskTabView(boolean z) {
        this.tvSelected.setTextColor(ContextCompat.getColor(this.mContext, z ? R.color.fq_qm_primary : R.color.fq_qm_primary_light_2));
        int i = 0;
        this.tvSelected.setBackgroundResource(z ? R.drawable.fq_qm_primary_btn_light : 0);
        this.tvAccepted.setTextColor(ContextCompat.getColor(this.mContext, !z ? R.color.fq_qm_primary : R.color.fq_qm_primary_light_2));
        this.tvAccepted.setBackgroundResource(!z ? R.drawable.fq_qm_primary_btn_light : 0);
        this.rlSelectedListBg.setVisibility(z ? View.VISIBLE : View.INVISIBLE);
        this.rvAcceptedList.setVisibility(!z ? View.VISIBLE : View.INVISIBLE);
        this.tvSelected.setSelected(z);
        this.tvAccepted.setSelected(!z);
        ImageView imageView = this.ivAdd;
        if (z) {
            i = 4;
        }
        imageView.setVisibility(i);
        if (z) {
            sendSelectedTaskListRequest(true);
        } else {
            sendAcceptTaskListRequest();
        }
    }

    private void initSelectedTaskListAdapter() {
        ((DefaultItemAnimator) this.rvSelectedList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.rvSelectedList.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.selectTaskListAdapter = new QMTaskListAdapter(R.layout.fq_item_list_qm_task_detail);
        this.rvSelectedList.setAdapter(this.selectTaskListAdapter);
        this.selectTaskListAdapter.bindToRecyclerView(this.rvSelectedList);
        this.selectTaskListAdapter.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    private void initAcceptTaskListAdapter() {
        ((DefaultItemAnimator) this.rvAcceptedList.getItemAnimator()).setSupportsChangeAnimations(false);
        this.rvAcceptedList.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.acceptTaskListAdapter = new QMTaskListAdapter(R.layout.fq_item_list_qm_task_detail);
        this.rvAcceptedList.setAdapter(this.acceptTaskListAdapter);
        this.acceptTaskListAdapter.bindToRecyclerView(this.rvAcceptedList);
        this.acceptTaskListAdapter.setEmptyView(new QMTaskListEmptyView(this.mContext, 58));
    }

    private void sendAcceptTaskListRequest() {
        ApiRetrofit.getInstance().getApiService().anchorAcceptedTaskListService(new RequestParams().getIntimateTaskListParams(this.liveId, "2")).map(new ServerResultFunction<List<QMInteractTaskEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.QMTaskListDialog.AnonymousClass8 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<QMInteractTaskEntity>>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.QMTaskListDialog.AnonymousClass7 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
            }

            public void accept(List<QMInteractTaskEntity> list) {
                if (list != null) {
                    QMTaskListDialog.this.acceptTaskListAdapter.setNewData(list);
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendSelectedTaskListRequest(final boolean z) {
        if (z) {
            this.pageNum = 1;
        }
        timerDispose();
        ApiRetrofit.getInstance().getApiService().anchorSelectTaskListService(new RequestParams().getIntimateTaskListParams(this.pageNum, this.liveId, "1")).map(new ServerResultFunction<HttpResultPageModel<QMInteractTaskEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.QMTaskListDialog.AnonymousClass10 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<HttpResultPageModel<QMInteractTaskEntity>>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.QMTaskListDialog.AnonymousClass9 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
            }

            public void accept(HttpResultPageModel<QMInteractTaskEntity> httpResultPageModel) {
                if (httpResultPageModel != null && httpResultPageModel.dataList != null) {
                    if (z) {
                        QMTaskListDialog.this.selectTaskListAdapter.replaceData(httpResultPageModel.dataList);
                    } else {
                        QMTaskListDialog.this.selectTaskListAdapter.addData((Collection) httpResultPageModel.dataList);
                    }
                    AppUtils.updateRefreshLayoutFinishStatus(QMTaskListDialog.this.refreshSelectedList, httpResultPageModel.isMorePage(), z);
                }
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                if (!z) {
                    QMTaskListDialog.this.refreshSelectedList.finishLoadMore();
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    public void sendTaskStatusUpdateRequest(final boolean z, final String str, final int i, final BaseQuickAdapter baseQuickAdapter, final QMInteractTaskEntity qMInteractTaskEntity) {
        if (!TextUtils.isEmpty(str)) {
            ApiRetrofit.getInstance().getApiService().statusUpdateService(new RequestParams().getTaskStatusUpdateParams(qMInteractTaskEntity.id, str)).map(new ServerResultFunction<Object>() { // from class: com.slzhibo.library.ui.view.dialog.QMTaskListDialog.12
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<Object>(this.mContext) { // from class: com.slzhibo.library.ui.view.dialog.QMTaskListDialog.11
                @Override // com.slzhibo.library.utils.live.SimpleRxObserver, io.reactivex.Observer
                public void onSubscribe(Disposable disposable) {
                    super.onSubscribe(disposable);
                    if (z) {
                        QMTaskListDialog.this.showLoadingDialog(true);
                    }
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
                    if (r8.equals(com.slzhibo.library.utils.ConstantUtils.QM_TASK_STATUS_202) != false) goto L_0x003a;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
                    if (r8.equals(com.slzhibo.library.utils.ConstantUtils.QM_TASK_STATUS_102) != false) goto L_0x0087;
                 */
                @Override // com.slzhibo.library.utils.live.SimpleRxObserver
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void accept(Object obj) {
                    QMTaskListDialog.this.dismissLoadingDialog();
                    if (baseQuickAdapter instanceof QMTaskListAdapter) {
                        char c = 0;
                        if (QMTaskListDialog.this.tvSelected.isSelected()) {
                            String str2 = str;
                            switch (str2.hashCode()) {
                                case 49588:
                                    break;
                                case 49589:
                                    if (str2.equals(ConstantUtils.QM_TASK_STATUS_203)) {
                                        c = 1;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                default:
                                    c = 65535;
                                    break;
                            }
                            if (c != 0 && c == 1) {
                                QMTaskListDialog.this.showToast(R.string.fq_qm_task_accept_success_tips);
                                QMTaskListDialog.this.showTaskStartPlayDialog(qMInteractTaskEntity);
                                return;
                            }
                            return;
                        }
                        String str3 = str;
                        switch (str3.hashCode()) {
                            case 48627:
                                break;
                            case 48629:
                                if (str3.equals(ConstantUtils.QM_TASK_STATUS_104)) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 49590:
                                if (str3.equals(ConstantUtils.QM_TASK_STATUS_204)) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 49591:
                                if (str3.equals(ConstantUtils.QM_TASK_STATUS_205)) {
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
                            return;
                        }
                        if (c == 1 || c == 2) {
                            if (QMTaskListDialog.this.onQMInteractCallback != null) {
                                QMTaskListDialog.this.onQMInteractCallback.onTaskStatusUpdateListener(qMInteractTaskEntity.id, str);
                            }
                        } else if (c == 3) {
                            QMInteractTaskEntity qMInteractTaskEntity2 = qMInteractTaskEntity;
                            qMInteractTaskEntity2.status = ConstantUtils.QM_TASK_STATUS_204;
                            baseQuickAdapter.setData(i, qMInteractTaskEntity2);
                            QMTaskListDialog.this.dismiss();
                        }
                    }
                }

                @Override // com.slzhibo.library.utils.live.SimpleRxObserver, io.reactivex.Observer
                public void onError(Throwable th) {
                    super.onError(th);
                    QMTaskListDialog.this.dismissLoadingDialog();
                }

                @Override // com.slzhibo.library.utils.live.SimpleRxObserver
                public void onError(int i2, String str2) {
                    super.onError(i2, str2);
                    QMTaskListDialog.this.dismissLoadingDialog();
                    if (TextUtils.equals(str, ConstantUtils.QM_TASK_STATUS_203) && QMTaskListDialog.this.isStartTimer(i2)) {
                        QMInteractTaskEntity qMInteractTaskEntity2 = qMInteractTaskEntity;
                        qMInteractTaskEntity2.isStartTask = true;
                        baseQuickAdapter.setData(i, qMInteractTaskEntity2);
                        QMTaskListDialog.this.startTimer(qMInteractTaskEntity.id, str);
                    }
                    if (i2 == 200158 || i2 == 200159) {
                        QMTaskListDialog.this.sendSelectedTaskListRequest(true);
                    }
                }
            });
        }
    }

    public void sendTaskStatusUpdateRequest(String str, String str2) {
        sendTaskStatusUpdateRequest(str, str2, null);
    }

    public void sendTaskStatusUpdateRequest(String str, final String str2, final ResultCallBack<Object> resultCallBack) {
        ApiRetrofit.getInstance().getApiService().statusUpdateService(new RequestParams().getTaskStatusUpdateParams(str, str2)).map(new ServerResultFunction<Object>() { // from class: com.slzhibo.library.ui.view.dialog.QMTaskListDialog.14
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Object>(this.mContext) { // from class: com.slzhibo.library.ui.view.dialog.QMTaskListDialog.13
            @Override // com.slzhibo.library.utils.live.SimpleRxObserver, io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                if (TextUtils.equals(str2, ConstantUtils.QM_TASK_STATUS_204)) {
                    QMTaskListDialog.this.dismiss();
                }
                ResultCallBack resultCallBack2 = resultCallBack;
                if (resultCallBack2 != null) {
                    resultCallBack2.onSuccess(obj);
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(int i, String str3) {
                super.onError(i, str3);
                ResultCallBack resultCallBack2 = resultCallBack;
                if (resultCallBack2 != null) {
                    resultCallBack2.onError(i, str3);
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showTaskStartPlayDialog(final QMInteractTaskEntity qMInteractTaskEntity) {
        this.qmTaskStartPlayAnimDialog = SureCancelDialog.newInstance(this.mContext.getString(R.string.fq_qm_task_start_tips, qMInteractTaskEntity.putName), qMInteractTaskEntity.taskName, this.mContext.getString(R.string.fq_qm_task_later_play_tips), this.mContext.getString(R.string.fq_qm_task_start_play_tips), R.color.fq_colorRed, new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMTaskListDialog.AnonymousClass17 */

            public void onClick(View view) {
            }
        }, new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.QMTaskListDialog.AnonymousClass18 */

            public void onClick(View view) {
                QMTaskListDialog.this.sendTaskStatusUpdateRequest(qMInteractTaskEntity.id, ConstantUtils.QM_TASK_STATUS_204);
            }
        });
        this.qmTaskStartPlayAnimDialog.show(getChildFragmentManager());
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void startTimer(final String str, final String str2) {
        this.timerDisposable = Observable.timer(10, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() {
            /* class com.slzhibo.library.ui.view.dialog.QMTaskListDialog.AnonymousClass19 */

            public void accept(Long l) throws Exception {
                if (QMTaskListDialog.this.timerDisposable != null) {
                    QMTaskListDialog.this.sendTaskStatusUpdateRequest(str, str2, new ResultCallBack<Object>() {
                        /* class com.slzhibo.library.ui.view.dialog.QMTaskListDialog.AnonymousClass19.AnonymousClass1 */

                        @Override // com.slzhibo.library.http.ResultCallBack
                        public void onSuccess(Object obj) {
                        }

                        @Override // com.slzhibo.library.http.ResultCallBack
                        public void onError(int i, String str) {
//                            AnonymousClass19 r3 = AnonymousClass19.this;
                            QMTaskListDialog.this.sendTaskStatusUpdateRequest(str, ConstantUtils.QM_TASK_STATUS_202, new ResultCallBack<Object>() {
                                /* class com.slzhibo.library.ui.view.dialog.QMTaskListDialog.AnonymousClass19.AnonymousClass1.AnonymousClass1 */

                                @Override // com.slzhibo.library.http.ResultCallBack
                                public void onError(int i, String str) {
                                }

                                @Override // com.slzhibo.library.http.ResultCallBack
                                public void onSuccess(Object obj) {
                                    QMTaskListDialog.this.sendSelectedTaskListRequest(true);
                                }
                            });
                        }
                    });
                }
            }
        });
    }

    private void timerDispose() {
        Disposable disposable = this.timerDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.timerDisposable.dispose();
            this.timerDisposable = null;
        }
    }
}
