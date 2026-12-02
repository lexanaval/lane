package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fw7 implements jn4, AutoCloseable {

    /* JADX INFO: renamed from: i */
    public final String f10162i;

    /* JADX INFO: renamed from: j */
    public final ew7 f10163j;

    /* JADX INFO: renamed from: k */
    public boolean f10164k;

    public fw7(String str, ew7 ew7Var) {
        this.f10162i = str;
        this.f10163j = ew7Var;
    }

    @Override // p000.jn4
    /* JADX INFO: renamed from: i */
    public final void mo1224i(mn4 mn4Var, dn4 dn4Var) {
        if (dn4Var == dn4.ON_DESTROY) {
            this.f10164k = false;
            mn4Var.mo1185g().m8805f(this);
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m3705p(ep3 ep3Var, qn4 qn4Var) {
        ep3Var.getClass();
        qn4Var.getClass();
        if (this.f10164k) {
            fr2.m3619r("Already attached to lifecycleOwner");
            return;
        }
        this.f10164k = true;
        qn4Var.m8800a(this);
        ep3Var.m3109W(this.f10162i, (dg1) this.f10163j.f8504b.f5827m);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
