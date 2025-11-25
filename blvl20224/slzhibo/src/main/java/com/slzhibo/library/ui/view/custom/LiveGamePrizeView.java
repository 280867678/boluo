package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.model.SocketMessageEvent;
import com.slzhibo.library.utils.CacheUtils;

/* loaded from: classes2.dex */
public class LiveGamePrizeView extends RelativeLayout {

    /* renamed from: b  reason: collision with root package name */
    public TextView f3855b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f3856c;

    public LiveGamePrizeView(Context context) {
        this(context, null);
    }

    public final void a(Context context) {
        RelativeLayout.inflate(context, R$layout.fq_layout_live_game_open_prize_view, this);
        this.f3855b = (TextView) findViewById(R$id.tv_game_title);
        this.f3856c = (TextView) findViewById(R$id.tv_game_content);
    }

    public LiveGamePrizeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public void a(SocketMessageEvent.ResultData resultData) {
        String string = getContext().getString(R$string.fq_game_open_prize_result);
        ComponentsEntity localCacheComponentsByGameId = CacheUtils.getLocalCacheComponentsByGameId(resultData.gameId);
        if (localCacheComponentsByGameId != null) {
            string = localCacheComponentsByGameId.name;
        }
        TextView textView = this.f3855b;
        if (TextUtils.isEmpty(string)) {
            string = getContext().getString(R$string.fq_game_open_prize_result);
        }
        textView.setText(string);
        this.f3856c.setText(resultData.content);
    }
}
