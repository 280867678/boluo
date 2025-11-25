package com.blmvl.blvl.dialog;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.DialogFragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.SaoTalkAdapter;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.SaoTalkOptionBean;
import com.blmvl.blvl.dialog.CommentEditTextDialog;
import com.comod.baselib.list.BaseListViewAdapter;
import e.c.a.i.d;
import e.c.a.k.n;
import e.f.a.d.f0;
import e.f.a.d.m0;
import java.util.List;
import me.pzyhe.gdlrup.R;

@SuppressLint({"ValidFragment"})
/* loaded from: classes.dex */
public class CommentEditTextDialog extends DialogFragment implements BaseListViewAdapter.a<SaoTalkOptionBean> {

    /* renamed from: b  reason: collision with root package name */
    public b f686b;

    /* renamed from: c  reason: collision with root package name */
    public String f687c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f688d;

    /* renamed from: e  reason: collision with root package name */
    public EditText f689e;

    /* renamed from: f  reason: collision with root package name */
    public View f690f;

    /* renamed from: g  reason: collision with root package name */
    public RecyclerView f691g;

    /* renamed from: h  reason: collision with root package name */
    public ImageView f692h;

    /* renamed from: i  reason: collision with root package name */
    public ImageView f693i;
    public SaoTalkAdapter j;

    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            List parseArray;
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str) && (parseArray = JSON.parseArray(str, SaoTalkOptionBean.class)) != null && !parseArray.isEmpty()) {
                    CommentEditTextDialog.this.j.refreshAddItems(parseArray);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(SaoTalkOptionBean saoTalkOptionBean);

        void a(String str);
    }

    public CommentEditTextDialog(@NonNull Context context, boolean z, String str, b bVar) {
        this.f686b = bVar;
        this.f687c = str;
        this.f688d = z;
    }

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.custom_edittext_bottom_popup, (ViewGroup) getDialog().getWindow().findViewById(16908290), false);
        this.f690f = inflate.findViewById(R.id.contentView);
        this.f689e = (EditText) inflate.findViewById(R.id.et_comment);
        this.f692h = (ImageView) inflate.findViewById(R.id.img_mul);
        this.f693i = (ImageView) inflate.findViewById(R.id.img_send);
        this.f691g = (RecyclerView) inflate.findViewById(R.id.recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f691g.setLayoutManager(linearLayoutManager);
        this.j = new SaoTalkAdapter();
        this.f691g.setAdapter(this.j);
        this.j.setOnItemClickListener(this);
        f0.g gVar = new f0.g(getActivity());
        gVar.a(this.f690f);
        gVar.b(this.f691g);
        gVar.a(this.f689e);
        gVar.a(R.mipmap.ic_keyboard);
        gVar.b(R.mipmap.ic_sao);
        gVar.c(this.f692h);
        gVar.a();
        t();
        setCancelable(true);
        return inflate;
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f688d) {
            EditText editText = this.f689e;
            editText.setHint("回复 " + this.f687c);
        } else if (AppUser.getInstance().getUser().isRealVip()) {
            this.f689e.setHint(n.a((int) R.string.video_add_comment_hint));
        } else {
            this.f689e.setHint(n.a((int) R.string.become_member_to_comment_hint));
        }
        this.f693i.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommentEditTextDialog.this.a(view);
            }
        });
        r();
    }

    public String q() {
        return this.f689e.getText().toString();
    }

    public final void r() {
        d.p(new a());
    }

    public final void t() {
        Window window = getDialog().getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        window.setBackgroundDrawable(new ColorDrawable(0));
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 80;
        window.setSoftInputMode(16);
        window.setAttributes(attributes);
    }

    public /* synthetic */ void a(View view) {
        if (TextUtils.isEmpty(q())) {
            m0.c(getContext(), getString(R.string.str_comment_content_empty_hint));
            return;
        }
        b bVar = this.f686b;
        if (bVar != null) {
            bVar.a(q());
        }
        dismiss();
    }

    public void a(View view, SaoTalkOptionBean saoTalkOptionBean, int i2) {
        try {
            if (!(this.f686b == null || saoTalkOptionBean == null)) {
                this.f686b.a(saoTalkOptionBean);
            }
            dismiss();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
