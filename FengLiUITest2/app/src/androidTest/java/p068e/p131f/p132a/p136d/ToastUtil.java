package p068e.p131f.p132a.p136d;



import android.content.Context;
import android.text.TextUtils;
import com.blmvl.blvl.comd.BaseAppContext;
import p068e.p131f.p132a.p137e.CustomToast;

/* renamed from: e.f.a.d.m0 */
public class ToastUtil {
    /* renamed from: a */
    public static void m15754a(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m15755b(BaseAppContext.m2071a(), charSequence);
        }
    }

    /* renamed from: b */
    public static void m15755b(Context context, CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        CustomToast.makeText(context, charSequence, 0).show();
    }

    /* renamed from: c */
    public static void m15756c(Context context, CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m15755b(context, charSequence);
        }
    }

    /* renamed from: a */
    public static void m15752a(Context context, int i) {
        m15756c(context, context.getResources().getString(i));
    }

    /* renamed from: a */
    public static void m15753a(Context context, CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        CustomToast.m15795a(context, charSequence, 0).show();
    }
}
