package p000;

import android.os.Looper;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w35 implements z35, m65 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ xb6 f38082i;

    public /* synthetic */ w35(xb6 xb6Var) {
        this.f38082i = xb6Var;
    }

    @Override // p000.z35
    /* JADX INFO: renamed from: a */
    public final void mo2860a(r35 r35Var) {
        boolean z;
        boolean z2;
        l25 l25Var = r35Var.f29892a;
        if (r35Var.m9178p()) {
            xb6 xb6Var = r35Var.f29915x;
            xb6 xb6Var2 = this.f38082i;
            if (Objects.equals(xb6Var, xb6Var2)) {
                return;
            }
            r35Var.f29915x = xb6Var2;
            xb6 xb6Var3 = r35Var.f29916y;
            xb6 xb6VarM9167c = r35Var.m9167c(r35Var.f29914w, xb6Var2);
            r35Var.f29916y = xb6VarM9167c;
            if (xb6VarM9167c.equals(xb6Var3)) {
                z = false;
                z2 = false;
            } else {
                fl7 fl7Var = r35Var.f29911t;
                fl7 fl7Var2 = r35Var.f29912u;
                fl7 fl7VarM9147E = r35.m9147E(r35Var.f29910s, r35Var.f29909r, r35Var.f29913v, r35Var.f29916y, r35Var.f29891H);
                r35Var.f29911t = fl7VarM9147E;
                r35Var.f29912u = r35.m9146D(fl7VarM9147E, r35Var.f29909r, r35Var.f29891H, r35Var.f29913v, r35Var.f29916y, r35Var.m9177o());
                z = !r35Var.f29911t.equals(fl7Var);
                z2 = !r35Var.f29912u.equals(fl7Var2);
                aq4 aq4Var = r35Var.f29900i;
                aq4Var.m541c(13, new r25(r35Var, (byte) 2));
                aq4Var.m540b();
            }
            if (z2) {
                l25Var.getClass();
                du4.m2560t(Looper.myLooper() == l25Var.f18998m.getLooper());
                l25Var.f18997l.getClass();
            }
            if (z) {
                l25Var.getClass();
                du4.m2560t(Looper.myLooper() == l25Var.f18998m.getLooper());
                l25Var.f18997l.m3310J();
            }
        }
    }

    @Override // p000.m65
    /* JADX INFO: renamed from: d */
    public final void mo2862d(n55 n55Var, int i) {
        n55Var.mo2511i(i, this.f38082i);
    }
}
