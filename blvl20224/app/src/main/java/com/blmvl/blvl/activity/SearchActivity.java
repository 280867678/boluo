package com.blmvl.blvl.activity;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.blmvl.blvl.activity.SearchActivity;
import com.blmvl.blvl.event.SearchKeyWordEvent;
import com.blmvl.blvl.fragment.SearchNormalFragment;
import com.blmvl.blvl.fragment.SearchResultFragment;
import com.slzhibo.library.utils.ConstantUtils;
import e.c.a.i.d;
import e.c.a.k.b0;
import e.c.a.k.v;
import e.f.a.d.m0;
import e.f.a.d.r;
import e.f.a.d.s;
import h.a.a.c;
import h.a.a.l;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes.dex */
public class SearchActivity extends AbsActivity {

    /* renamed from: b  reason: collision with root package name */
    public TextView f455b;

    /* renamed from: c  reason: collision with root package name */
    public EditText f456c;

    /* loaded from: classes.dex */
    public class a implements TextWatcher {
        public a(SearchActivity searchActivity) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            d.b(ConstantUtils.ROUTER_TYPE_SEARCH);
        }
    }

    public static void a(Context context) {
        s.a(context, SearchActivity.class);
    }

    public final void G() {
        this.f456c.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: e.c.a.c.x0
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                return SearchActivity.this.a(textView, i2, keyEvent);
            }
        });
        this.f456c.addTextChangedListener(new a(this));
    }

    public final void N() {
        this.f455b = (TextView) findViewById(R.id.btn_back);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.container);
        this.f455b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.y0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchActivity.this.a(view);
            }
        });
        this.f456c = (EditText) findViewById(R.id.et_key_word);
        this.f456c.requestFocus();
    }

    public final void Q() {
        String trim = this.f456c.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            m0.c(this, getString(R.string.key_word_empty_hint));
            return;
        }
        r.a(this, this.f456c);
        h(trim);
    }

    public final void h(String str) {
        b0.D().h(str);
        a(SearchResultFragment.a(str));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        d.b(ConstantUtils.ROUTER_TYPE_SEARCH);
        c.d().d(this);
    }

    @l(threadMode = ThreadMode.MAIN)
    public void onSearchKeyWordEvent(SearchKeyWordEvent searchKeyWordEvent) {
        if (searchKeyWordEvent != null) {
            try {
                if (!TextUtils.isEmpty(searchKeyWordEvent.getKeyword())) {
                    String keyword = searchKeyWordEvent.getKeyword();
                    this.f456c.setText(keyword);
                    this.f456c.setSelection(keyword.length());
                    h(keyword);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public int z() {
        return R.layout.activity_search;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    public void a(Bundle bundle) {
        c.d().c(this);
        N();
        a(SearchNormalFragment.newInstance());
        G();
        v.a("BL_SEARCH_PAGE");
    }

    public /* synthetic */ boolean a(TextView textView, int i2, KeyEvent keyEvent) {
        if (i2 != 3) {
            return false;
        }
        d.b(ConstantUtils.ROUTER_TYPE_SEARCH);
        Q();
        return true;
    }

    public final void a(Fragment fragment) {
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        beginTransaction.replace(R.id.container, fragment);
        beginTransaction.commitAllowingStateLoss();
    }

    public /* synthetic */ void a(View view) {
        finish();
    }
}
