package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bm9 implements o95 {

    /* JADX INFO: renamed from: a */
    public final lx0 f2954a;

    /* JADX INFO: renamed from: b */
    public final int f2955b;

    public bm9(lx0 lx0Var, int i) {
        this.f2954a = lx0Var;
        this.f2955b = i;
    }

    @Override // p000.o95
    /* JADX INFO: renamed from: a */
    public final int mo1222a(t04 t04Var, long j, int i) {
        int i2 = (int) (j & 4294967295L);
        int i3 = this.f2955b;
        return i >= i2 - (i3 << 1) ? Math.round(((i2 - i) / 2.0f) * 1.0f) : nv4.m7752k(this.f2954a.m6999a(i, i2), i3, (i2 - i3) - i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bm9)) {
            return false;
        }
        bm9 bm9Var = (bm9) obj;
        return this.f2954a.equals(bm9Var.f2954a) && this.f2955b == bm9Var.f2955b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2955b) + (Float.hashCode(this.f2954a.f20512a) * 31);
    }

    public final String toString() {
        return "Vertical(alignment=" + this.f2954a + ", margin=" + this.f2955b + ')';
    }
}
