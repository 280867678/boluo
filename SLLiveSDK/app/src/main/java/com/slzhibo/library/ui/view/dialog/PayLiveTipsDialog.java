package com.slzhibo.library.ui.view.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
//import android.support.v4.content.ContextCompat;
import android.text.Html;
import android.view.View;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.slzhibo.library.R;
import com.slzhibo.library.ui.interfaces.OnPayLiveCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment;
import com.slzhibo.library.utils.NumberUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;

public class PayLiveTipsDialog extends BaseDialogFragment {
    private CompositeDisposable compositeDisposable;
    private OnPayLiveCallback onPayLiveCallback;

    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public boolean getCancelOutside() {
        return true;
    }

    public static PayLiveTipsDialog newInstance(String str, String str2, OnPayLiveCallback onPayLiveCallback2) {
        Bundle bundle = new Bundle();
        PayLiveTipsDialog payLiveTipsDialog = new PayLiveTipsDialog();
        payLiveTipsDialog.setArguments(bundle);
        bundle.putString("LIVE_TIME", str);
        bundle.putString("LIVE_PRICE", str2);
        payLiveTipsDialog.setOnPayLiveCallback(onPayLiveCallback2);
        return payLiveTipsDialog;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public int getLayoutRes() {
        return R.layout.fq_dialog_auth_tips;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.ui.view.dialog.base.BaseDialogFragment
    public void initView(View view) {
        if (this.compositeDisposable == null) {
            this.compositeDisposable = new CompositeDisposable();
        }
        String argumentsString = getArgumentsString("LIVE_TIME");
        String argumentsString2 = getArgumentsString("LIVE_PRICE");
        onPayLiveTimerHandle(NumberUtils.string2long(argumentsString, 60) + 5);
        TextView textView = (TextView) view.findViewById(R.id.tv_content);
        TextView textView2 = (TextView) view.findViewById(R.id.tv_sure);
        TextView textView3 = (TextView) view.findViewById(R.id.tv_cancel);
        textView3.setText(R.string.fq_pay_deal_with_later);
        textView2.setText(R.string.fq_pay_enter_room_tips);
        textView2.setEnabled(true);
        textView.setTextColor(ContextCompat.getColor(this.mContext, R.color.fq_text_black));
        textView.setText(Html.fromHtml(this.mContext.getString(R.string.fq_pay_live_tips_dialog_title, argumentsString, argumentsString2)));
        textView3.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.PayLiveTipsDialog.AnonymousClass1 */

            public void onClick(View view) {
                if (PayLiveTipsDialog.this.onPayLiveCallback != null) {
                    PayLiveTipsDialog.this.dismiss();
                    PayLiveTipsDialog.this.onPayLiveCallback.onPayCancelListener();
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.dialog.PayLiveTipsDialog.AnonymousClass2 */

            public void onClick(View view) {
                if (PayLiveTipsDialog.this.onPayLiveCallback != null) {
                    PayLiveTipsDialog.this.dismiss();
                    PayLiveTipsDialog.this.onPayLiveCallback.onPayEnterClickListener(view);
                }
            }
        });
    }

    public void setOnPayLiveCallback(OnPayLiveCallback onPayLiveCallback2) {
        this.onPayLiveCallback = onPayLiveCallback2;
    }

    @Override // android.support.v4.app.DialogFragment, com.slzhibo.library.ui.view.dialog.base.BaseRxDialogFragment
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        OnPayLiveCallback onPayLiveCallback2 = this.onPayLiveCallback;
        if (onPayLiveCallback2 != null) {
            onPayLiveCallback2.onPayCancelListener();
        }
    }

    private void onPayLiveTimerHandle(long j) {
        Disposable subscribe = Observable.timer(j, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() {
            /* class com.slzhibo.library.ui.view.dialog.PayLiveTipsDialog.AnonymousClass3 */

            public void accept(Long l) throws Exception {
                if (PayLiveTipsDialog.this.onPayLiveCallback != null) {
                    PayLiveTipsDialog.this.onPayLiveCallback.onPayExitClickListener();
                }
            }
        });
        CompositeDisposable compositeDisposable2 = this.compositeDisposable;
        if (compositeDisposable2 != null) {
            compositeDisposable2.add(subscribe);
        }
    }

    public void compositeDisposableClear() {
        CompositeDisposable compositeDisposable2 = this.compositeDisposable;
        if (compositeDisposable2 != null) {
            compositeDisposable2.clear();
        }
    }
}
