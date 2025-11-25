package com.slzhibo.library.utils.router;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.alibaba.fastjson.asm.Label;
import e.b.a.b.s;
import java.net.URI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public class Router {
    public static final Router _router = new Router();
    public Context _context;
    public e.t.a.i.n0.a iInterceptor;
    public final Map<String, d> _routes = new HashMap();
    public String _rootUrl = null;
    public final Map<String, e> _cachedRoutes = new HashMap();

    /* loaded from: classes2.dex */
    public static class ContextNotProvided extends RuntimeException {
        public static final long serialVersionUID = -1381427067387547157L;

        public ContextNotProvided(String str) {
            super(str);
        }
    }

    /* loaded from: classes2.dex */
    public static class RouteNotFoundException extends RuntimeException {
        public static final long serialVersionUID = -2278644339983544651L;

        public RouteNotFoundException(String str) {
            super(str);
        }
    }

    /* loaded from: classes2.dex */
    public class a implements e.t.a.i.n0.b.a {
        public a(Router router, Context context) {
        }
    }

    /* loaded from: classes2.dex */
    public class b {
        public b(Router router, Map<String, String> map, Bundle bundle, Context context) {
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class c {
        public abstract void a(b bVar);
    }

    /* loaded from: classes2.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public Class<? extends Activity> f5884a;

        /* renamed from: b  reason: collision with root package name */
        public c f5885b;

        /* renamed from: c  reason: collision with root package name */
        public Map<String, String> f5886c;

        public void a(Class<? extends Activity> cls) {
            this.f5884a = cls;
        }

        public Map<String, String> b() {
            return this.f5886c;
        }

        public Class<? extends Activity> c() {
            return this.f5884a;
        }

        public String toString() {
            return "RouterOptions{_klass=" + this.f5884a + ", _callback=" + this.f5885b + ", _defaultParams=" + this.f5886c + '}';
        }

        public c a() {
            return this.f5885b;
        }

        public void a(c cVar) {
            this.f5885b = cVar;
        }
    }

    /* loaded from: classes2.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public d f5887a;

        /* renamed from: b  reason: collision with root package name */
        public Map<String, String> f5888b;

        public e() {
        }

        public String toString() {
            return "RouterParams{routerOptions=" + this.f5887a + ", openParams=" + this.f5888b + '}';
        }

        public /* synthetic */ e(a aVar) {
            this();
        }
    }

    public Router() {
    }

    private void addFlagsToIntent(Intent intent, Context context) {
        if (context == this._context) {
            intent.addFlags(Label.FORWARD_REFERENCE_TYPE_SHORT);
        }
    }

    private String cleanUrl(String str) {
        return str.startsWith("/") ? str.substring(1, str.length()) : str;
    }

    private e paramsForUrl(String str) {
        e eVar;
        Map<String, String> urlToParamsMap;
        String cleanUrl = cleanUrl(str);
        String substring = URI.create("http://tempuri.org/" + cleanUrl).getPath().substring(1);
        if (this._cachedRoutes.get(cleanUrl) != null) {
            return this._cachedRoutes.get(cleanUrl);
        }
        String[] split = substring.split("/");
        for (String str2 : split) {
        }
        Iterator<Map.Entry<String, d>> it = this._routes.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                eVar = null;
                break;
            }
            Map.Entry<String, d> next = it.next();
            String cleanUrl2 = cleanUrl(next.getKey());
            d value = next.getValue();
            String[] split2 = cleanUrl2.split("/");
            for (String str3 : split2) {
            }
            if (split2.length == split.length && (urlToParamsMap = urlToParamsMap(split, split2)) != null) {
                eVar = new e(null);
                eVar.f5888b = urlToParamsMap;
                eVar.f5887a = value;
                break;
            }
        }
        if (eVar == null) {
            s.a("No route found for url " + str);
            return null;
        }
        this._cachedRoutes.put(cleanUrl, eVar);
        return eVar;
    }

    public static Router sharedRouter() {
        return _router;
    }

    private Map<String, String> urlToParamsMap(String[] strArr, String[] strArr2) {
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < strArr2.length; i2++) {
            String str = strArr2[i2];
            String str2 = strArr[i2];
            if (str.charAt(0) == ':') {
                hashMap.put(str.substring(1, str.length()), str2);
            } else if (!str.equals(str2)) {
                return null;
            }
        }
        return hashMap;
    }

    public Context getContext() {
        return this._context;
    }

    public e.t.a.i.n0.a getInterceptor() {
        return this.iInterceptor;
    }

    public String getRootUrl() {
        return this._rootUrl;
    }

    public Intent intentFor(String str) {
        return intentFor(paramsForUrl(str));
    }

    public boolean isCallbackUrl(String str) {
        e paramsForUrl = paramsForUrl(str);
        return (paramsForUrl == null || paramsForUrl.f5887a.a() == null) ? false : true;
    }

    public void map(String str, c cVar) {
        d dVar = new d();
        dVar.a(cVar);
        map(str, null, dVar);
    }

    public void open(String str) {
        open(str, this._context);
    }

    public void openExternal(String str) {
        openExternal(str, this._context);
    }

    public void setContext(Context context) {
        this._context = context;
    }

    public void setInterceptor(e.t.a.i.n0.a aVar) {
        this.iInterceptor = aVar;
    }

    public void setRootUrl(String str) {
        this._rootUrl = str;
    }

    public void open(String str, Bundle bundle) {
        open(str, bundle, this._context);
    }

    public void openExternal(String str, Context context) {
        openExternal(str, null, context);
    }

    private Intent intentFor(e eVar) {
        if (eVar == null) {
            return null;
        }
        d dVar = eVar.f5887a;
        Intent intent = new Intent();
        if (dVar.b() != null) {
            for (Map.Entry<String, String> entry : dVar.b().entrySet()) {
                intent.putExtra(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry<String, String> entry2 : eVar.f5888b.entrySet()) {
            intent.putExtra(entry2.getKey(), entry2.getValue());
        }
        return intent;
    }

    public void open(String str, Context context) {
        open(str, null, context);
    }

    public void openExternal(String str, Bundle bundle) {
        openExternal(str, bundle, this._context);
    }

    public void map(String str, Class<? extends Activity> cls) {
        map(str, cls, null);
    }

    public void open(String str, Bundle bundle, Context context) {
        if (context != null) {
            e paramsForUrl = paramsForUrl(str);
            if (paramsForUrl != null) {
                d dVar = paramsForUrl.f5887a;
                if (dVar.a() != null) {
                    dVar.a().a(new b(this, paramsForUrl.f5888b, bundle, context));
                    return;
                }
                Intent intentFor = intentFor(context, paramsForUrl);
                if (intentFor != null) {
                    if (bundle != null) {
                        intentFor.putExtras(bundle);
                    }
                    e.t.a.i.n0.a aVar = this.iInterceptor;
                    if (aVar != null) {
                        aVar.a(str, intentFor, context, new a(this, context));
                    } else {
                        context.startActivity(intentFor);
                    }
                }
            }
        } else {
            throw new ContextNotProvided("You need to supply a context for Router " + toString());
        }
    }

    public void openExternal(String str, Bundle bundle, Context context) {
        if (context != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            addFlagsToIntent(intent, context);
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            context.startActivity(intent);
            return;
        }
        throw new ContextNotProvided("You need to supply a context for Router " + toString());
    }

    public Router(Context context) {
        setContext(context);
    }

    public void map(String str, Class<? extends Activity> cls, d dVar) {
        if (dVar == null) {
            dVar = new d();
        }
        dVar.a(cls);
        this._routes.put(str, dVar);
        Log.i("meme", "_routes = " + this._routes);
    }

    public Intent intentFor(Context context, String str) {
        return intentFor(context, paramsForUrl(str));
    }

    private Intent intentFor(Context context, e eVar) {
        if (eVar == null) {
            return null;
        }
        d dVar = eVar.f5887a;
        if (dVar.a() != null) {
            return null;
        }
        Intent intentFor = intentFor(eVar);
        intentFor.setClass(context, dVar.c());
        addFlagsToIntent(intentFor, context);
        return intentFor;
    }
}
