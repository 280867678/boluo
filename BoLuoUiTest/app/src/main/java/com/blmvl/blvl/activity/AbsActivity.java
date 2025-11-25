package com.blmvl.blvl.activity;



import android.annotation.SuppressLint;
import android.os.Bundle;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.blmvl.blvl.AppContext;
import com.blmvl.blvl.R;
import com.gyf.immersionbar.ImmersionBar;




public abstract class AbsActivity extends AppCompatActivity {
    /* renamed from: B */
    @SuppressLint("Range")
    public void mo11472B() {
        ImmersionBar b = ImmersionBar.with(this);
        b.getBarParams();
        b.autoNavigationBarDarkModeEnable(true, R.color.white);
        b.autoDarkModeEnable(true, 0.2f);
        b.barColor(R.color.white);
        b.init();
    }

    /* renamed from: C */
    public void mo11473C() {
        try {
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout_title);
            if (linearLayout != null) {
                linearLayout.setBackgroundColor(getResources().getColor(R.color.transparent));
                linearLayout.setFitsSystemWindows(true);
                View findViewById = findViewById(R.id.line);
                if (findViewById != null) {
                    findViewById.setVisibility(View.GONE);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public void mo11474a(int i, boolean z, boolean z2) {
        try {
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout_title);
            if (linearLayout != null) {
                linearLayout.setBackgroundColor(getResources().getColor(i));
                linearLayout.setFitsSystemWindows(z);
                View findViewById = findViewById(R.id.line);
                if (findViewById == null) {
                    return;
                }
                if (z2) {
                    findViewById.setVisibility(View.VISIBLE);
                } else {
                    findViewById.setVisibility(View.GONE);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public abstract void mo11475a(Bundle bundle);

    public void backClick(View view) {
        try {
            if (view.getId() == R.id.img_back) {
                onBackPressed();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public void mo11477c(String str) {
        try {
            TextView textView = (TextView) findViewById(R.id.tv_sub_title);
            if (textView == null) {
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                textView.setVisibility(View.VISIBLE);
                textView.setText(str);
                return;
            }
            textView.setVisibility(View.GONE);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: d */
    public void mo11478d(String str) {
        try {
            TextView textView = (TextView) findViewById(R.id.tv_title);
            if (textView != null) {
                textView.setText(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: i */
    public void mo11479i(int i) {
        try {
            ImageView imageView = (ImageView) findViewById(R.id.img_back);
            if (imageView != null) {
                imageView.setImageResource(i);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: j */
    public void mo11480j(int i) {
        try {
            TextView textView = (TextView) findViewById(R.id.tv_sub_title);
            if (textView != null) {
                textView.setTextColor(getResources().getColor(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: k */
    public void mo11481k(int i) {
        try {
            TextView textView = (TextView) findViewById(R.id.tv_title);
            if (textView != null) {
                textView.setTextColor(getResources().getColor(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.ComponentActivity, android.support.p001v4.app.FragmentActivity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        try {
            mo11472B();
            AppContext.m327a().mo11462a(this);
            setContentView(mo11483z());
            mo11475a(bundle);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        try {
            AppContext.m327a().mo11465b(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void subTitleClick(View view) {
    }

    /* renamed from: z */
    public abstract int mo11483z();
}
