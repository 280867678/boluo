package com.slzhibo.library.ui.adapter;

import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.MessageDetailEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseMultiItemQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.i;
import java.util.List;

/* loaded from: classes2.dex */
public class LeaveMessageAdapter extends BaseMultiItemQuickAdapter<MessageDetailEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public View.OnClickListener f3487a;

    public LeaveMessageAdapter(List<MessageDetailEntity> list) {
        super(list);
        a();
    }

    public final void a() {
        addItemType(288, R$layout.fq_item_leave_msg_my);
        addItemType(ConstantUtils.MSG_TYPE_OTHER, R$layout.fq_item_leave_msg_other);
        addItemType(ConstantUtils.MSG_TYPE_ADDRESS, R$layout.fq_hd_address_info_view);
    }

    public void setOnGivenPrizeClickListener(View.OnClickListener onClickListener) {
        this.f3487a = onClickListener;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MessageDetailEntity messageDetailEntity) {
        if (messageDetailEntity != null) {
            switch (baseViewHolder.getItemViewType()) {
                case 288:
                    baseViewHolder.setText(R$id.tv_my_msg_content, messageDetailEntity.getContent()).setText(R$id.tv_time, a(messageDetailEntity));
                    return;
                case ConstantUtils.MSG_TYPE_OTHER /* 289 */:
                    GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_avatar), messageDetailEntity.getAvatar(), 6, ContextCompat.getColor(this.mContext, R$color.fq_colorWhite));
                    baseViewHolder.setText(R$id.tv_other_msg_content, messageDetailEntity.getContent()).setText(R$id.tv_time, a(messageDetailEntity));
                    return;
                case ConstantUtils.MSG_TYPE_ADDRESS /* 290 */:
                    baseViewHolder.setText(R$id.tv_address, this.mContext.getString(R$string.fq_hd_receive_address, messageDetailEntity.getContent())).setText(R$id.tv_time, a(messageDetailEntity));
                    TextView textView = (TextView) baseViewHolder.getView(R$id.tv_has_given_prize);
                    if (!TextUtils.isEmpty(messageDetailEntity.getReceiverUserId())) {
                        textView.setVisibility(0);
                        if (messageDetailEntity.isSelected()) {
                            textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_text_white_color));
                            textView.setBackgroundResource(0);
                            textView.setEnabled(false);
                        } else {
                            textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_hd_lottery_primary));
                            textView.setBackgroundResource(R$drawable.fq_achieve_bg_shape_white_round_corner);
                            textView.setEnabled(true);
                        }
                    } else {
                        textView.setVisibility(8);
                    }
                    View.OnClickListener onClickListener = this.f3487a;
                    if (onClickListener != null) {
                        textView.setOnClickListener(onClickListener);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public final String a(MessageDetailEntity messageDetailEntity) {
        return i.b(messageDetailEntity.getSendTime(), "MM月dd日 HH:mm");
    }
}
