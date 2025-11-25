package com.slzhibo.library.ui.adapter;

import android.support.v4.content.ContextCompat;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class SearchKeywordAdapter extends BaseQuickAdapter<LabelEntity, BaseViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public String f3504a;

    public SearchKeywordAdapter(int i2) {
        super(i2);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, LabelEntity labelEntity) {
        baseViewHolder.setText(R$id.tv_keyword, a(a(), labelEntity.keyword, false));
    }

    public final String a() {
        return this.f3504a;
    }

    public final SpannableString a(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str2)) {
            return new SpannableString(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        if (z) {
            str2 = "ID：" + str2;
        }
        SpannableString spannableString = new SpannableString(str2);
        if (TextUtils.isEmpty(str)) {
            return spannableString;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            Matcher matcher = Pattern.compile(String.valueOf(str.charAt(i2)), 2).matcher(spannableString);
            while (matcher.find()) {
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this.mContext, R$color.fq_colorPrimary)), matcher.start(), matcher.end(), 33);
            }
        }
        return spannableString;
    }
}
