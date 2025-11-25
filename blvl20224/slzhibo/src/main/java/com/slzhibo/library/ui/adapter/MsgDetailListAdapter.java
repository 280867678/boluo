package com.slzhibo.library.ui.adapter;

import android.content.Intent;
import android.graphics.Color;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.LinearLayoutManager;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.db.MsgDetailListEntity;
import com.slzhibo.library.ui.activity.mylive.AwardHistoryActivity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseMultiItemQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.i.h;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class MsgDetailListAdapter extends BaseMultiItemQuickAdapter<MsgDetailListEntity, BaseViewHolder> {

    /* loaded from: classes2.dex */
    public class a extends ClickableSpan {
        public a() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            Intent intent = new Intent(MsgDetailListAdapter.this.mContext, AwardHistoryActivity.class);
            intent.putExtra(ConstantUtils.RESULT_FLAG, true);
            MsgDetailListAdapter.this.mContext.startActivity(intent);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(Color.parseColor("#FF5F52"));
            textPaint.setUnderlineText(false);
        }
    }

    public MsgDetailListAdapter(List<MsgDetailListEntity> list) {
        super(list);
        a();
    }

    public final SpannableString c(MsgDetailListEntity msgDetailListEntity) {
        String str = msgDetailListEntity.msg;
        SpannableString spannableString = new SpannableString(str);
        try {
            String str2 = msgDetailListEntity.flagContent;
            int indexOf = str.indexOf(str2);
            spannableString.setSpan(new a(), indexOf, str2.length() + indexOf, 33);
        } catch (Exception unused) {
        }
        return spannableString;
    }

    public final void a() {
        addItemType(1, R$layout.fq_item_my_msg);
        addItemType(2, R$layout.fq_item_other_msg);
    }

    public final void b(MsgDetailListEntity msgDetailListEntity) {
        if (this.mData.size() + 1 >= 150) {
            this.mData.removeAll(new ArrayList<>(this.mData.subList(0, 50)));
            notifyItemRangeRemoved(getHeaderLayoutCount() + 0, 50);
            h.d(msgDetailListEntity.targetId);
        }
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, MsgDetailListEntity msgDetailListEntity) {
        int itemViewType = baseViewHolder.getItemViewType();
        if (itemViewType == 1) {
            int i2 = 0;
            if (msgDetailListEntity.status == -1 && System.currentTimeMillis() - NumberUtils.string2long(msgDetailListEntity.time) > 10000) {
                msgDetailListEntity.status = 0;
            }
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.fq_loading_img);
            imageView.setImageResource(msgDetailListEntity.status == -1 ? R$drawable.fq_ic_private_msg_loading_anim : R$drawable.fq_ic_private_msg_send_fail);
            if (msgDetailListEntity.status == 1) {
                i2 = 4;
            }
            imageView.setVisibility(i2);
            TextView textView = (TextView) baseViewHolder.getView(R$id.tv_my_msg_content);
            if (msgDetailListEntity.isRedLabelFlag()) {
                textView.setText(c(msgDetailListEntity));
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                return;
            }
            textView.setText(msgDetailListEntity.msg);
        } else if (itemViewType == 2) {
            GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_avatar), msgDetailListEntity.targetAvatar, 6, ContextCompat.getColor(this.mContext, R$color.fq_colorWhite));
            TextView textView2 = (TextView) baseViewHolder.getView(R$id.tv_other_msg_content);
            if (msgDetailListEntity.isRedLabelFlag()) {
                textView2.setText(c(msgDetailListEntity));
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
                return;
            }
            textView2.setText(msgDetailListEntity.msg);
        }
    }

    public void a(MsgDetailListEntity msgDetailListEntity) {
        synchronized (this) {
            b(msgDetailListEntity);
            this.mData.add(msgDetailListEntity);
            notifyItemInserted(this.mData.size());
            if (!getRecyclerView().canScrollVertically(1)) {
                ((LinearLayoutManager) getRecyclerView().getLayoutManager()).scrollToPositionWithOffset(this.mData.size() - 1, 0);
            }
        }
    }

    public void a(String str, int i2) {
        synchronized (this) {
            int i3 = 0;
            while (true) {
                if (i3 >= this.mData.size()) {
                    break;
                }
                MsgDetailListEntity msgDetailListEntity = (MsgDetailListEntity) this.mData.get(i3);
                if (TextUtils.equals(msgDetailListEntity.messageId, str)) {
                    msgDetailListEntity.status = i2;
                    notifyItemChanged(i3 + getHeaderLayoutCount());
                    break;
                }
                i3++;
            }
        }
    }
}
