package p000;

import android.webkit.ValueCallback;
import android.webkit.WebView;

/* JADX INFO: renamed from: eo */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0176eo implements ValueCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f8051a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0250go f8052b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f8053c;

    public /* synthetic */ C0176eo(C0250go c0250go, Object obj, byte b) {
        this.f8051a = b;
        this.f8052b = c0250go;
        this.f8053c = obj;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        u54 u54Var;
        Integer numM1590f;
        byte b = this.f8051a;
        Object obj2 = this.f8053c;
        C0250go c0250go = this.f8052b;
        switch (b) {
            case 0:
                RunnableC0172ek runnableC0172ek = (RunnableC0172ek) obj2;
                c0250go.f11543k.removeCallbacks(runnableC0172ek);
                runnableC0172ek.run();
                break;
            default:
                WebView webView = (WebView) obj2;
                String str = (String) obj;
                c0250go.f11556x = false;
                if (!c0250go.f11545m && c0250go.f11544l == webView && str != null) {
                    oy2 oy2Var = c0250go.f11553u;
                    oy2Var.getClass();
                    if (!oy2Var.f26484b && !oy2Var.f26483a) {
                        try {
                            d44 d44Var = e44.f7100d;
                            b54 b54VarM2765e = d44Var.m2765e(str);
                            if ((b54VarM2765e instanceof y54) && ((y54) b54VarM2765e).mo7800c()) {
                                b54VarM2765e = d44Var.m2765e(((y54) b54VarM2765e).mo7799a());
                            }
                            u54Var = b54VarM2765e instanceof u54 ? (u54) b54VarM2765e : null;
                            break;
                        } catch (IllegalArgumentException unused) {
                        }
                        if (u54Var != null) {
                            Object obj3 = u54Var.get("renderedFrames");
                            y54 y54Var = obj3 instanceof y54 ? (y54) obj3 : null;
                            if ((oy2.m8235a(u54Var, "posterReady") || (oy2.m8235a(u54Var, "webgl") && ((y54Var == null || (numM1590f = c54.m1590f(y54Var)) == null) ? 0 : numM1590f.intValue()) > 0 && oy2.m8235a(u54Var, "settled"))) && !oy2Var.f26484b && !oy2Var.f26483a) {
                                oy2Var.f26483a = true;
                                c0250go.f11543k.removeCallbacks(c0250go.f11557y);
                                c0250go.f11555w = false;
                                c0250go.f11542j.mo240b();
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
