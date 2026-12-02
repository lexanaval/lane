package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class am9 implements n95 {

    /* JADX INFO: renamed from: a */
    public final ix0 f1082a;

    /* JADX INFO: renamed from: b */
    public final int f1083b;

    public am9(ix0 ix0Var, int i) {
        this.f1082a = ix0Var;
        this.f1083b = i;
    }

    @Override // p000.n95
    /* JADX INFO: renamed from: a */
    public final int mo419a(t04 t04Var, long j, int i, ce4 ce4Var) {
        int i2 = (int) (j >> 32);
        int i3 = this.f1083b;
        if (i >= i2 - (i3 << 1)) {
            return Math.round((1.0f + (ce4Var == ce4.f4130i ? 0.0f : -0.0f)) * ((i2 - i) / 2.0f));
        }
        return nv4.m7752k(this.f1082a.mo5325a(i, i2, ce4Var), i3, (i2 - i3) - i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof am9)) {
            return false;
        }
        am9 am9Var = (am9) obj;
        return this.f1082a.equals(am9Var.f1082a) && this.f1083b == am9Var.f1083b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1083b) + (Float.hashCode(this.f1082a.f15327a) * 31);
    }

    public final String toString() {
        return "Horizontal(alignment=" + this.f1082a + ", margin=" + this.f1083b + ')';
    }
}
