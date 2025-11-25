package com.slzhibo.library.ui.view.dialog;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.RelationLastLiveEntity;
import com.slzhibo.library.model.StartLiveVerifyEntity;
import com.slzhibo.library.ui.interfaces.OnPayLiveCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.math.BigDecimal;
import java.util.Arrays;

public class ChargeTypeDialog extends BaseDialogFragment {
    private String chargeType = "0";
    private SpinnerDialog chargeTypePop;
    private EditText etTicketsPrice;
    private String isAllowTicket = "0";
    private String isRelation = "0";
    private LinearLayout llRelationBg;
    private LinearLayout llTicketsPriceBg;
    private LinearLayout llUsePropsBg;
    private OnPayLiveCallback onSubmitListener;
    private RelationLastLiveEntity relationLastLiveEntity;
    private SpinnerDialog relationLivePop;
    private String ticketPrice;
    private TextView tvCancel;
    private TextView tvChargeType;
    private TextView tvPriceTimes;
    private TextView tvQueryTips;
    private TextView tvRelationLive;
    private TextView tvSubmit;
    private TextView tvUseProps;
    private SpinnerDialog usePropsPop;
    private StartLiveVerifyEntity verifyEntity;

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public double getWidthScale() {
        return 0.72d;
    }

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.verifyEntity = (StartLiveVerifyEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_pay_charge_type;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        this.llTicketsPriceBg = (LinearLayout) view.findViewById(R.id.ll_tickets_price_bg);
        this.llUsePropsBg = (LinearLayout) view.findViewById(R.id.ll_use_props_bg);
        this.llRelationBg = (LinearLayout) view.findViewById(R.id.ll_last_live_bg);
        this.tvChargeType = (TextView) view.findViewById(R.id.tv_charge_type);
        this.tvUseProps = (TextView) view.findViewById(R.id.tv_use_props);
        this.tvRelationLive = (TextView) view.findViewById(R.id.tv_relation_live);
        this.tvQueryTips = (TextView) view.findViewById(R.id.tv_query_tips);
        this.tvCancel = (TextView) view.findViewById(R.id.tv_cancel);
        this.tvSubmit = (TextView) view.findViewById(R.id.tv_submit);
        this.tvPriceTimes = (TextView) view.findViewById(R.id.tv_price_times);
        this.etTicketsPrice = (EditText) view.findViewById(R.id.et_tickets_price);
        StartLiveVerifyEntity startLiveVerifyEntity = this.verifyEntity;
        if (startLiveVerifyEntity != null && !TextUtils.isEmpty(startLiveVerifyEntity.getTicketPriceIntervalTips())) {
            this.etTicketsPrice.setHint(this.mContext.getString(R.string.fq_pay_tickets_price_interval_tips, this.verifyEntity.getTicketPriceIntervalTips()));
        }
        TextView textView = this.tvPriceTimes;
        Context context = this.mContext;
        textView.setText(context.getString(R.string.fq_pay_ticket_price, context.getString(R.string.fq_sl_money_str)));
        initDefaultData();
    }

    private void initDefaultData() {
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.fq_charge_type_menu);
        String[] stringArray2 = this.mContext.getResources().getStringArray(R.array.fq_allow_type_menu);
        String[] stringArray3 = this.mContext.getResources().getStringArray(R.array.fq_relation_type_menu);
        this.chargeTypePop = new SpinnerDialog(this, Arrays.asList(stringArray));
        this.chargeTypePop.setBackground(0);
        this.usePropsPop = new SpinnerDialog(this, Arrays.asList(stringArray2));
        this.usePropsPop.setBackground(0);
        this.relationLivePop = new SpinnerDialog(this, Arrays.asList(stringArray3));
        this.relationLivePop.setBackground(0);
        this.tvChargeType.setText(stringArray[0]);
        this.tvUseProps.setText(stringArray2[0]);
        this.tvRelationLive.setText(stringArray3[0]);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.tvChargeType.post(new Runnable() {
            /* class com.slzhibo.library.ui.view.dialog.ChargeTypeDialog.AnonymousClass1 */

            public void run() {
                ChargeTypeDialog.this.chargeTypePop.setWidth(ChargeTypeDialog.this.tvChargeType.getMeasuredWidth());
            }
        });
        this.tvUseProps.post(new Runnable() {
            /* class com.slzhibo.library.ui.view.dialog.ChargeTypeDialog.AnonymousClass2 */

            public void run() {
                ChargeTypeDialog.this.usePropsPop.setWidth(ChargeTypeDialog.this.tvUseProps.getMeasuredWidth());
            }
        });
        this.tvRelationLive.post(new Runnable() {
            /* class com.slzhibo.library.ui.view.dialog.ChargeTypeDialog.AnonymousClass3 */

            public void run() {
                ChargeTypeDialog.this.relationLivePop.setWidth(ChargeTypeDialog.this.tvRelationLive.getMeasuredWidth());
            }
        });
        this.tvChargeType.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.ChargeTypeDialog.AnonymousClass4 */

