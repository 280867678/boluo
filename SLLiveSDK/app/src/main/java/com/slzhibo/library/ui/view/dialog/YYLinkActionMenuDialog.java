package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.ui.adapter.YYLinkActionMenuAdapter;
import com.slzhibo.library.ui.interfaces.YYLinkCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class YYLinkActionMenuDialog extends BaseBottomDialogFragment {
    private YYLinkActionMenuAdapter actionMenuAdapter;
    private YYLinkCallback linkCallback;
    private String liveCount;
    private String liveId;
    private RecyclerView recyclerView;
    private TextView tvUserName;
    private YYLinkApplyEntity userEntity;
    private String userId;

    public static YYLinkActionMenuDialog newInstance(String str, String str2, YYLinkApplyEntity yYLinkApplyEntity, YYLinkCallback yYLinkCallback) {
        Bundle bundle = new Bundle();
        YYLinkActionMenuDialog yYLinkActionMenuDialog = new YYLinkActionMenuDialog();
        bundle.putString(ConstantUtils.RESULT_ID, str);
        bundle.putString(ConstantUtils.RESULT_COUNT, str2);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, yYLinkApplyEntity);
        yYLinkActionMenuDialog.setLinkCallback(yYLinkCallback);
        yYLinkActionMenuDialog.setArguments(bundle);
        return yYLinkActionMenuDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.liveId = bundle.getString(ConstantUtils.RESULT_ID);
        this.liveCount = bundle.getString(ConstantUtils.RESULT_COUNT);
        this.userEntity = (YYLinkApplyEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        YYLinkApplyEntity yYLinkApplyEntity = this.userEntity;
        this.userId = yYLinkApplyEntity != null ? yYLinkApplyEntity.userId : null;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_yy_action_menu;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        view.findViewById(R.id.v_divider);
        this.tvUserName = (TextView) view.findViewById(R.id.tv_user_name);
        this.recyclerView = (RecyclerView) view.findViewById(R.id.rv_operate);
        initActionMenuAdapter();
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        view.findViewById(R.id.tv_cancel).setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog.AnonymousClass1 */

            public void onClick(View view) {
                YYLinkActionMenuDialog.this.dismiss();
            }
        });
        this.actionMenuAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog.AnonymousClass2 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
                if (menuEntity != null) {
                    YYLinkActionMenuDialog yYLinkActionMenuDialog = YYLinkActionMenuDialog.this;
                    yYLinkActionMenuDialog.sendActionMenuRequest(menuEntity, yYLinkActionMenuDialog.userId);
                }
            }
        });
    }

    @Override // android.support.v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onResume() {
        super.onResume();
        this.actionMenuAdapter.setNewData(getMenuEntityList());
        YYLinkApplyEntity yYLinkApplyEntity = this.userEntity;
        if (yYLinkApplyEntity != null) {
            this.tvUserName.setText(yYLinkApplyEntity.userName);
        }
        sendGetLikeNumRequest();
    }

    @Override // android.support.v4.app.DialogFragment, com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void dismiss() {
        super.dismiss();
    }

    public void setLinkCallback(YYLinkCallback yYLinkCallback) {
        this.linkCallback = yYLinkCallback;
    }

    private void initActionMenuAdapter() {
        this.actionMenuAdapter = new YYLinkActionMenuAdapter(R.layout.fq_item_actionsheet_text);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.recyclerView.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_view_divider_color));
        this.actionMenuAdapter.bindToRecyclerView(this.recyclerView);
        this.recyclerView.setAdapter(this.actionMenuAdapter);
    }

    private List<MenuEntity> getMenuEntityList() {
        String[] stringArray = getResources().getStringArray(R.array.fq_yy_link_action_menu);
        ArrayList arrayList = new ArrayList();
        if (AppUtils.isCurrentLoginUser(this.userEntity.userId)) {
            String[] stringArray2 = getResources().getStringArray(R.array.fq_yy_link_action_menu_2);
            String str = stringArray2[0];
            YYLinkApplyEntity yYLinkApplyEntity = this.userEntity;
            if (yYLinkApplyEntity != null && yYLinkApplyEntity.isMuteStatus()) {
                str = this.mContext.getString(R.string.fq_yy_link_cancel_mute);
            }
            arrayList.add(getMenuEntity(str, 3));
            arrayList.add(getMenuEntity(stringArray2[1], 4));
            return arrayList;
        }
        YYLinkApplyEntity yYLinkApplyEntity2 = this.userEntity;
        arrayList.add(getMenuEntity(getDefaultLikeStr(stringArray[0], yYLinkApplyEntity2 != null ? NumberUtils.string2int(yYLinkApplyEntity2.surplusNum) : 0), 1));
        arrayList.add(getMenuEntity(stringArray[1], 4));
        return arrayList;
    }

    private MenuEntity getMenuEntity(String str, int i) {
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuTitle = str;
        menuEntity.menuType = i;
        return menuEntity;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private String getDefaultLikeStr(String str, int i) {
        return str + "(" + i + ")";
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0097  */
    private void sendActionMenuRequest(final MenuEntity menuEntity, String str) {
        Observable<R> observable;
        int menuType = menuEntity.getMenuType();
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        Map<String, Object> yYLinkActionMenuParams = new RequestParams().getYYLinkActionMenuParams(this.liveId, this.liveCount, str);
        int i = 1;
        if (menuType == 1) {
            if (NumberUtils.string2int(this.userEntity.surplusNum) > 0) {
                observable = apiService.voiceRoomLikeActionService(yYLinkActionMenuParams).map(new ServerResultFunction<Object>() {
                    /* class com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog.AnonymousClass3 */
                }).onErrorResumeNext(new HttpResultFunction());
                if (observable != null) {
                    observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<Object>(this.mContext) {
                        /* class com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog.AnonymousClass5 */

                        @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                        public void onSubscribe(Disposable disposable) {
                            super.onSubscribe(disposable);
                        }

                        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
                        public void accept(Object obj) {
                            if (YYLinkActionMenuDialog.this.linkCallback != null) {
                                YYLinkActionMenuDialog.this.linkCallback.onLinkActionMenuListener(menuEntity.getMenuType(), YYLinkActionMenuDialog.this.userEntity);
                            }
                        }

                        @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
                        public void onError(Throwable th) {
                            super.onError(th);
                        }
                    });
                    return;
                }
                YYLinkCallback yYLinkCallback = this.linkCallback;
                if (yYLinkCallback != null) {
                    yYLinkCallback.onLinkActionMenuListener(menuEntity.getMenuType(), this.userEntity);
                    return;
                }
                return;
            }
        } else if (menuType == 3) {
            YYLinkApplyEntity yYLinkApplyEntity = this.userEntity;
            if (yYLinkApplyEntity != null && yYLinkApplyEntity.isMuteStatus()) {
                i = 0;
            }
            observable = apiService.voiceRoomMuteActionService(new RequestParams().getYYLinkMuteSeatParams(this.liveId, this.liveCount, str, i)).map(new ServerResultFunction<Object>() {
                /* class com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog.AnonymousClass4 */
            }).onErrorResumeNext(new HttpResultFunction());
            if (observable != null) {
            }
        }
        observable = null;
        if (observable != null) {
        }
    }

    private void sendGetLikeNumRequest() {
        ApiRetrofit.getInstance().getApiService().voiceRoomGetLikeNumService(new RequestParams().getLiveIdCountParams(this.liveId, this.liveCount)).map(new ServerResultFunction<YYLinkApplyEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog.AnonymousClass7 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindUntilEvent(FragmentEvent.DESTROY)).subscribe(new SimpleRxObserver<YYLinkApplyEntity>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.YYLinkActionMenuDialog.AnonymousClass6 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
            }

            public void accept(YYLinkApplyEntity yYLinkApplyEntity) {
                if (yYLinkApplyEntity != null && !TextUtils.isEmpty(yYLinkApplyEntity.surplusNum)) {
                    if (YYLinkActionMenuDialog.this.userEntity != null) {
                        YYLinkActionMenuDialog.this.userEntity.surplusNum = yYLinkApplyEntity.surplusNum;
                    }
                    String[] stringArray = YYLinkActionMenuDialog.this.getResources().getStringArray(R.array.fq_yy_link_action_menu);
                    Iterator it2 = YYLinkActionMenuDialog.this.actionMenuAdapter.getData().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        MenuEntity menuEntity = (MenuEntity) it2.next();
                        if (menuEntity.getMenuType() == 1) {
                            menuEntity.menuTitle = YYLinkActionMenuDialog.this.getDefaultLikeStr(stringArray[0], NumberUtils.string2int(yYLinkApplyEntity.surplusNum));
                            break;
                        }
                    }
                    YYLinkActionMenuDialog.this.actionMenuAdapter.notifyDataSetChanged();
                }
            }

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(int i, String str) {
                super.onError(i, str);
            }
        });
    }
}
