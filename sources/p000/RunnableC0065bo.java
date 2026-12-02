package p000;

import android.content.Intent;
import android.os.Bundle;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.webkit.WebView;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: renamed from: bo */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0065bo implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2984i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f2985j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f2986k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f2987l;

    public /* synthetic */ RunnableC0065bo(g22 g22Var, fg0 fg0Var, px7 px7Var, jf0 jf0Var) {
        this.f2984i = (byte) 3;
        this.f2985j = g22Var;
        this.f2986k = fg0Var;
        this.f2987l = jf0Var;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0118  */
    /* JADX WARN: Code duplicated, block: B:65:0x011d  */
    @Override // java.lang.Runnable
    public final void run() {
        w58 w58Var;
        up4 up4VarM351t;
        w58 w58Var2 = null;
        switch (this.f2984i) {
            case 0:
                C0250go c0250go = (C0250go) this.f2985j;
                WebView webView = (WebView) this.f2986k;
                yx6 yx6Var = (yx6) this.f2987l;
                if (c0250go.f11545m || c0250go.f11544l != webView) {
                    return;
                }
                xx6 xx6Var = c0250go.f11552t;
                int i = yx6Var.f42497a;
                if (xx6Var.f41031g || i != xx6Var.f41032h) {
                    return;
                }
                webView.onPause();
                return;
            case 1:
                C0178eq c0178eq = (C0178eq) this.f2985j;
                C0105cq c0105cq = (C0105cq) this.f2986k;
                C0141dq c0141dq = (C0141dq) this.f2987l;
                ActionMode actionModeStartActionMode = c0178eq.f8181a.startActionMode(new dx2(c0105cq), 1);
                c0178eq.f8188h = actionModeStartActionMode;
                if (actionModeStartActionMode == null) {
                    c0141dq.close();
                    return;
                }
                return;
            case 2:
                fh9.m3531f(((n65) this.f2986k).f23349l, new RunnableC0172ek((oa1) this.f2985j, (hk1) this.f2987l, (byte) 5));
                return;
            case 3:
                g22 g22Var = (g22) this.f2985j;
                fg0 fg0Var = (fg0) this.f2986k;
                String str = fg0Var.f9339a;
                jf0 jf0Var = (jf0) this.f2987l;
                g22Var.getClass();
                Logger logger = g22.f10375f;
                try {
                    h89 h89VarM4468a = g22Var.f10378c.m4468a(str);
                    if (h89VarM4468a == null) {
                        String str2 = "Transport backend '" + str + "' is not registered";
                        logger.warning(str2);
                        new IllegalArgumentException(str2);
                    } else {
                        g22Var.f10380e.m8508p(new e22(g22Var, fg0Var, ((o71) h89VarM4468a).m7813a(jf0Var), (byte) 0));
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    return;
                }
            case 4:
                C0356jl c0356jl = (C0356jl) this.f2985j;
                mr9 mr9Var = (mr9) this.f2986k;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f2987l;
                try {
                    w03 w03VarM11795q = x11.m11795q(c0356jl.f16381a);
                    if (w03VarM11795q == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    v03 v03Var = (v03) w03VarM11795q.f37894a;
                    synchronized (v03Var.f36357c) {
                        try {
                            v03Var.f36359e = threadPoolExecutor;
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    w03VarM11795q.f37894a.mo5727a(new xm2(mr9Var, threadPoolExecutor));
                    return;
                } catch (Throwable th2) {
                    mr9Var.mo7317s(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.f2985j;
                Intent intent = (Intent) this.f2986k;
                vq8 vq8Var = (vq8) this.f2987l;
                try {
                    firebaseMessagingService.m1970b(intent);
                    return;
                } finally {
                    vq8Var.m11094b(null);
                }
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                l25 l25Var = (l25) this.f2985j;
                String str3 = (String) this.f2986k;
                Bundle bundle = (Bundle) this.f2987l;
                l25Var.m6504S0();
                r35 r35Var = l25Var.f18996k;
                kc9 it = (!r35Var.m9178p() ? x58.f39774b : r35Var.f29913v).f39776a.iterator();
                while (it.hasNext()) {
                    w58 w58Var3 = (w58) it.next();
                    if (w58Var3.f38261a == 0 && w58Var3.f38262b.equals(str3)) {
                        w58Var2 = w58Var3;
                        if (w58Var2 == null || kd1.m6180l(str3)) {
                            w58Var = new w58(str3, bundle);
                            l25Var.m6504S0();
                            if (r35Var.m9178p()) {
                                up4VarM351t = r35Var.m9160H(w58Var, bundle);
                            } else {
                                up4VarM351t = AbstractC0021ak.m351t(new b68(-100));
                            }
                            up4VarM351t.mo2098a(new a93(up4VarM351t, new d55(str3, (byte) 0), (byte) 0), y82.f41511i);
                            return;
                        }
                        return;
                    }
                }
                if (w58Var2 == null) {
                }
                w58Var = new w58(str3, bundle);
                l25Var.m6504S0();
                if (r35Var.m9178p()) {
                    up4VarM351t = r35Var.m9160H(w58Var, bundle);
                } else {
                    up4VarM351t = AbstractC0021ak.m351t(new b68(-100));
                }
                up4VarM351t.mo2098a(new a93(up4VarM351t, new d55(str3, (byte) 0), (byte) 0), y82.f41511i);
                return;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                n65 n65Var = (n65) this.f2985j;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.f2986k;
                CountDownLatch countDownLatch = (CountDownLatch) this.f2987l;
                l65 l65Var = n65Var.f23359v;
                if (l65Var != null) {
                    n65Var.f23357t.mo1085p0(l65Var);
                }
                if (atomicBoolean.compareAndSet(false, true)) {
                    n65Var.f23345h.m4407N();
                    n65Var.f23344g.m8676G0();
                }
                countDownLatch.countDown();
                return;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                j65 j65Var = (j65) this.f2985j;
                o55 o55Var = (o55) this.f2986k;
                KeyEvent keyEvent = (KeyEvent) this.f2987l;
                n65 n65Var2 = j65Var.f15782b;
                if (n65Var2.m7433k(o55Var)) {
                    n65Var2.m7425a(keyEvent, false, false);
                } else {
                    h75 h75Var = n65Var2.f23345h;
                    i75 i75Var = o55Var.f24849a;
                    i75Var.getClass();
                    h75Var.getClass();
                    h75Var.m4401G(1, new r65(h75Var, (byte) 0), i75Var, true);
                }
                j65Var.f15781a = null;
                return;
            case 9:
                n65 n65Var3 = (n65) this.f2985j;
                p55 p55Var = (p55) this.f2987l;
                if (n65Var3.m7434l()) {
                    return;
                }
                n65Var3.m7445x();
                j15.m5438F(n65Var3.f23357t, p55Var);
                return;
            case 10:
                up4 up4Var = (up4) this.f2985j;
                r68 r68Var = (r68) this.f2986k;
                try {
                    try {
                        r68Var.m10855m(((z70) this.f2987l).apply(AbstractC0021ak.m347p(up4Var)));
                        return;
                    } catch (Throwable th3) {
                        r68Var.m10854l(th3);
                        return;
                    }
                } catch (Error e2) {
                    e = e2;
                    r68Var.m10854l(e);
                    return;
                } catch (CancellationException unused) {
                    r68Var.cancel(false);
                    return;
                } catch (RuntimeException e3) {
                    e = e3;
                    r68Var.m10854l(e);
                    return;
                } catch (ExecutionException e4) {
                    e = e4;
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    r68Var.m10854l(e);
                    return;
                }
            default:
                r68 r68Var2 = (r68) this.f2985j;
                RunnableC0172ek runnableC0172ek = (RunnableC0172ek) this.f2986k;
                b68 b68Var = (b68) this.f2987l;
                try {
                    if (r68Var2.f36339i instanceof C0335j0) {
                        return;
                    }
                    runnableC0172ek.run();
                    r68Var2.m10853k(b68Var);
                    return;
                } catch (Throwable th4) {
                    r68Var2.m10854l(th4);
                    return;
                }
        }
    }

    public /* synthetic */ RunnableC0065bo(g55 g55Var, l25 l25Var, String str, Bundle bundle) {
        this.f2984i = (byte) 6;
        this.f2985j = l25Var;
        this.f2986k = str;
        this.f2987l = bundle;
    }

    public /* synthetic */ RunnableC0065bo(Object obj, Object obj2, Object obj3, byte b) {
        this.f2984i = b;
        this.f2985j = obj;
        this.f2986k = obj2;
        this.f2987l = obj3;
    }
}
