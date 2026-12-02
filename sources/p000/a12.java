package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class a12 implements o15 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f30i;

    /* JADX INFO: renamed from: j */
    public final o15 f31j;

    /* JADX INFO: renamed from: k */
    public final Enum f32k;

    /* JADX INFO: renamed from: l */
    public final Enum f33l;

    public /* synthetic */ a12(o15 o15Var, Enum r2, Enum r3, byte b) {
        this.f30i = b;
        this.f31j = o15Var;
        this.f32k = r2;
        this.f33l = r3;
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: S */
    public final int mo26S(int i) {
        switch (this.f30i) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f31j.mo26S(i);
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: a */
    public final int mo27a(int i) {
        switch (this.f30i) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f31j.mo27a(i);
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: l */
    public final int mo28l(int i) {
        switch (this.f30i) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f31j.mo28l(i);
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: q */
    public final int mo29q(int i) {
        switch (this.f30i) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f31j.mo29q(i);
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: s */
    public final l36 mo30s(long j) {
        byte b = this.f30i;
        Enum r1 = this.f32k;
        Enum r2 = this.f33l;
        o15 o15Var = this.f31j;
        switch (b) {
            case 0:
                x14 x14Var = (x14) r2;
                u14 u14Var = (u14) r1;
                x14 x14Var2 = x14.f39580i;
                u14 u14Var2 = u14.f34967j;
                if (x14Var == x14Var2) {
                    return new kw2(u14Var == u14Var2 ? o15Var.mo29q(nl1.m7602g(j)) : o15Var.mo28l(nl1.m7602g(j)), nl1.m7598c(j) ? nl1.m7602g(j) : 32767, (byte) 0);
                }
                return new kw2(nl1.m7599d(j) ? nl1.m7603h(j) : 32767, u14Var == u14Var2 ? o15Var.mo27a(nl1.m7603h(j)) : o15Var.mo26S(nl1.m7603h(j)), (byte) 0);
            case 1:
                z15 z15Var = (z15) r2;
                y15 y15Var = (y15) r1;
                z15 z15Var2 = z15.f42706i;
                y15 y15Var2 = y15.f41175j;
                if (z15Var == z15Var2) {
                    return new kw2(y15Var == y15Var2 ? o15Var.mo29q(nl1.m7602g(j)) : o15Var.mo28l(nl1.m7602g(j)), nl1.m7598c(j) ? nl1.m7602g(j) : 32767, (byte) 1);
                }
                return new kw2(nl1.m7599d(j) ? nl1.m7603h(j) : 32767, y15Var == y15Var2 ? o15Var.mo27a(nl1.m7603h(j)) : o15Var.mo26S(nl1.m7603h(j)), (byte) 1);
            default:
                mm5 mm5Var = (mm5) r2;
                lm5 lm5Var = (lm5) r1;
                mm5 mm5Var2 = mm5.f22461i;
                lm5 lm5Var2 = lm5.f20054j;
                if (mm5Var == mm5Var2) {
                    return new kw2(lm5Var == lm5Var2 ? o15Var.mo29q(nl1.m7602g(j)) : o15Var.mo28l(nl1.m7602g(j)), nl1.m7598c(j) ? nl1.m7602g(j) : 32767, (byte) 2);
                }
                return new kw2(nl1.m7599d(j) ? nl1.m7603h(j) : 32767, lm5Var == lm5Var2 ? o15Var.mo27a(nl1.m7603h(j)) : o15Var.mo26S(nl1.m7603h(j)), (byte) 2);
        }
    }

    @Override // p000.o15
    /* JADX INFO: renamed from: y */
    public final Object mo31y() {
        switch (this.f30i) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f31j.mo31y();
    }
}
