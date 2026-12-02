package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kr4 extends lr4 implements jn4 {

    /* JADX INFO: renamed from: m */
    public final mn4 f18506m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ fe5 f18507n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr4(fe5 fe5Var, mn4 mn4Var, hp5 hp5Var) {
        super(fe5Var, hp5Var);
        this.f18507n = fe5Var;
        this.f18506m = mn4Var;
    }

    @Override // p000.lr4
    /* JADX INFO: renamed from: b */
    public final void mo6378b() {
        this.f18506m.mo1185g().m8805f(this);
    }

    @Override // p000.lr4
    /* JADX INFO: renamed from: c */
    public final boolean mo6379c(mn4 mn4Var) {
        return this.f18506m == mn4Var;
    }

    @Override // p000.lr4
    /* JADX INFO: renamed from: d */
    public final boolean mo6380d() {
        return this.f18506m.mo1185g().f29073h.compareTo(en4.f8026l) >= 0;
    }

    @Override // p000.jn4
    /* JADX INFO: renamed from: i */
    public final void mo1224i(mn4 mn4Var, dn4 dn4Var) {
        mn4 mn4Var2 = this.f18506m;
        en4 en4Var = mn4Var2.mo1185g().f29073h;
        if (en4Var == en4.f8023i) {
            this.f18507n.mo3477g(this.f20264i);
            return;
        }
        en4 en4Var2 = null;
        while (en4Var2 != en4Var) {
            m6986a(mo6380d());
            en4Var2 = en4Var;
            en4Var = mn4Var2.mo1185g().f29073h;
        }
    }
}
