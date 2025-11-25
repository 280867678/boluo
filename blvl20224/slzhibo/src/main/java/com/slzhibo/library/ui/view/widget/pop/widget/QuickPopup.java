package com.slzhibo.library.ui.view.widget.pop.widget;

import android.animation.Animator;
import android.app.Dialog;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.util.Pair;
import android.view.View;
import android.view.animation.Animation;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BaseLazyPopupWindow;
import e.t.a.h.f.k.y.a.k;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class QuickPopup extends BaseLazyPopupWindow {
    public k n;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Pair f5513b;

        public a(Pair pair) {
            this.f5513b = pair;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Object obj = this.f5513b.first;
            if (obj != null) {
                if (obj instanceof e.t.a.h.f.k.y.d.a) {
                    ((e.t.a.h.f.k.y.d.a) obj).f13819b = QuickPopup.this;
                }
                ((View.OnClickListener) this.f5513b.first).onClick(view);
            }
            QuickPopup.this.a();
        }
    }

    public QuickPopup(Fragment fragment, int i2, int i3, k kVar) {
        super(fragment, i2, i3);
        this.n = kVar;
        if (this.n == null) {
            throw new NullPointerException("QuickPopupConfig must be not null!");
        }
    }

    public <C extends k> void a(C c2) {
        boolean z = false;
        if (c2.w() != null) {
            a(c2.w());
        } else {
            a((c2.f13778g & 16384) != 0, c2.s());
        }
        j((c2.f13778g & 128) != 0);
        s();
        l(c2.q());
        m(c2.r());
        f(c2.k());
        g(c2.l());
        e((c2.f13778g & 16) != 0);
        f((c2.f13778g & 1) != 0);
        g((c2.f13778g & 2) != 0);
        d((c2.f13778g & 4) != 0);
        q(c2.g());
        b((c2.f13778g & 2048) != 0);
        c(c2.a());
        c((c2.f13778g & 256) != 0);
        i((c2.f13778g & 8) != 0);
        if ((c2.f13778g & 32) != 0) {
            z = true;
        }
        h(z);
        o(c2.v());
        n(c2.u());
        b(c2.f());
        a(c2.b());
        b(c2.i());
        k(c2.p());
        i(c2.n());
        j(c2.o());
        h(c2.m());
        a(c2.t());
        a(c2.h());
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public void c(View view) {
        super.c(view);
        a((QuickPopup) this.n);
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public View j() {
        if (t()) {
            return null;
        }
        return a(this.n.c());
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public Animation k() {
        if (t()) {
            return null;
        }
        return this.n.d();
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public Animator l() {
        if (t()) {
            return null;
        }
        return this.n.e();
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public Animation m() {
        if (t()) {
            return null;
        }
        return this.n.x();
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public Animator n() {
        if (t()) {
            return null;
        }
        return this.n.y();
    }

    @Override // com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow
    public void onDestroy() {
        k kVar = this.n;
        if (kVar != null) {
            kVar.a(true);
        }
        this.n = null;
        super.onDestroy();
    }

    public final void s() {
        HashMap<Integer, Pair<View.OnClickListener, Boolean>> j = this.n.j();
        if (!(j == null || j.isEmpty())) {
            for (Map.Entry<Integer, Pair<View.OnClickListener, Boolean>> entry : j.entrySet()) {
                int intValue = entry.getKey().intValue();
                Pair<View.OnClickListener, Boolean> value = entry.getValue();
                View b2 = b(intValue);
                if (b2 != null) {
                    if (((Boolean) value.second).booleanValue()) {
                        b2.setOnClickListener(new a(value));
                    } else {
                        b2.setOnClickListener((View.OnClickListener) value.first);
                    }
                }
            }
        }
    }

    public boolean t() {
        k kVar = this.n;
        return kVar == null || kVar.z();
    }

    public QuickPopup(Dialog dialog, int i2, int i3, k kVar) {
        super(dialog, i2, i3);
        this.n = kVar;
        if (this.n == null) {
            throw new NullPointerException("QuickPopupConfig must be not null!");
        }
    }

    public QuickPopup(Context context, int i2, int i3, k kVar) {
        super(context, i2, i3);
        this.n = kVar;
        if (this.n == null) {
            throw new NullPointerException("QuickPopupConfig must be not null!");
        }
    }
}
