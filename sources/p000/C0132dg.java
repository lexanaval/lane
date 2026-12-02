package p000;

/* JADX INFO: renamed from: dg */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0132dg implements o95 {

    /* JADX INFO: renamed from: a */
    public final lx0 f6086a;

    /* JADX INFO: renamed from: b */
    public final lx0 f6087b;

    /* JADX INFO: renamed from: c */
    public final int f6088c;

    public C0132dg(lx0 lx0Var, lx0 lx0Var2, int i) {
        this.f6086a = lx0Var;
        this.f6087b = lx0Var2;
        this.f6088c = i;
    }

    @Override // p000.o95
    /* JADX INFO: renamed from: a */
    public final int mo1222a(t04 t04Var, long j, int i) {
        int iM6999a = this.f6087b.m6999a(0, t04Var.m9990b());
        return t04Var.f33181b + iM6999a + (-this.f6086a.m6999a(0, i)) + this.f6088c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0132dg)) {
            return false;
        }
        C0132dg c0132dg = (C0132dg) obj;
        return this.f6086a.equals(c0132dg.f6086a) && this.f6087b.equals(c0132dg.f6087b) && this.f6088c == c0132dg.f6088c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6088c) + ml1.m7213a(this.f6087b.f20512a, Float.hashCode(this.f6086a.f20512a) * 31, 31);
    }

    public final String toString() {
        return "Vertical(menuAlignment=" + this.f6086a + ", anchorAlignment=" + this.f6087b + ", offset=" + this.f6088c + ')';
    }
}
