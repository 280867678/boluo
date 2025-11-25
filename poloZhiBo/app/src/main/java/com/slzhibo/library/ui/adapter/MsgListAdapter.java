package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.db.MsgDetailListEntity;
import com.slzhibo.library.model.db.MsgListEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* loaded from: classes2.dex */
public class MsgListAdapter extends BaseQuickAdapter<MsgListEntity, BaseViewHolder> {
    public MsgListAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, MsgListEntity msgListEntity) {
        MsgDetailListEntity lastMsgDetailListEntity = msgListEntity.getLastMsgDetailListEntity();
        String str = "";
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_msg_list_avatar), lastMsgDetailListEntity == null ? str : lastMsgDetailListEntity.targetAvatar);
        BaseViewHolder text = baseViewHolder.setText(R$id.tv_msg_list_name, StringUtils.formatStrLen(lastMsgDetailListEntity == null ? str : lastMsgDetailListEntity.targetName, 7)).setText(R$id.tv_msg_list_pre, StringUtils.formatStrLen(lastMsgDetailListEntity == null ? str : lastMsgDetailListEntity.msg, 15));
        int i = R$id.tv_msg_list_date;
        Context context = this.mContext;
        if (lastMsgDetailListEntity != null) {
            str = lastMsgDetailListEntity.time;
        }
        text.setText(i, DateUtils.getFriendlyTimeSpanByNow(context, NumberUtils.string2long(str)));
    }

    public void addMsg(MsgListEntity msgListEntity) {
        this.mData.add(0, msgListEntity);
        notifyItemInserted(0);
    }
}
