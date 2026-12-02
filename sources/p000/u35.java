package p000;

import android.os.Bundle;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u35 implements z35, n85 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f35050i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Bundle f35051j;

    public /* synthetic */ u35(Bundle bundle, byte b) {
        this.f35050i = b;
        this.f35051j = bundle;
    }

    @Override // p000.z35
    /* JADX INFO: renamed from: a */
    public final void mo2860a(r35 r35Var) {
        if (r35Var.m9178p()) {
            fl7 fl7Var = r35Var.f29911t;
            fl7 fl7Var2 = r35Var.f29912u;
            Bundle bundle = this.f35051j;
            r35Var.f29891H = bundle;
            fl7 fl7VarM9147E = r35.m9147E(r35Var.f29910s, r35Var.f29909r, r35Var.f29913v, r35Var.f29916y, bundle);
            r35Var.f29911t = fl7VarM9147E;
            r35Var.f29912u = r35.m9146D(fl7VarM9147E, r35Var.f29909r, r35Var.f29891H, r35Var.f29913v, r35Var.f29916y, r35Var.m9177o());
            boolean zEquals = r35Var.f29911t.equals(fl7Var);
            r35Var.f29912u.equals(fl7Var2);
            l25 l25Var = r35Var.f29892a;
            l25Var.getClass();
            du4.m2560t(Looper.myLooper() == l25Var.f18998m.getLooper());
            f55 f55Var = l25Var.f18997l;
            f55Var.getClass();
            if (zEquals) {
                return;
            }
            f55Var.m3310J();
        }
    }

    @Override // p000.n85
    /* JADX INFO: renamed from: k */
    public final Object mo955k(n65 n65Var, o55 o55Var, int i) throws Throwable {
        byte b = this.f35050i;
        Bundle bundle = this.f35051j;
        switch (b) {
            case 1:
                try {
                    return n65Var.m7435n(o55Var, ms3.m7323n(s45.m9583a(o55Var.f24851c, bundle)));
                } catch (RuntimeException e) {
                    C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e);
                    return AbstractC0021ak.m350s(e);
                }
            case 2:
                try {
                    return n65Var.m7435n(o55Var, ms3.m7323n(s45.m9583a(o55Var.f24851c, bundle)));
                } catch (RuntimeException e2) {
                    C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e2);
                    return AbstractC0021ak.m350s(e2);
                }
            case 3:
                try {
                    return n65Var.m7435n(o55Var, ms3.m7323n(s45.m9583a(o55Var.f24851c, bundle)));
                } catch (RuntimeException e3) {
                    C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e3);
                    return AbstractC0021ak.m350s(e3);
                }
            default:
                try {
                    w45 w45VarM11336a = w45.m11336a(o55Var.f24851c, bundle);
                    n65Var.m7445x();
                    n65Var.f23357t.mo1070h0(w45VarM11336a);
                    return AbstractC0021ak.m351t(new b68(0));
                } catch (RuntimeException e4) {
                    C0863x8.m11954b0("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e4);
                    return AbstractC0021ak.m350s(e4);
                }
        }
    }
}
