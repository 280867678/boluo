package com.example.boluouitest2zhibo.Fragment.Dialog;



import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import com.example.boluouitest2zhibo.Fragment.xinlei.utils.StringUtils;
import com.example.boluouitest2zhibo.R;


/* loaded from: classes10.dex */
public class LoginDialog extends Dialog {
    private String leftText;
    private View.OnClickListener mLeftOnClickListener;
    private View.OnClickListener mRightOnClickListener;
    private String text;
    private TextView tvLeft;
    private TextView tvRight;
    private TextView tvTitle;

    public LoginDialog(Context context) {
        super(context, R.style.Dialog_base);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_login);
        setCanceledOnTouchOutside(true);
        initView();
    }

    public void initView() {
        this.tvLeft = (TextView) findViewById(R.id.tv_left);
        this.tvRight = (TextView) findViewById(R.id.tv_right);
        this.tvTitle = (TextView) findViewById(R.id.tv_title);
        this.tvTitle.setText(StringUtils.emptyString(this.text));
        if (!TextUtils.isEmpty(this.leftText)) {
            this.tvLeft.setText(StringUtils.emptyString(this.leftText));
        }
        this.tvLeft.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.LoginDialog.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                LoginDialog.this.dismiss();
                if (LoginDialog.this.mLeftOnClickListener != null) {
                    LoginDialog.this.mLeftOnClickListener.onClick(view);
                }
            }
        });
        this.tvRight.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.LoginDialog.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                LoginDialog.this.dismiss();
                if (LoginDialog.this.mRightOnClickListener != null) {
                    LoginDialog.this.mRightOnClickListener.onClick(view);
                }
            }
        });
    }

    public void setText(String str) {
        this.text = str;
        TextView textView = this.tvTitle;
        if (textView != null) {
            textView.setText(StringUtils.emptyString(str));
        }
    }

    public void setLeftText(String str) {
        this.leftText = str;
        TextView textView = this.tvLeft;
        if (textView != null) {
            textView.setText(StringUtils.emptyString(str));
        }
    }

    public void setLeftOnClickListener(View.OnClickListener onClickListener) {
        this.mLeftOnClickListener = onClickListener;
    }

    public void setRightOnClickListener(View.OnClickListener onClickListener) {
        this.mRightOnClickListener = onClickListener;
    }
}

