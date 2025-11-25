package com.slzhibo.library.ui.view.widget.matisse.internal.ui;

import android.os.Bundle;
import android.support.annotation.Nullable;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import e.t.a.h.f.k.w.e.a.c;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class SelectedPreviewActivity extends BasePreviewActivity {
    @Override // com.slzhibo.library.ui.view.widget.matisse.internal.ui.BasePreviewActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!c.g().q) {
            setResult(0);
            finish();
            return;
        }
        ArrayList parcelableArrayList = getIntent().getBundleExtra("extra_default_bundle").getParcelableArrayList("state_selection");
        this.f5366e.a(parcelableArrayList);
        this.f5366e.notifyDataSetChanged();
        if (this.f5364c.f13643f) {
            this.f5367f.setCheckedNum(1);
        } else {
            this.f5367f.setChecked(true);
        }
        this.j = 0;
        b((Item) parcelableArrayList.get(0));
    }
}
