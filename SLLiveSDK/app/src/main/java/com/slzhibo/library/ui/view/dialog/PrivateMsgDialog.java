package com.slzhibo.library.ui.view.dialog;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
//import android.support.v7.widget.LinearLayoutManager;
//import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.model.db.MsgDetailListEntity;
import com.slzhibo.library.model.db.MsgListEntity;
import com.slzhibo.library.model.db.ShortcutItemEntity;
import com.slzhibo.library.ui.adapter.MsgDetailListAdapter;
import com.slzhibo.library.ui.adapter.MsgListAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.ui.view.dialog.confirm.SureCancelDialog;
import com.slzhibo.library.ui.view.divider.RVDividerListMsg;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.PrivateMsgTipsView;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.ui.view.widget.rxbinding2.widget.RxTextView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SoftKeyboardUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PrivateMsgDialog extends BaseBottomDialogFragment {
    public static String CONTENT_TYPE_KEY = "CONTENT_TYPE_KEY";
    public static String TARGET_ID_KEY = "TARGET_ID_KEY";
    public static String TARGET_NAME_KEY = "TARGET_NAME_KEY";
    public static String TYPE_FORM_ANCHOR = "TYPE_FORM_ANCHOR";
    public static String TYPE_SOCKET_STATUS = "TYPE_SOCKET_STATUS";
    private ClipboardManager clipboardManager;
    private int curContentType = 1;
    private List<MsgDetailListEntity> curMsgDetailData;
    private MsgListEntity curMsgEntity;
    private final List<MsgDetailListEntity> detailList = new ArrayList();
    private EditText etMsgDetail;
    private EditText etShortCut;
    private FrameLayout flLeftIcon;
    private boolean isFromAnchor = false;
    private ImageView ivLeftIcon;
    private ImageView ivRightIcon;
    private ImageView ivShortcut;
    public SendPrivateMsgListener listener;
    private LinearLayout llMsgSendBg;
    private MsgDetailListAdapter msgDetailListAdapter;
    private LinearLayout msgDetailListRoot;
    private MsgListAdapter msgListAdapter;
    private List<MsgListEntity> msgListEntities;
    private LinearLayout msgShortcutRoot;
    private ViewStub myViewStab;
    private View rlReconnRoot;
    private RecyclerView rvMsgDetailList;
    private RecyclerView rvMsgList;
    private ShortcutPopDialog shortcutPopDialog;
    private boolean socketStatus;
    private String targetAvatar = "";
    private String targetId;
    private String targetName = "";
    private TextView tvClick;
    private TextView tvLength;
    private TextView tvLoading;
    private TextView tvMsgSend;
    private TextView tvSave;
    private TextView tvTip;
    private TextView tvTitle;
    private Html5WebView webViewDesc;

    public interface SendPrivateMsgListener {
        void onReConnSocket();

        void sendPrivateMsg(MsgDetailListEntity msgDetailListEntity);
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public float getDimAmount() {
        return 0.0f;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.5d;
    }

    public static PrivateMsgDialog newInstance(boolean z) {
        Bundle bundle = new Bundle();
        PrivateMsgDialog privateMsgDialog = new PrivateMsgDialog();
        bundle.putInt(CONTENT_TYPE_KEY, 1);
        bundle.putBoolean(TYPE_SOCKET_STATUS, z);
        privateMsgDialog.setArguments(bundle);
        return privateMsgDialog;
    }

    public static PrivateMsgDialog newInstance(boolean z, boolean z2) {
        Bundle bundle = new Bundle();
        PrivateMsgDialog privateMsgDialog = new PrivateMsgDialog();
        bundle.putBoolean(TYPE_FORM_ANCHOR, z);
        bundle.putInt(CONTENT_TYPE_KEY, 1);
        bundle.putBoolean(TYPE_SOCKET_STATUS, z2);
        privateMsgDialog.setArguments(bundle);
        return privateMsgDialog;
    }

    public static PrivateMsgDialog newInstance(String str, String str2, boolean z) {
        Bundle bundle = new Bundle();
        PrivateMsgDialog privateMsgDialog = new PrivateMsgDialog();
        bundle.putBoolean(TYPE_FORM_ANCHOR, true);
        bundle.putInt(CONTENT_TYPE_KEY, 2);
        bundle.putString(TARGET_ID_KEY, str2);
        bundle.putString(TARGET_NAME_KEY, str);
        bundle.putBoolean(TYPE_SOCKET_STATUS, z);
        privateMsgDialog.setArguments(bundle);
        return privateMsgDialog;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.isFromAnchor = bundle.getBoolean(TYPE_FORM_ANCHOR);
        this.curContentType = bundle.getInt(CONTENT_TYPE_KEY, 1);
        this.targetId = bundle.getString(TARGET_ID_KEY);
        this.targetName = bundle.getString(TARGET_NAME_KEY);
        this.socketStatus = bundle.getBoolean(TYPE_SOCKET_STATUS);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_private_msg;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.flLeftIcon = (FrameLayout) view.findViewById(R.id.fl_left_icon);
        this.tvTitle = (TextView) view.findViewById(R.id.tv_title);
        this.ivLeftIcon = (ImageView) view.findViewById(R.id.iv_left_icon);
        this.ivRightIcon = (ImageView) view.findViewById(R.id.iv_right_icon);
        this.tvLoading = (TextView) view.findViewById(R.id.tv_loading);
        this.rvMsgList = (RecyclerView) view.findViewById(R.id.rv_msg_list);
        this.rvMsgDetailList = (RecyclerView) view.findViewById(R.id.rv_msg_detail_list);
        this.msgListAdapter = new MsgListAdapter(R.layout.fq_item_list_msg_center);
        this.msgDetailListAdapter = new MsgDetailListAdapter(this.detailList);
        this.msgDetailListRoot = (LinearLayout) view.findViewById(R.id.ll_msg_detail_root);
        this.llMsgSendBg = (LinearLayout) view.findViewById(R.id.ll_msg_send_bg);
        this.etMsgDetail = (EditText) view.findViewById(R.id.et_msg_detail);
        this.tvMsgSend = (TextView) view.findViewById(R.id.tv_msg_detail_send);
        this.ivShortcut = (ImageView) view.findViewById(R.id.iv_shortcut);
        this.msgShortcutRoot = (LinearLayout) view.findViewById(R.id.ll_msg_shortcut_root);
        this.tvSave = (TextView) view.findViewById(R.id.tv_save);
        this.tvLength = (TextView) view.findViewById(R.id.tv_length);
        this.etShortCut = (EditText) view.findViewById(R.id.et_msg_shortcut_detail);
        this.webViewDesc = (Html5WebView) view.findViewById(R.id.web_view);
        this.myViewStab = (ViewStub) view.findViewById(R.id.view_stub);
        this.webViewDesc.getSettings().setLoadWithOverviewMode(false);
        this.webViewDesc.getSettings().setUseWideViewPort(false);
        initAdapter();
        initPop();
    }

    private void initPop() {
        this.shortcutPopDialog = new ShortcutPopDialog(this);
        this.shortcutPopDialog.setOnShortcutListener(new ShortcutPopDialog.OnShortcutListener() {
            /* class com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.AnonymousClass1 */

            @Override // com.slzhibo.library.ui.view.dialog.ShortcutPopDialog.OnShortcutListener
            public void onSelect(ShortcutItemEntity shortcutItemEntity) {
                MsgDetailListEntity createMyMsg = PrivateMsgDialog.this.createMyMsg(shortcutItemEntity.content);
                SendPrivateMsgListener sendPrivateMsgListener = PrivateMsgDialog.this.listener;
                if (sendPrivateMsgListener != null) {
                    sendPrivateMsgListener.sendPrivateMsg(createMyMsg);
                }
            }

            @Override // com.slzhibo.library.ui.view.dialog.ShortcutPopDialog.OnShortcutListener
            public void createShortcut() {
                PrivateMsgDialog.this.curContentType = 3;
                PrivateMsgDialog.this.initContent();
            }
        }).setBackground(0).setPopupGravity(48);
        ArrayList arrayList = new ArrayList();
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.fq_private_msg_shortcut_tips);
        for (String str : stringArray) {
            ShortcutItemEntity shortcutItemEntity = new ShortcutItemEntity();
            shortcutItemEntity.content = str;
            arrayList.add(shortcutItemEntity);
        }
        arrayList.addAll(DBUtils.getAllShortcut());
        this.shortcutPopDialog.setNewData(arrayList);
    }

    @SuppressLint("ResourceType")
    private void initAdapter() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
        linearLayoutManager.setAutoMeasureEnabled(false);
        linearLayoutManager.setOrientation(1);
        this.rvMsgList.setLayoutManager(linearLayoutManager);
        this.rvMsgList.setHasFixedSize(true);
        this.msgListAdapter.bindToRecyclerView(this.rvMsgList);
        this.rvMsgList.setItemAnimator(null);
        this.msgListAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 49));
        this.rvMsgList.setAdapter(this.msgListAdapter);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this.mContext);
        linearLayoutManager2.setAutoMeasureEnabled(false);
        linearLayoutManager2.setOrientation(1);
        this.rvMsgDetailList.setLayoutManager(linearLayoutManager2);
        this.rvMsgDetailList.setHasFixedSize(true);
        this.rvMsgDetailList.addItemDecoration(new RVDividerListMsg(this.mContext, 17170445));
        this.msgDetailListAdapter.addHeaderView(new PrivateMsgTipsView(this.mContext, this.isFromAnchor));
        this.msgDetailListAdapter.bindToRecyclerView(this.rvMsgDetailList);
        this.rvMsgDetailList.setAdapter(this.msgDetailListAdapter);
    }

    @Override // android.support.v4.app.Fragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxDialogFragment
    public void onResume() {
        super.onResume();
        initContent();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void initContent() {
        int i = this.curContentType;
        int i2 = 0;
        if (i == 1) {
            this.tvTitle.setText(R.string.fq_msg_center);
            this.ivLeftIcon.setImageResource(R.drawable.fq_ic_delete);
            this.ivRightIcon.setVisibility(View.VISIBLE);
            this.tvSave.setVisibility(View.GONE);
            sendMsgListRequest();
        } else if (i == 2) {
            this.tvTitle.setText(this.targetName);
            this.ivLeftIcon.setImageResource(R.drawable.fq_ic_achieve_back_black);
            this.ivRightIcon.setVisibility(View.GONE);
            this.tvSave.setVisibility(View.GONE);
            ImageView imageView = this.ivShortcut;
            if (!this.isFromAnchor) {
                i2 = 8;
            }
            imageView.setVisibility(i2);
            sendMsgDetailRequest();
        } else if (i == 3) {
            this.tvTitle.setText(R.string.fq_create_shortcut);
            this.ivLeftIcon.setImageResource(R.drawable.fq_ic_achieve_back_black);
            this.ivRightIcon.setVisibility(View.GONE);
            this.tvSave.setVisibility(View.VISIBLE);
            showContentView();
        } else if (i == 4) {
            this.tvTitle.setText(R.string.fq_msg_center_desc);
            this.ivLeftIcon.setImageResource(R.drawable.fq_ic_achieve_back_black);
            this.ivRightIcon.setVisibility(View.GONE);
            this.tvSave.setVisibility(View.GONE);
            sendDescRequest();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showLoadingView() {
        this.tvLoading.setVisibility(View.VISIBLE);
        this.rvMsgList.setVisibility(View.INVISIBLE);
        this.msgDetailListRoot.setVisibility(View.INVISIBLE);
        this.msgShortcutRoot.setVisibility(View.INVISIBLE);
        this.webViewDesc.setVisibility(View.INVISIBLE);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void showContentView() {
        int i = 4;
        this.tvLoading.setVisibility(View.INVISIBLE);
        this.rvMsgList.setVisibility(this.curContentType == 1 ? View.VISIBLE : View.INVISIBLE);
        this.msgDetailListRoot.setVisibility(this.curContentType == 2 ? View.VISIBLE : View.INVISIBLE);
        this.msgShortcutRoot.setVisibility(this.curContentType == 3 ? View.VISIBLE : View.INVISIBLE);
        Html5WebView html5WebView = this.webViewDesc;
        if (this.curContentType == 4) {
            i = 0;
        }
        html5WebView.setVisibility(i);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        this.flLeftIcon.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.AnonymousClass2 */

            public void onClick(View view) {
                if (PrivateMsgDialog.this.curContentType == 1) {
                    if (DBUtils.isClearAllMsgList()) {
                        SureCancelDialog.newInstance(PrivateMsgDialog.this.getString(R.string.fq_msg_list), PrivateMsgDialog.this.getString(R.string.fq_sure_clear_all_msg_record), PrivateMsgDialog.this.getString(R.string.fq_btn_cancel), PrivateMsgDialog.this.getString(R.string.fq_btn_confirm), R.color.fq_text_black, new View.OnClickListener() {
                            /* class com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.AnonymousClass2.AnonymousClass1 */

                            public void onClick(View view) {
                                DBUtils.deletePrivateMsgList();
                                PrivateMsgDialog.this.msgListEntities.clear();
                                PrivateMsgDialog.this.msgListAdapter.notifyDataSetChanged();
                            }
                        }).show(PrivateMsgDialog.this.getFragmentManager());
                    }
                } else if (PrivateMsgDialog.this.curContentType == 2 || PrivateMsgDialog.this.curContentType == 4) {
                    SoftKeyboardUtils.hideSoftKeyboard(PrivateMsgDialog.this.etMsgDetail);
                    PrivateMsgDialog.this.curContentType = 1;
                    PrivateMsgDialog.this.initContent();
                } else if (PrivateMsgDialog.this.curContentType == 3) {
                    SoftKeyboardUtils.hideSoftKeyboard(PrivateMsgDialog.this.etShortCut);
                    PrivateMsgDialog.this.curContentType = 2;
                    PrivateMsgDialog.this.initContent();
                }
            }
        });
        this.rvMsgDetailList.setOnTouchListener(new View.OnTouchListener() {
            /* class com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.AnonymousClass3 */

            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getActionMasked() != 1) {
                    return false;
                }
                SoftKeyboardUtils.hideSoftKeyboard(PrivateMsgDialog.this.etMsgDetail);
                return false;
            }
        });
        this.ivRightIcon.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$PrivateMsgDialog$bjCV7wxZSVclFmaAMfFZLNnCBKA */

            public final void onClick(View view) {
                PrivateMsgDialog.this.lambda$initListener$0$PrivateMsgDialog(view);
            }
        });
        this.msgListAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$PrivateMsgDialog$z2S97yLhE1OmvCOnrTaVS0P6XxM */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                PrivateMsgDialog.this.lambda$initListener$1$PrivateMsgDialog(baseQuickAdapter, view, i);
            }
        });
        this.msgDetailListAdapter.setOnItemLongClickListener(new BaseQuickAdapter.OnItemLongClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.AnonymousClass4 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemLongClickListener
            public boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MsgDetailListEntity msgDetailListEntity = (MsgDetailListEntity) baseQuickAdapter.getItem(i);
                if (msgDetailListEntity == null) {
                    return false;
                }
                if (PrivateMsgDialog.this.clipboardManager == null) {
                    PrivateMsgDialog privateMsgDialog = PrivateMsgDialog.this;
                    privateMsgDialog.clipboardManager = (ClipboardManager) ( privateMsgDialog).mContext.getSystemService(Context.CLIPBOARD_SERVICE);
                }
                PrivateMsgDialog.this.clipboardManager.setPrimaryClip(ClipData.newPlainText("text/plain", msgDetailListEntity.msg));
                PrivateMsgDialog.this.showToast(R.string.fq_copy_success);
                return false;
            }
        });
        this.tvMsgSend.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.AnonymousClass5 */

            public void onClick(View view) {
                PrivateMsgDialog.this.sendMsg();
            }
        });
        this.etMsgDetail.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            /* class com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.AnonymousClass6 */

            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 4) {
                    return true;
                }
                PrivateMsgDialog.this.sendMsg();
                return true;
            }
        });
        this.ivShortcut.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.AnonymousClass7 */

            public void onClick(View view) {
                if (PrivateMsgDialog.this.shortcutPopDialog != null && !PrivateMsgDialog.this.shortcutPopDialog.isShowing()) {
                    PrivateMsgDialog.this.shortcutPopDialog.showPopupWindow(PrivateMsgDialog.this.llMsgSendBg);
                }
            }
        });
        this.tvSave.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.$$Lambda$PrivateMsgDialog$z6rXbXhXawgWosCUK2swF97juTE */

            public final void onClick(View view) {
                PrivateMsgDialog.this.lambda$initListener$2$PrivateMsgDialog(view);
            }
        });
        this.etShortCut.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            /* class com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.AnonymousClass8 */

            public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 6) {
                    return true;
                }
                PrivateMsgDialog.this.saveShortCutMsg();
                return true;
            }
        });
        RxTextView.textChanges(this.etShortCut).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<CharSequence>() {
            /* class com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.AnonymousClass9 */

            public void accept(CharSequence charSequence) {
                int length = charSequence.toString().length();
                if (length <= 20) {
                    PrivateMsgDialog.this.tvLength.setText(length + "/" + 20);
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$PrivateMsgDialog(View view) {
        this.curContentType = 4;
        initContent();
    }

    public /* synthetic */ void lambda$initListener$1$PrivateMsgDialog(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        this.curMsgEntity = (MsgListEntity) baseQuickAdapter.getItem(i);
        MsgListEntity msgListEntity = this.curMsgEntity;
        if (msgListEntity != null) {
            this.targetId = msgListEntity.targetId;
            String str = "";
            this.targetName = msgListEntity.getLastMsgDetailListEntity() == null ? str : this.curMsgEntity.getLastMsgDetailListEntity().targetName;
            if (this.curMsgEntity.getLastMsgDetailListEntity() != null) {
                str = this.curMsgEntity.getLastMsgDetailListEntity().targetAvatar;
            }
            this.targetAvatar = str;
            this.curContentType = 2;
            initContent();
        }
    }

    public /* synthetic */ void lambda$initListener$2$PrivateMsgDialog(View view) {
        saveShortCutMsg();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendMsg() {
        String trim = this.etMsgDetail.getEditableText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            showToast(getString(R.string.fq_msg_not_allow_empty));
        } else if (trim.length() > 52) {
            showToast(getString(R.string.fq_private_msg_length));
        } else {
            MsgDetailListEntity createMyMsg = createMyMsg(trim);
            this.etMsgDetail.setText("");
            SendPrivateMsgListener sendPrivateMsgListener = this.listener;
            if (sendPrivateMsgListener != null) {
                sendPrivateMsgListener.sendPrivateMsg(createMyMsg);
            }
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void saveShortCutMsg() {
        String trim = this.etShortCut.getEditableText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            showToast(R.string.fq_create_shortcut_not_empty);
            return;
        }
        SoftKeyboardUtils.hideSoftKeyboard(this.etShortCut);
        ShortcutItemEntity shortcutItemEntity = new ShortcutItemEntity();
        shortcutItemEntity.userId = UserInfoManager.getInstance().getUserId();
        shortcutItemEntity.content = trim;
        shortcutItemEntity.createTime = String.valueOf(System.currentTimeMillis());
        DBUtils.saveOneShortcut(shortcutItemEntity);
        showToast(R.string.fq_achieve_save_success);
        ShortcutPopDialog shortcutPopDialog2 = this.shortcutPopDialog;
        if (shortcutPopDialog2 != null) {
            shortcutPopDialog2.addShortcutMsg(shortcutItemEntity);
        }
        this.etShortCut.setText("");
        this.curContentType = 2;
        initContent();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private MsgDetailListEntity createMyMsg(String str) {
        MsgDetailListEntity msgDetailListEntity = new MsgDetailListEntity();
        msgDetailListEntity.userId = UserInfoManager.getInstance().getUserId();
        msgDetailListEntity.targetId = this.targetId;
        msgDetailListEntity.targetAvatar = this.targetAvatar;
        msgDetailListEntity.targetName = this.targetName;
        msgDetailListEntity.msg = str;
        msgDetailListEntity.type = 1;
        msgDetailListEntity.time = String.valueOf(System.currentTimeMillis());
        msgDetailListEntity.status = -1;
        msgDetailListEntity.messageId = UUID.randomUUID().toString().replaceAll("-", "") + System.currentTimeMillis();
        DBUtils.saveOnePrivateMsgDetail(msgDetailListEntity);
        MsgListEntity msgListEntity = new MsgListEntity();
        msgListEntity.userId = UserInfoManager.getInstance().getUserId();
        msgListEntity.appId = UserInfoManager.getInstance().getAppId();
        msgListEntity.targetId = this.targetId;
        msgListEntity.time = String.valueOf(System.currentTimeMillis());
        DBUtils.saveOrUpdateMsgList(msgListEntity);
        this.msgDetailListAdapter.addMsg(msgDetailListEntity);
        return msgDetailListEntity;
    }

    public void changeMsgStatus(String str, String str2) {
        MsgDetailListAdapter msgDetailListAdapter2 = this.msgDetailListAdapter;
        if (msgDetailListAdapter2 != null) {
            msgDetailListAdapter2.changeMsgStatus(str, NumberUtils.string2int(str2));
        }
    }

    public void changeNetStatus(boolean z) {
        this.socketStatus = !z;
        if (z) {
            View view = this.rlReconnRoot;
            if (view != null) {
                view.setVisibility(View.GONE);
                return;
            }
            return;
        }
        if (this.rlReconnRoot == null) {
            this.rlReconnRoot = this.myViewStab.inflate();
            this.tvTip = (TextView) this.rlReconnRoot.findViewById(R.id.tv_reconn_tip);
            this.tvClick = (TextView) this.rlReconnRoot.findViewById(R.id.tv_click_reconn);
            this.tvClick.setOnClickListener(new View.OnClickListener() {
                /* class com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.AnonymousClass10 */

                public void onClick(View view) {
                    PrivateMsgDialog.this.tvClick.setVisibility(View.INVISIBLE);
                    PrivateMsgDialog.this.tvTip.setText(PrivateMsgDialog.this.getString(R.string.fq_conning_socket));
                    SendPrivateMsgListener sendPrivateMsgListener = PrivateMsgDialog.this.listener;
                    if (sendPrivateMsgListener != null) {
                        sendPrivateMsgListener.onReConnSocket();
                    }
                }
            });
        }
        this.rlReconnRoot.setVisibility(View.VISIBLE);
        this.tvTip.setText(getString(R.string.fq_socket_conn_error));
        this.tvClick.setVisibility(View.VISIBLE);
    }

    public void setSendPrivateMsgListener(SendPrivateMsgListener sendPrivateMsgListener) {
        this.listener = sendPrivateMsgListener;
    }

    public void dealMsg(MsgListEntity msgListEntity, MsgDetailListEntity msgDetailListEntity) {
        int i = this.curContentType;
        if (i == 1) {
            boolean z = false;
            int i2 = 0;
            while (true) {
                if (i2 >= this.msgListEntities.size()) {
                    break;
                } else if (TextUtils.equals(this.msgListEntities.get(i2).targetId, msgListEntity.targetId)) {
                    MsgListAdapter msgListAdapter2 = this.msgListAdapter;
                    msgListAdapter2.notifyItemChanged(i2 + msgListAdapter2.getHeaderLayoutCount());
                    z = true;
                    break;
                } else {
                    i2++;
                }
            }
            if (!z) {
                this.msgListAdapter.addMsg(msgListEntity);
            }
        } else if (i == 2) {
            if (TextUtils.equals(this.targetId, msgDetailListEntity.targetId)) {
                this.msgDetailListAdapter.addMsg(msgDetailListEntity);
            }
        }
    }

    private void sendMsgListRequest() {
        Observable.just(DBUtils.getAllMsgList()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<MsgListEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.AnonymousClass11 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                PrivateMsgDialog.this.showLoadingView();
            }

            public void accept(List<MsgListEntity> list) {
                PrivateMsgDialog.this.msgListEntities = list;
                PrivateMsgDialog.this.msgListAdapter.setNewData(PrivateMsgDialog.this.msgListEntities);
                PrivateMsgDialog.this.showContentView();
                PrivateMsgDialog privateMsgDialog = PrivateMsgDialog.this;
                privateMsgDialog.changeNetStatus(!privateMsgDialog.socketStatus);
            }
        });
    }

    private void sendMsgDetailRequest() {
        Observable.just(DBUtils.getAllPrivateMsgDetail(UserInfoManager.getInstance().getUserId(), this.targetId)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<MsgDetailListEntity>>() {
            /* class com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.AnonymousClass12 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                PrivateMsgDialog.this.showLoadingView();
            }

            public void accept(List<MsgDetailListEntity> list) {
                if (list != null) {
                    PrivateMsgDialog.this.curMsgDetailData = list;
                    PrivateMsgDialog.this.msgDetailListAdapter.setNewData(PrivateMsgDialog.this.curMsgDetailData);
                    ((LinearLayoutManager) PrivateMsgDialog.this.rvMsgDetailList.getLayoutManager()).scrollToPositionWithOffset(PrivateMsgDialog.this.curMsgDetailData.size() - 1, 0);
                    PrivateMsgDialog.this.showContentView();
                    PrivateMsgDialog privateMsgDialog = PrivateMsgDialog.this;
                    privateMsgDialog.changeNetStatus(!privateMsgDialog.socketStatus);
                }
            }
        });
    }

    private void sendDescRequest() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_PRIVATE_MSG)).map(new ServerResultFunction<H5WebDataEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.AnonymousClass14 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<H5WebDataEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.PrivateMsgDialog.AnonymousClass13 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                PrivateMsgDialog.this.showLoadingView();
            }

            public void accept(H5WebDataEntity h5WebDataEntity) {
                if (h5WebDataEntity != null) {
                    PrivateMsgDialog.this.showContentView();
                    PrivateMsgDialog.this.webViewDesc.loadDataWithUrl(h5WebDataEntity.value);
                }
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
            }
        });
    }
}
