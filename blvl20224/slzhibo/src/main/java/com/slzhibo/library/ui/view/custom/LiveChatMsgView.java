package com.slzhibo.library.ui.view.custom;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.ChatEntity;
import com.slzhibo.library.ui.adapter.ChatMsgListAdapter;
import com.slzhibo.library.ui.view.custom.LiveChatMsgView;
import com.slzhibo.library.ui.view.divider.RVDividerListMsg;
import com.slzhibo.library.ui.view.widget.ScrollTextView;
import com.slzhibo.library.ui.view.widget.ScrollTextViewForGrade;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.b.a.b.n;
import e.b.a.b.o;
import f.a.a0.h;
import f.a.m;
import f.a.r;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class LiveChatMsgView extends LinearLayout {

    /* renamed from: b  reason: collision with root package name */
    public Context f3834b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f3835c;

    /* renamed from: d  reason: collision with root package name */
    public RelativeLayout f3836d;

    /* renamed from: e  reason: collision with root package name */
    public RecyclerView f3837e;

    /* renamed from: f  reason: collision with root package name */
    public TextView f3838f;

    /* renamed from: g  reason: collision with root package name */
    public ScrollTextViewForGrade f3839g;

    /* renamed from: h  reason: collision with root package name */
    public ScrollTextView f3840h;

    /* renamed from: i  reason: collision with root package name */
    public ChatMsgListAdapter f3841i;
    public String j;
    public f.a.y.b k;

    /* loaded from: classes2.dex */
    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
            super.onScrolled(recyclerView, i2, i3);
            if (!recyclerView.canScrollVertically(1)) {
                LiveChatMsgView.this.f3838f.setVisibility(4);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b extends SimpleRxObserver<Boolean> {
        public b() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            LiveChatMsgView.this.f3841i.notifyDataSetChanged();
        }
    }

    /* loaded from: classes2.dex */
    public class c extends SimpleRxObserver<Boolean> {
        public c() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            LiveChatMsgView.this.f3841i.notifyDataSetChanged();
        }
    }

    /* loaded from: classes2.dex */
    public class d extends SimpleRxObserver<Boolean> {
        public d() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            LiveChatMsgView.this.f3841i.notifyDataSetChanged();
        }
    }

    /* loaded from: classes2.dex */
    public class e extends SimpleRxObserver<Boolean> {
        public e() {
        }

        /* renamed from: a */
        public void accept(Boolean bool) {
            LiveChatMsgView.this.f3841i.notifyDataSetChanged();
        }
    }

    public LiveChatMsgView(Context context) {
        super(context);
        a(context);
    }

    public final void c() {
        this.f3841i = new ChatMsgListAdapter(R$layout.fq_recycle_item_chat_list);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f3834b);
        linearLayoutManager.setAutoMeasureEnabled(false);
        linearLayoutManager.setOrientation(1);
        this.f3837e.setLayoutManager(linearLayoutManager);
        this.f3837e.setHasFixedSize(true);
        this.f3837e.addItemDecoration(new RVDividerListMsg(this.f3834b, 17170445));
        this.f3837e.setAdapter(this.f3841i);
        this.f3841i.bindToRecyclerView(this.f3837e);
    }

    public void d() {
        a();
        f.a.y.b bVar = this.k;
        if (bVar != null && !bVar.isDisposed()) {
            this.k.dispose();
            this.k = null;
        }
    }

    public String getLiveTitle() {
        return this.j;
    }

    public void setChatMsgBigSize(boolean z) {
        this.f3841i.a(z);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f3837e.getLayoutParams();
        layoutParams.height = z ? n.b() / 2 : o.a(180.0f);
        this.f3837e.setLayoutParams(layoutParams);
        if (!z) {
            this.f3837e.scrollToPosition(this.f3841i.getItemCount() - 1);
        }
        float f2 = 18.0f;
        this.f3839g.a(z ? 18.0f : 12.0f);
        ScrollTextView scrollTextView = this.f3840h;
        if (!z) {
            f2 = 12.0f;
        }
        scrollTextView.a(f2);
    }

    public void setLiveTitle(String str) {
        this.j = str;
        this.f3835c.setText(this.f3834b.getString(R$string.fq_text_live_title, str));
        this.f3836d.setVisibility(0);
        this.k = m.e(10L, TimeUnit.SECONDS).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).b(new f.a.a0.e() { // from class: e.t.a.h.f.a.w
            @Override // f.a.a0.e
            public final void accept(Object obj) {
                LiveChatMsgView.this.a((Long) obj);
            }
        });
    }

    public void setOnChatMsgItemClickListener(ChatMsgListAdapter.a aVar) {
        this.f3841i.setOnItemClickListener(aVar);
    }

    public void setUserGradeInfo(String str, String str2) {
        this.f3839g.setText(str);
        this.f3840h.setText(str2 + ConstantUtils.PLACEHOLDER_STR_ONE + getResources().getString(R$string.fq_live_join_notify_nobility));
    }

    public final void a(Context context) {
        setOrientation(1);
        LinearLayout.inflate(context, R$layout.fq_layout_chat_msg_view, this);
        this.f3834b = context;
        this.f3836d = (RelativeLayout) findViewById(R$id.rl_live_title_bg);
        this.f3835c = (TextView) findViewById(R$id.tv_live_title);
        this.f3837e = (RecyclerView) findViewById(R$id.rv_chat_msg);
        this.f3838f = (TextView) findViewById(R$id.tv_unread_msg);
        this.f3839g = (ScrollTextViewForGrade) findViewById(R$id.tv_user_grade);
        this.f3840h = (ScrollTextView) findViewById(R$id.tv_user_name);
        c();
        b();
    }

    public final void b() {
        this.f3837e.addOnScrollListener(new a());
        this.f3838f.setOnClickListener(new OnClickListener() { // from class: e.t.a.h.f.a.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveChatMsgView.this.a(view);
            }
        });
    }

    public LiveChatMsgView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public void b(final String str, final int i2) {
        m.a(this.f3841i.getData()).c(new h() { // from class: e.t.a.h.f.a.x
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return LiveChatMsgView.b(str, i2, (List) obj);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new c());
    }

    public static /* synthetic */ Boolean b(String str, int i2, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ChatEntity chatEntity = (ChatEntity) it.next();
            if (TextUtils.equals(chatEntity.getUid(), str)) {
                chatEntity.setNobilityType(i2);
            }
        }
        return true;
    }

    public /* synthetic */ void a(View view) {
        this.f3838f.setVisibility(4);
        this.f3837e.scrollToPosition(this.f3841i.getItemCount() - 1);
    }

    public void a(ChatEntity chatEntity) {
        this.f3841i.a(chatEntity);
        if (this.f3838f.getVisibility() != 0 && this.f3837e.canScrollVertically(1)) {
            this.f3838f.setVisibility(0);
        }
    }

    public void a(List<ChatEntity> list) {
        this.f3841i.a(list);
        if (this.f3838f.getVisibility() != 0 && this.f3837e.canScrollVertically(1)) {
            this.f3838f.setVisibility(0);
        }
    }

    public void a() {
        ChatMsgListAdapter chatMsgListAdapter = this.f3841i;
        if (chatMsgListAdapter != null && chatMsgListAdapter.getData() != null) {
            this.f3841i.getData().clear();
            this.f3841i.notifyDataSetChanged();
        }
    }

    public void a(final String str, final int i2) {
        m.a(this.f3841i.getData()).c(new h() { // from class: e.t.a.h.f.a.y
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return LiveChatMsgView.a(str, i2, (List) obj);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new b());
    }

    public static /* synthetic */ Boolean a(String str, int i2, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ChatEntity chatEntity = (ChatEntity) it.next();
            if (TextUtils.equals(chatEntity.getUid(), str)) {
                chatEntity.setGuardType(i2);
            }
        }
        return true;
    }

    public void a(final String str, final String str2) {
        m.a(this.f3841i.getData()).c(new h() { // from class: e.t.a.h.f.a.t
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return LiveChatMsgView.a(str, str2, (List) obj);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new d());
    }

    public static /* synthetic */ Boolean a(String str, String str2, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ChatEntity chatEntity = (ChatEntity) it.next();
            if (TextUtils.equals(chatEntity.getUid(), str)) {
                chatEntity.setRole(str2);
            }
        }
        return true;
    }

    public void a(final boolean z) {
        m.a(this.f3841i.getData()).c(new h() { // from class: e.t.a.h.f.a.v
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return LiveChatMsgView.this.a(z, (List) obj);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new e());
    }

    public /* synthetic */ Boolean a(boolean z, List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ChatEntity chatEntity = (ChatEntity) it.next();
            if (TextUtils.equals(chatEntity.getUid(), UserInfoManager.getInstance().getUserId()) && chatEntity.getMsgType() == 18 && z) {
                chatEntity.setUid(UserInfoManager.getInstance().getUserId());
                chatEntity.setTargetId(UserInfoManager.getInstance().getUserId());
                chatEntity.setMsgText(this.f3834b.getString(R$string.fq_home_btn_attention_yes));
                chatEntity.setMsgType(18);
            }
        }
        return true;
    }

    public /* synthetic */ void a(Long l) throws Exception {
        this.f3836d.setVisibility(4);
    }
}
