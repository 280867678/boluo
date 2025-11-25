package p068e.p131f.p132a.p137e;



import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.example.blvl.R;

import p068e.p131f.p132a.p136d.DpUtil;

/* renamed from: e.f.a.e.a */
public class CustomToast extends Toast {
    public CustomToast(Context context, CharSequence charSequence, int i, int i2, int i3, int i4) {
        super(context);
        mo35174a(context, charSequence, i, i2, i3, i4);
    }

    public static Toast makeText(Context context, CharSequence charSequence, int i) {
        return new CustomToast(context, charSequence, i, 80, 0, DpUtil.m15757a(context, 50));
    }

    /* renamed from: a */
    public final void mo35174a(Context context, CharSequence charSequence, int i, int i2, int i3, int i4) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.custom_toast, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.tv_content)).setText(charSequence);
        setDuration(i);
        setGravity(i2, i3, i4);
        setView(inflate);
    }

    /* renamed from: a */
    public static Toast m15795a(Context context, CharSequence charSequence, int i) {
        return new CustomToast(context, charSequence, i, 17, 0, 0);
    }
}