            public void onClick(View view) {
                ChargeTypeDialog.this.chargeTypePop.showPopupWindow(view);
            }
        });
        this.tvUseProps.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.ChargeTypeDialog.AnonymousClass5 */

            public void onClick(View view) {
                ChargeTypeDialog.this.usePropsPop.showPopupWindow(view);
            }
        });
        this.tvRelationLive.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.ChargeTypeDialog.AnonymousClass6 */

            public void onClick(View view) {
                ChargeTypeDialog.this.relationLivePop.showPopupWindow(view);
            }
        });
        this.chargeTypePop.setOnSpinnerItemClickListener(new SpinnerDialog.OnSpinnerItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.ChargeTypeDialog.AnonymousClass7 */

            @Override // com.slzhibo.library.ui.view.dialog.SpinnerDialog.OnSpinnerItemClickListener
            public void onItemClick(String str, int i) {
                ChargeTypeDialog.this.tvChargeType.setText(str);
                ChargeTypeDialog.this.chargeType = i == 0 ? "0" : "1";
                ChargeTypeDialog chargeTypeDialog = ChargeTypeDialog.this;
                boolean z = i == 1;
                chargeTypeDialog.initContentView(z);
            }
        });
        this.usePropsPop.setOnSpinnerItemClickListener(new SpinnerDialog.OnSpinnerItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.ChargeTypeDialog.AnonymousClass8 */

            @Override // com.slzhibo.library.ui.view.dialog.SpinnerDialog.OnSpinnerItemClickListener
            public void onItemClick(String str, int i) {
                ChargeTypeDialog.this.tvUseProps.setText(str);
                ChargeTypeDialog.this.isAllowTicket = i == 1 ? "1" : "0";
            }
        });
        this.relationLivePop.setOnSpinnerItemClickListener(new SpinnerDialog.OnSpinnerItemClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.ChargeTypeDialog.AnonymousClass9 */

            @Override // com.slzhibo.library.ui.view.dialog.SpinnerDialog.OnSpinnerItemClickListener
            public void onItemClick(String str, int i) {
                ChargeTypeDialog.this.tvRelationLive.setText(str);
                if (i == 1) {
                    ChargeTypeDialog.this.isRelation = "1";
                    ChargeTypeDialog.this.sendRelationRequest();
                    return;
                }
                ChargeTypeDialog.this.isRelation = "0";
                ChargeTypeDialog.this.tvQueryTips.setVisibility(View.INVISIBLE);
            }
        });
        this.tvCancel.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.ChargeTypeDialog.AnonymousClass10 */

            public void onClick(View view) {
                ChargeTypeDialog.this.dismiss();
            }
        });
        this.tvSubmit.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.ChargeTypeDialog.AnonymousClass11 */

            public void onClick(View view) {
                double d;
                if (!TextUtils.equals(ChargeTypeDialog.this.chargeType, "0")) {
                    ChargeTypeDialog chargeTypeDialog = ChargeTypeDialog.this;
                    chargeTypeDialog.ticketPrice = chargeTypeDialog.etTicketsPrice.getText().toString().trim();
                    if (TextUtils.isEmpty(ChargeTypeDialog.this.ticketPrice)) {
                        ChargeTypeDialog.this.showToast(R.string.fq_pay_tickets_price_empty_tips);
                    } else if (ChargeTypeDialog.this.ticketPrice.startsWith("0") || ChargeTypeDialog.this.ticketPrice.startsWith(".")) {
                        ChargeTypeDialog.this.showToast(R.string.fq_pay_live_price_error);
                    } else {
                        double string2Double = NumberUtils.string2Double(ChargeTypeDialog.this.ticketPrice);
                        if (SysConfigInfoManager.getInstance().isEnableExchangeProportion()) {
                            d = NumberUtils.mul(string2Double, 100.0d);
                        } else {
                            d = BigDecimal.valueOf(NumberUtils.mul(string2Double, 100.0d)).divide(new BigDecimal(10)).doubleValue();
                        }
                        if (ChargeTypeDialog.this.onSubmitListener != null) {
                            if (ChargeTypeDialog.this.relationLastLiveEntity == null) {
                                ChargeTypeDialog.this.isRelation = "0";
                            }
                            ChargeTypeDialog.this.onSubmitListener.onPayLiveInfoSubmit(ChargeTypeDialog.this.chargeType, String.valueOf(new Double(d).longValue()), ChargeTypeDialog.this.isAllowTicket, ChargeTypeDialog.this.isRelation, ChargeTypeDialog.this.relationLastLiveEntity);
                            ChargeTypeDialog.this.resetData();
                            ChargeTypeDialog.this.dismiss();
                        }
                    }
                } else if (ChargeTypeDialog.this.onSubmitListener != null) {
                    ChargeTypeDialog.this.dismiss();
                    ChargeTypeDialog.this.onSubmitListener.onPayLiveInfoSubmit("0", "", ChargeTypeDialog.this.isAllowTicket, ChargeTypeDialog.this.isRelation, null);
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint("WrongConstant")
    private void initContentView(boolean z) {
        int i = 0;
        this.llTicketsPriceBg.setVisibility(z ? View.VISIBLE : View.INVISIBLE);
        this.llUsePropsBg.setVisibility(z ? View.VISIBLE : View.INVISIBLE);
        this.llRelationBg.setVisibility(z ? View.VISIBLE : View.INVISIBLE);
        TextView textView = this.tvQueryTips;
        if (!z) {
            i = 4;
        }
        textView.setVisibility(i);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendRelationRequest() {
        ApiRetrofit.getInstance().getApiService().getRecentlyTicketRoomService(new RequestParams().getStartPayLiveVerifyParams()).map(new ServerResultFunction<RelationLastLiveEntity>() {
            /* class com.slzhibo.library.ui.view.dialog.ChargeTypeDialog.AnonymousClass13 */
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<RelationLastLiveEntity>(this.mContext) {
            /* class com.slzhibo.library.ui.view.dialog.ChargeTypeDialog.AnonymousClass12 */

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                ChargeTypeDialog.this.tvQueryTips.setVisibility(View.VISIBLE);
                ChargeTypeDialog.this.tvQueryTips.setText(R.string.fq_pay_relation_live_times_loading);
            }

            public void accept(RelationLastLiveEntity relationLastLiveEntity) {
                if (relationLastLiveEntity == null || TextUtils.isEmpty(relationLastLiveEntity.relationStartLiveId)) {
                    ChargeTypeDialog.this.setDefaultRelation();
                    return;
                }
                ChargeTypeDialog.this.relationLastLiveEntity = relationLastLiveEntity;
                ChargeTypeDialog.this.tvQueryTips.setText(( ChargeTypeDialog.this).mContext.getString(R.string.fq_pay_relation_live_times, relationLastLiveEntity.getCreateTime() + ConstantUtils.PLACEHOLDER_STR_ONE + relationLastLiveEntity.relationStartLiveTopic));
            }

            @Override // io.reactivex.Observer, com.slzhibo.library.utils.live.SimpleRxObserver
            public void onError(Throwable th) {
                super.onError(th);
                ChargeTypeDialog.this.setDefaultRelation();
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setDefaultRelation() {
        String[] stringArray = this.mContext.getResources().getStringArray(R.array.fq_relation_type_menu);
        this.isRelation = "0";
        this.relationLivePop.setSpinnerItemSelected(0);
        this.tvRelationLive.setText(stringArray[0]);
        this.tvQueryTips.setText(R.string.fq_pay_relation_live_times_empty);
        this.tvQueryTips.postDelayed(new Runnable() {
            /* class com.slzhibo.library.ui.view.dialog.ChargeTypeDialog.AnonymousClass14 */

            public void run() {
                ChargeTypeDialog.this.tvQueryTips.setVisibility(View.INVISIBLE);
            }
        }, 1000);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void resetData() {
        this.chargeType = "0";
        this.tvChargeType.setText(this.chargeTypePop.getDefaultItemMenu());
        this.chargeTypePop.setSpinnerItemSelected(0);
        this.isAllowTicket = "0";
        this.tvUseProps.setText(this.usePropsPop.getDefaultItemMenu());
        this.usePropsPop.setSpinnerItemSelected(0);
        this.isRelation = "0";
        this.tvRelationLive.setText(this.relationLivePop.getDefaultItemMenu());
        this.relationLivePop.setSpinnerItemSelected(0);
        this.tvQueryTips.setText("");
        this.tvQueryTips.setVisibility(View.INVISIBLE);
        this.ticketPrice = "";
        this.etTicketsPrice.setText("");
        initContentView(false);
        this.relationLastLiveEntity = null;
    }
}
