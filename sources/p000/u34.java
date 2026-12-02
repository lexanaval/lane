package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u34 extends s34 {

    /* JADX INFO: renamed from: m */
    public final b44 f35046m;

    /* JADX INFO: renamed from: n */
    public final v34 f35047n;

    /* JADX INFO: renamed from: o */
    public final i91 f35048o;

    /* JADX INFO: renamed from: p */
    public final Object f35049p;

    public u34(b44 b44Var, v34 v34Var, i91 i91Var, Object obj) {
        this.f35046m = b44Var;
        this.f35047n = v34Var;
        this.f35048o = i91Var;
        this.f35049p = obj;
    }

    @Override // p000.s34
    /* JADX INFO: renamed from: m */
    public final boolean mo995m() {
        return false;
    }

    @Override // p000.s34
    /* JADX INFO: renamed from: n */
    public final void mo996n(Throwable th) {
        i91 i91Var = this.f35048o;
        i91 i91VarM864g0 = b44.m864g0(i91Var);
        b44 b44Var = this.f35046m;
        v34 v34Var = this.f35047n;
        Object obj = this.f35049p;
        if (i91VarM864g0 == null || !b44Var.m905p0(v34Var, i91VarM864g0, obj)) {
            v34Var.f36500i.m3656c(new dp4(2), 2);
            i91 i91VarM864g1 = b44.m864g0(i91Var);
            if (i91VarM864g1 == null || !b44Var.m905p0(v34Var, i91VarM864g1, obj)) {
                b44Var.mo893h(b44Var.m875N(v34Var, obj));
            }
        }
    }
}
