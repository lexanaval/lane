package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bn7 implements jn4 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ dn4 f2972i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ck7 f2973j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ zo1 f2974k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ dn4 f2975l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ t61 f2976m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ xf5 f2977n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ m83 f2978o;

    public bn7(dn4 dn4Var, ck7 ck7Var, zo1 zo1Var, dn4 dn4Var2, t61 t61Var, xf5 xf5Var, m83 m83Var) {
        this.f2972i = dn4Var;
        this.f2973j = ck7Var;
        this.f2974k = zo1Var;
        this.f2975l = dn4Var2;
        this.f2976m = t61Var;
        this.f2977n = xf5Var;
        this.f2978o = m83Var;
    }

    @Override // p000.jn4
    /* JADX INFO: renamed from: i */
    public final void mo1224i(mn4 mn4Var, dn4 dn4Var) {
        dn4 dn4Var2 = this.f2972i;
        ck7 ck7Var = this.f2973j;
        nn1 nn1Var = null;
        if (dn4Var == dn4Var2) {
            ck7Var.f4584i = e65.m2776G(this.f2974k, null, null, new zs0((Object) this.f2977n, (Object) this.f2978o, nn1Var, (byte) 16), 3);
            return;
        }
        if (dn4Var == this.f2975l) {
            p34 p34Var = (p34) ck7Var.f4584i;
            if (p34Var != null) {
                p34Var.mo895i(null);
            }
            ck7Var.f4584i = null;
        }
        if (dn4Var == dn4.ON_DESTROY) {
            this.f2976m.mo913k(dc9.f5870a);
        }
    }
}
