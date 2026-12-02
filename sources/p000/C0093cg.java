package p000;

/* JADX INFO: renamed from: cg */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0093cg implements n95 {

    /* JADX INFO: renamed from: a */
    public final kx0 f4209a;

    /* JADX INFO: renamed from: b */
    public final kx0 f4210b;

    /* JADX INFO: renamed from: c */
    public final int f4211c;

    public C0093cg(kx0 kx0Var, kx0 kx0Var2, int i) {
        this.f4209a = kx0Var;
        this.f4210b = kx0Var2;
        this.f4211c = i;
    }

    @Override // p000.n95
    /* JADX INFO: renamed from: a */
    public final int mo419a(t04 t04Var, long j, int i, ce4 ce4Var) {
        int iMo5325a = this.f4210b.mo5325a(0, t04Var.m9992d(), ce4Var);
        int i2 = -this.f4209a.mo5325a(0, i, ce4Var);
        ce4 ce4Var2 = ce4.f4130i;
        int i3 = this.f4211c;
        if (ce4Var != ce4Var2) {
            i3 = -i3;
        }
        return t04Var.f33180a + iMo5325a + i2 + i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0093cg)) {
            return false;
        }
        C0093cg c0093cg = (C0093cg) obj;
        return this.f4209a.equals(c0093cg.f4209a) && this.f4210b.equals(c0093cg.f4210b) && this.f4211c == c0093cg.f4211c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4211c) + ml1.m7213a(this.f4210b.f18681a, Float.hashCode(this.f4209a.f18681a) * 31, 31);
    }

    public final String toString() {
        return "Horizontal(menuAlignment=" + this.f4209a + ", anchorAlignment=" + this.f4210b + ", offset=" + this.f4211c + ')';
    }
}
