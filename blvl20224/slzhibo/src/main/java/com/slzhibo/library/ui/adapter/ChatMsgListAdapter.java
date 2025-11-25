package com.slzhibo.library.ui.adapter;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.support.annotation.ColorRes;
import android.support.annotation.DrawableRes;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.LinearLayoutManager;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.ChatEntity;
import com.slzhibo.library.model.IconEntity;
import com.slzhibo.library.ui.adapter.ChatMsgListAdapter;
import com.slzhibo.library.ui.view.custom.UserGradeView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import e.t.a.f.g;
import e.t.a.h.f.h.b;
import e.t.a.h.f.h.d;
import e.t.a.i.k;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public class ChatMsgListAdapter extends BaseQuickAdapter<ChatEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3466a = false;

    /* renamed from: b  reason: collision with root package name */
    public a f3467b;

    /* loaded from: classes2.dex */
    public interface a {
        void a(ChatEntity chatEntity);
    }

    public ChatMsgListAdapter(int i2) {
        super(i2);
    }

    public void a(boolean z) {
        this.f3466a = z;
        notifyDataSetChanged();
    }

    public final boolean b(String str) {
        return AppUtils.isAnchor(str) || AppUtils.isHouseManager(str) || AppUtils.isHouseSuperManager(str);
    }

    @ColorRes
    public final int c(int i2) {
        return R$color.fq_live_msg_audience_color;
    }

    @DrawableRes
    public final int d(int i2) {
        switch (i2) {
            case 1:
                return R$drawable.fq_ic_nobility_badge_msg_1;
            case 2:
                return R$drawable.fq_ic_nobility_badge_msg_2;
            case 3:
                return R$drawable.fq_ic_nobility_badge_msg_3;
            case 4:
                return R$drawable.fq_ic_nobility_badge_msg_4;
            case 5:
                return R$drawable.fq_ic_nobility_badge_msg_5;
            case 6:
                return R$drawable.fq_ic_nobility_badge_msg_6;
            case 7:
                return R$drawable.fq_ic_nobility_badge_msg_7;
            default:
                return -1;
        }
    }

    public final d e(@DrawableRes int i2) {
        return new d(a(ContextCompat.getDrawable(this.mContext, i2)));
    }

    public void setOnItemClickListener(a aVar) {
        this.f3467b = aVar;
    }

    public void a(ChatEntity chatEntity) {
        if (chatEntity != null) {
            if (this.mData == null) {
                this.mData = new LinkedList();
            }
            a(1);
            this.mData.add(chatEntity);
            notifyItemInserted(this.mData.size());
            if (!getRecyclerView().canScrollVertically(1)) {
                ((LinearLayoutManager) getRecyclerView().getLayoutManager()).scrollToPositionWithOffset(this.mData.size() - 1, 0);
            }
        }
    }

    @DrawableRes
    public final int b(int i2) {
        if (i2 == 0) {
            return -1;
        }
        if (i2 == 1 || i2 == 2) {
            boolean z = this.f3466a;
            return R$drawable.fq_ic_live_msg_mouth_guard_big;
        } else if (i2 != 3) {
            return -1;
        } else {
            boolean z2 = this.f3466a;
            return R$drawable.fq_ic_live_msg_year_guard_big;
        }
    }

    public void a(List<ChatEntity> list) {
        if (list != null && list.size() != 0) {
            if (this.mData == null) {
                this.mData = new LinkedList();
            }
            a(list.size());
            this.mData.addAll(list);
            notifyDataSetChanged();
            if (!getRecyclerView().canScrollVertically(1)) {
                ((LinearLayoutManager) getRecyclerView().getLayoutManager()).scrollToPositionWithOffset(this.mData.size() - 1, 0);
            }
        }
    }

    public final void a(int i2) {
        if (i2 + this.mData.size() > 400) {
            this.mData.removeAll(new ArrayList<>(this.mData.subList(100, 200)));
            notifyItemRangeRemoved(100, 100);
        }
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, final ChatEntity chatEntity) {
        Drawable a2;
        int i2;
        int indexOf;
        LinearLayout linearLayout = (LinearLayout) baseViewHolder.getView(R$id.ll_msg_bg);
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_chat_text);
        UserGradeView userGradeView = (UserGradeView) baseViewHolder.getView(R$id.user_grade_view);
        userGradeView.setVisibility(8);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_mark);
        imageView.setVisibility(8);
        if (chatEntity != null && !TextUtils.isEmpty(chatEntity.getMsgText())) {
            linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_gray));
            textView.setTextSize(2, this.f3466a ? 18.0f : 12.0f);
            textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color));
            textView.setMovementMethod(null);
            String str = "  ";
            boolean z = false;
            switch (chatEntity.getMsgType()) {
                case 0:
                    IconEntity a3 = a(chatEntity, userGradeView);
                    String msgSendName = chatEntity.getMsgSendName();
                    int length = a3.value.length();
                    int length2 = msgSendName.length() + length;
                    StringBuilder sb = new StringBuilder();
                    sb.append(a3.value);
                    sb.append(msgSendName);
                    sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    sb.append(chatEntity.getMsgText());
                    if (!TextUtils.isEmpty(chatEntity.getCarIcon())) {
                        sb.append(str);
                    }
                    String sb2 = sb.toString();
                    a3.value = sb2;
                    SpannableString spannableString = new SpannableString(sb2);
                    a(a3, spannableString, textView);
                    spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, c(chatEntity.getNobilityType()))), length, length2, 33);
                    spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color)), length2, a3.value.length(), 33);
                    if (!TextUtils.isEmpty(chatEntity.getCarIcon())) {
                        File b2 = g.c().b(chatEntity.getCarIcon());
                        int length3 = a3.value.length() - 1;
                        int length4 = a3.value.length();
                        if (b2 == null || !k.d(b2)) {
                            b bVar = new b(textView);
                            bVar.a(chatEntity.getCarIcon());
                            bVar.a(e.b.a.b.d.a(30.0f));
                            spannableString.setSpan(bVar, length3, length4, 33);
                        } else {
                            Bitmap a4 = e.b.a.b.g.a(e.b.a.b.g.c(b2), e.b.a.b.d.a(35.0f), e.b.a.b.d.a(30.0f));
                            if (!(a4 == null || (a2 = a(e.b.a.b.g.a(a4))) == null)) {
                                spannableString.setSpan(new d(a2), length3, length4, 33);
                            }
                        }
                    }
                    textView.setText(spannableString);
                    break;
                case 1:
                case 3:
                    if (chatEntity.getGuardType() > 0) {
                        linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, chatEntity.getGuardType() == NumberUtils.string2int("3") ? R$drawable.fq_guard_year_chat_bg_shape : R$drawable.fq_guard_week_chat_bg_shape));
                    }
                    IconEntity a5 = a(chatEntity, userGradeView);
                    String msgSendName2 = chatEntity.getMsgSendName();
                    int length5 = a5.value.length();
                    int length6 = msgSendName2.length() + length5 + a(chatEntity.getRole(), chatEntity.getMsgType()).length();
                    String str2 = a5.value + msgSendName2 + a(chatEntity.getRole(), chatEntity.getMsgType()) + chatEntity.getMsgText();
                    a5.value = str2;
                    SpannableString spannableString2 = new SpannableString(str2);
                    a(a5, spannableString2, textView);
                    spannableString2.setSpan(new ForegroundColorSpan(a(chatEntity.getMsgType(), chatEntity.getRole())), length5, length6, 33);
                    if (chatEntity.getMsgType() == 1) {
                        try {
                            String giftName = chatEntity.getGiftName();
                            String giftNum = chatEntity.getGiftNum();
                            int length7 = this.mContext.getString(R$string.fq_give_to_anchor).length() + length6;
                            if (TextUtils.equals("1", giftNum)) {
                                i2 = giftName.length() + length7;
                            } else {
                                i2 = giftName.length() + length7 + giftNum.length() + 1;
                            }
                            if (i2 > a5.value.length()) {
                                i2 = a5.value.length();
                            }
                            spannableString2.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color)), length6, length7, 33);
                            spannableString2.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_gift_color)), length7, i2, 33);
                            spannableString2.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color)), i2, a5.value.length(), 33);
                        } catch (Exception unused) {
                            spannableString2.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color)), length6, a5.value.length(), 33);
                        }
                    } else {
                        spannableString2.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, AppUtils.isHouseSuperManager(chatEntity.getRole()) ? R$color.fq_live_msg_red_dark_color : R$color.fq_live_msg_white_color)), length6, a5.value.length(), 33);
                    }
                    if (b(chatEntity.getRole()) && (indexOf = a5.value.indexOf(chatEntity.getMsgText())) >= 2) {
                        spannableString2.setSpan(new ForegroundColorSpan(a(chatEntity.getMsgType(), chatEntity.getRole())), indexOf - 2, indexOf, 33);
                    }
                    textView.setText(spannableString2);
                    break;
                case 2:
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_socket_reconnet_click)));
                    break;
                case 4:
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    if (!AppUtils.isHouseSuperManager(chatEntity.getRole()) || TextUtils.equals(chatEntity.getUid(), chatEntity.getAnchorId())) {
                        textView.setText(Html.fromHtml(this.mContext.getString(chatEntity.isSomeoneBanPost() ? R$string.fq_banned : R$string.fq_banned_cancel, chatEntity.getTargetName(), chatEntity.getMsgSendName())));
                        break;
                    } else {
                        textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_banned_forever, chatEntity.getTargetName(), chatEntity.getMsgSendName())));
                        return;
                    }
                case 5:
                    textView.setText(AppUtils.getLiveSysMsgStr() + chatEntity.getMsgText());
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    break;
                case 6:
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(Html.fromHtml(this.mContext.getString(chatEntity.isSetManager() ? R$string.fq_appoint_house_manage : R$string.fq_cancel_appoint_house_manage, chatEntity.getTargetName())));
                    break;
                case 7:
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(chatEntity.getMsgText());
                    break;
                case 8:
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(this.mContext.getString(R$string.fq_modify_title_tip, chatEntity.getMsgText()));
                    break;
                case 9:
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(Html.fromHtml(this.mContext.getString(AppUtils.isHouseSuperManager(chatEntity.getRole()) ? R$string.fq_warn_content_out_room_forever : R$string.fq_warn_content_out_room, chatEntity.getTargetName(), chatEntity.getMsgSendName())));
                    break;
                case 10:
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(chatEntity.getMsgText());
                    break;
                case 11:
                    String expGrade = chatEntity.getExpGrade();
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_speak_level_tip_for_socket, expGrade)));
                    break;
                case 12:
                    int i3 = AppUtils.isYearGuard(chatEntity.getGuardType()) ? R$drawable.fq_guard_year_bg_shape : R$drawable.fq_guard_mouth_bg_shape;
                    int i4 = AppUtils.isYearGuard(chatEntity.getGuardType()) ? R$color.fq_guard_year_text_bg : R$color.fq_guard_mouth_text_bg;
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, i3));
                    IconEntity a6 = a(chatEntity, userGradeView);
                    String str3 = chatEntity.getMsgSendName() + ConstantUtils.PLACEHOLDER_STR_ONE;
                    String string = this.mContext.getString(R$string.fq_open_guard_tip);
                    int length8 = a6.value.length() + str3.length() + string.length();
                    String str4 = a6.value + str3 + string + chatEntity.getMsgText();
                    a6.value = str4;
                    SpannableString spannableString3 = new SpannableString(str4);
                    a(a6, spannableString3, textView);
                    spannableString3.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, i4)), length8, a6.value.length(), 33);
                    textView.setText(spannableString3);
                    break;
                case 13:
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color));
                    textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_gift_box_broadcast_tips, chatEntity.getMsgSendName(), chatEntity.getTargetName(), chatEntity.getPropNum(), chatEntity.getPropName())));
                    break;
                case 14:
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_gray));
                    IconEntity a7 = a(chatEntity, userGradeView);
                    String msgSendName3 = chatEntity.getMsgSendName();
                    int length9 = a7.value.length();
                    int length10 = msgSendName3.length() + length9;
                    String str5 = a7.value + msgSendName3 + ConstantUtils.PLACEHOLDER_STR_ONE + chatEntity.getMsgText() + str;
                    a7.value = str5;
                    SpannableString spannableString4 = new SpannableString(str5);
                    a(a7, spannableString4, textView);
                    spannableString4.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, c(chatEntity.getNobilityType()))), length9, length10, 33);
                    spannableString4.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color)), length10, a7.value.length(), 33);
                    int d2 = d(chatEntity.getNobilityType());
                    if (d2 != -1) {
                        spannableString4.setSpan(new d(a(ContextCompat.getDrawable(this.mContext, d2))), a7.value.length() - 1, a7.value.length(), 33);
                    }
                    textView.setText(spannableString4);
                    break;
                case 15:
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_gray));
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(this.mContext.getString(R$string.fq_congratulations_exp_grade_update, chatEntity.getMsgSendName(), chatEntity.getExpGrade()));
                    break;
                case 16:
                    String msgText = chatEntity.getMsgText();
                    try {
                        msgText = msgText.substring(0, msgText.indexOf("${")) + "#{" + AppUtils.formatGameDisplayPrice(msgText.substring(msgText.indexOf("${") + 2, msgText.indexOf("}$")), false) + "}#" + msgText.substring(msgText.indexOf("}$") + 2) + str + "<font color='#FF7676'>" + this.mContext.getString(R$string.fq_game_play_btn_tips) + "</font>";
                        if (msgText.contains("#{") && msgText.contains("}#")) {
                            msgText = msgText.replace("#{", "<font color='#FFD349'>").replace("}#", "</font>");
                        }
                    } catch (Exception unused2) {
                    }
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_notice));
                    imageView.setVisibility(0);
                    imageView.setImageResource(R$drawable.fq_ic_live_msg_chess);
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color));
                    textView.setText(Html.fromHtml(msgText));
                    break;
                case 17:
                case 18:
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_notice));
                    imageView.setVisibility(0);
                    if (chatEntity.getMsgType() == 17) {
                        z = true;
                    }
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(chatEntity.getMsgText());
                    if (!z) {
                        str = "   ";
                    }
                    sb3.append(str);
                    String sb4 = sb3.toString();
                    SpannableString spannableString5 = new SpannableString(sb4);
                    int length11 = sb4.length() - 1;
                    int length12 = sb4.length();
                    if (TextUtils.isEmpty(chatEntity.getTargetId())) {
                        imageView.setImageResource(z ? R$drawable.fq_ic_live_msg_nobility : R$drawable.fq_ic_live_msg_attention);
                        spannableString5.setSpan(e(z ? R$drawable.fq_ic_live_msg_yellow_arrow : R$drawable.fq_ic_live_msg_attention_add), length11, length12, 33);
                    } else if (!z) {
                        imageView.setImageResource(R$drawable.fq_ic_live_msg_attention_gray);
                        spannableString5 = new SpannableString(chatEntity.getMsgText());
                    }
                    textView.setText(spannableString5);
                    break;
                case 19:
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_notice));
                    imageView.setVisibility(0);
                    imageView.setImageResource(R$drawable.fq_ic_live_msg_turntable);
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color));
                    textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_msg_luck_notice_tips_1, chatEntity.getMsgSendName(), chatEntity.getPropId(), chatEntity.getPropName(), chatEntity.getPropNum())));
                    break;
                case 20:
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_notice));
                    imageView.setVisibility(0);
                    imageView.setImageResource(R$drawable.fq_ic_live_msg_horn);
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color));
                    textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_msg_nobility_horn, chatEntity.getMsgSendName(), chatEntity.getMsgText(), chatEntity.getTargetName())));
                    break;
                case 21:
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_gray));
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    textView.setText(this.mContext.getString(R$string.fq_msg_sys_broadcast, chatEntity.getMsgText()));
                    break;
                case 22:
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_notice));
                    imageView.setVisibility(0);
                    imageView.setImageResource(R$drawable.fq_ic_live_msg_product_buy);
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_white_color));
                    textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_hj_msg_user_buy, chatEntity.getMsgSendName(), chatEntity.getMsgText())));
                    break;
                case 23:
                    linearLayout.setBackground(ContextCompat.getDrawable(this.mContext, R$drawable.fq_shape_msg_bg_notice));
                    imageView.setVisibility(0);
                    imageView.setImageResource(R$drawable.fq_ic_ly_bluetooth);
                    textView.setTextColor(ContextCompat.getColor(this.mContext, R$color.fq_live_msg_notice_color));
                    if (!TextUtils.equals(chatEntity.getTargetId(), String.valueOf(1))) {
                        if (!TextUtils.equals(chatEntity.getTargetId(), String.valueOf(2))) {
                            if (!TextUtils.equals(chatEntity.getTargetId(), String.valueOf(3))) {
                                if (TextUtils.equals(chatEntity.getTargetId(), String.valueOf(4))) {
                                    textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_ly_free_model_tips, chatEntity.getMsgText())));
                                    break;
                                }
                            } else {
                                textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_ly_bluetooth_connection_msg_tips_3, chatEntity.getMsgSendName(), chatEntity.getMsgText())));
                                break;
                            }
                        } else {
                            textView.setText(chatEntity.getMsgText());
                            break;
                        }
                    } else {
                        textView.setText(Html.fromHtml(this.mContext.getString(R$string.fq_ly_bluetooth_connection_msg_tips, chatEntity.getMsgText())));
                        break;
                    }
                    break;
            }
            baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.b.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatMsgListAdapter.this.a(chatEntity, view);
                }
            });
        }
    }

    public /* synthetic */ void a(ChatEntity chatEntity, View view) {
        a aVar = this.f3467b;
        if (aVar != null) {
            aVar.a(chatEntity);
        }
    }

    public final void a(IconEntity iconEntity, SpannableString spannableString, TextView textView) {
        a(iconEntity, spannableString, "", textView);
    }

    public final void a(IconEntity iconEntity, SpannableString spannableString, String str, TextView textView) {
        List<String> markUrls = iconEntity.getMarkUrls();
        int length = TextUtils.isEmpty(str) ? 0 : str.length();
        for (int i2 = 0; i2 < markUrls.size(); i2++) {
            String str2 = markUrls.get(i2);
            int i3 = (length + 2) - 1;
            char c2 = 65535;
            switch (str2.hashCode()) {
                case -2082608924:
                    if (str2.equals(ConstantUtils.NOBILITY_TYPE_ICON_KEY)) {
                        c2 = 3;
                        break;
                    }
                    break;
                case -1962995782:
                    if (str2.equals(ConstantUtils.EXP_GRADE_ICON_KEY)) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -186628225:
                    if (str2.equals(ConstantUtils.GUARD_TYPE_ICON_KEY)) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 3506294:
                    if (str2.equals(ConstantUtils.ROLE_ICON_KEY)) {
                        c2 = 1;
                        break;
                    }
                    break;
            }
            if (c2 == 0) {
                Drawable drawable = iconEntity.userGradeDrawable;
                if (drawable != null) {
                    spannableString.setSpan(new d(drawable), length, i3, 33);
                }
            } else if (c2 == 1) {
                Drawable drawable2 = iconEntity.roleDrawable;
                if (drawable2 != null) {
                    spannableString.setSpan(new d(drawable2), length, i3, 33);
                }
            } else if (c2 == 2) {
                Drawable drawable3 = iconEntity.guardDrawable;
                if (drawable3 != null) {
                    spannableString.setSpan(new d(drawable3), length, i3, 33);
                }
            } else if (c2 == 3) {
                Drawable drawable4 = iconEntity.nobilityDrawable;
                if (drawable4 != null) {
                    spannableString.setSpan(new d(drawable4), length, i3, 33);
                }
            } else if (textView != null) {
                b bVar = new b(textView);
                bVar.a(str2);
                bVar.a(e.b.a.b.d.a(21.0f));
                spannableString.setSpan(bVar, length, i3, 33);
            }
            length = i3 + 1;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final IconEntity a(ChatEntity chatEntity, UserGradeView userGradeView) {
        char c2;
        List<String> markUrls = chatEntity.getMarkUrls();
        IconEntity iconEntity = new IconEntity();
        iconEntity.urls = new ArrayList();
        if (markUrls != null) {
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < markUrls.size(); i2++) {
                String str = markUrls.get(i2);
                switch (str.hashCode()) {
                    case -2082608924:
                        if (str.equals(ConstantUtils.NOBILITY_TYPE_ICON_KEY)) {
                            c2 = 3;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -1962995782:
                        if (str.equals(ConstantUtils.EXP_GRADE_ICON_KEY)) {
                            c2 = 0;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case -186628225:
                        if (str.equals(ConstantUtils.GUARD_TYPE_ICON_KEY)) {
                            c2 = 2;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 3506294:
                        if (str.equals(ConstantUtils.ROLE_ICON_KEY)) {
                            c2 = 1;
                            break;
                        }
                        c2 = 65535;
                        break;
                    default:
                        c2 = 65535;
                        break;
                }
                if (c2 == 0) {
                    userGradeView.a(chatEntity.getExpGrade(), true);
                    Bitmap a2 = a(userGradeView);
                    if (a2 != null) {
                        iconEntity.userGradeDrawable = a(e.b.a.b.g.a(a2));
                        if (iconEntity.userGradeDrawable != null) {
                            sb.append("  ");
                            iconEntity.urls.add(str);
                        }
                    }
                } else if (c2 != 1) {
                    if (c2 == 2) {
                        int b2 = b(chatEntity.getGuardType());
                        if (b2 != -1) {
                            iconEntity.guardDrawable = a(ContextCompat.getDrawable(this.mContext, b2));
                            if (iconEntity.guardDrawable != null) {
                                sb.append("  ");
                                iconEntity.urls.add(str);
                            }
                        }
                    } else if (c2 != 3) {
                        if (!TextUtils.isEmpty(str)) {
                            iconEntity.urls.add(str);
                            sb.append("  ");
                        }
                    } else if (chatEntity.getMsgType() == 14) {
                        iconEntity.nobilityDrawable = null;
                    } else {
                        int d2 = d(chatEntity.getNobilityType());
                        if (d2 != -1) {
                            iconEntity.nobilityDrawable = a(ContextCompat.getDrawable(this.mContext, d2));
                            if (iconEntity.nobilityDrawable != null) {
                                sb.append("  ");
                                iconEntity.urls.add(str);
                            }
                        }
                    }
                } else if (a(chatEntity.getRole()) != -1) {
                    iconEntity.roleDrawable = a(ContextCompat.getDrawable(this.mContext, a(chatEntity.getRole())));
                    if (iconEntity.roleDrawable != null) {
                        sb.append("  ");
                        iconEntity.urls.add(str);
                    }
                }
            }
            iconEntity.value = sb.toString();
        }
        return iconEntity;
    }

    public final Bitmap a(View view) {
        try {
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            view.buildDrawingCache();
            return Bitmap.createBitmap(view.getDrawingCache());
        } catch (Exception unused) {
            return null;
        }
    }

    public final int a(int i2, String str) {
        if (AppUtils.isAnchor(str)) {
            return ContextCompat.getColor(this.mContext, R$color.fq_live_msg_anchor_color);
        }
        if (AppUtils.isHouseSuperManager(str)) {
            return ContextCompat.getColor(this.mContext, R$color.fq_live_msg_super_color);
        }
        if (AppUtils.isHouseManager(str)) {
            return ContextCompat.getColor(this.mContext, i2 == 1 ? R$color.fq_live_msg_gift_manager_color : R$color.fq_live_msg_manager_color);
        }
        return ContextCompat.getColor(this.mContext, i2 == 1 ? R$color.fq_live_msg_gift_audience_color : R$color.fq_live_msg_audience_color);
    }

    public final String a(String str, int i2) {
        return b(str) ? i2 == 1 ? ConstantUtils.PLACEHOLDER_STR_ONE : " : " : i2 == 1 ? ConstantUtils.PLACEHOLDER_STR_ONE : " : ";
    }

    @DrawableRes
    public final int a(String str) {
        if (AppUtils.isAnchor(str)) {
            boolean z = this.f3466a;
            return R$drawable.fq_ic_live_msg_anchor_big;
        } else if (AppUtils.isHouseManager(str)) {
            boolean z2 = this.f3466a;
            return R$drawable.fq_ic_live_msg_manager_big;
        } else if (!AppUtils.isHouseSuperManager(str)) {
            return -1;
        } else {
            boolean z3 = this.f3466a;
            return R$drawable.fq_ic_live_msg_super_big_2;
        }
    }

    public final Drawable a(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        return drawable;
    }
}
