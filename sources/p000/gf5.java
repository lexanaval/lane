package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gf5 implements sg8 {

    /* JADX INFO: renamed from: i */
    public ff5 f11024i;

    @Override // p000.sg8
    /* JADX INFO: renamed from: a */
    public final ug8 mo2374a() {
        return this.f11024i;
    }

    /* JADX INFO: renamed from: b */
    public final void m4085b(int i, boolean z) {
        nd8 nd8VarM9761h;
        int i2 = z ? i : 0;
        int i3 = ((ff5) sd8.m9759f(this.f11024i)).f9309c;
        int i4 = ((~i) & i3) | i2;
        if (i3 != i4) {
            ff5 ff5Var = this.f11024i;
            synchronized (sd8.f32154c) {
                nd8VarM9761h = sd8.m9761h();
                ((ff5) sd8.m9776w(ff5Var, this, nd8VarM9761h)).f9309c = i4;
            }
            sd8.m9765l(nd8VarM9761h, this);
        }
    }

    @Override // p000.sg8
    /* JADX INFO: renamed from: f */
    public final void mo2375f(ug8 ug8Var) {
        this.f11024i = (ff5) ug8Var;
    }
}
