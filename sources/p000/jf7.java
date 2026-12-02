package p000;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jf7 {

    /* JADX INFO: renamed from: a */
    public final hv4 f16164a;

    /* JADX INFO: renamed from: b */
    public final tf1 f16165b;

    /* JADX INFO: renamed from: c */
    public final Object f16166c = new Object();

    public jf7(hv4 hv4Var, tf1 tf1Var) {
        this.f16164a = hv4Var;
        this.f16165b = tf1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m5688a(x85 x85Var) {
        synchronized (this.f16166c) {
            h66 h66Var = (h66) this.f16164a.f13377c;
            Object objRemove = ((LinkedHashMap) h66Var.f12248k).remove(x85Var);
            if (objRemove != null) {
                h66Var.f12247j = h66Var.m4389c() - h66Var.m4392g(x85Var, objRemove);
                h66Var.m4388b(x85Var, objRemove, null);
            }
            ((LinkedHashMap) this.f16165b.f33881k).remove(x85Var);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5689b(long j) {
        synchronized (this.f16166c) {
            h66 h66Var = (h66) this.f16164a.f13377c;
            h66Var.f12246i = j;
            h66Var.m4393i(j);
        }
    }
}
