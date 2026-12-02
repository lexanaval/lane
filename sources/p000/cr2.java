package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cr2 implements ir3 {

    /* JADX INFO: renamed from: a */
    public final oq3 f4990a;

    /* JADX INFO: renamed from: b */
    public final br3 f4991b;

    /* JADX INFO: renamed from: c */
    public final Throwable f4992c;

    public cr2(oq3 oq3Var, br3 br3Var, Throwable th) {
        this.f4990a = oq3Var;
        this.f4991b = br3Var;
        this.f4992c = th;
    }

    @Override // p000.ir3
    /* JADX INFO: renamed from: a */
    public final oq3 mo2060a() {
        return this.f4990a;
    }

    @Override // p000.ir3
    /* JADX INFO: renamed from: b */
    public final br3 mo2061b() {
        return this.f4991b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cr2)) {
            return false;
        }
        cr2 cr2Var = (cr2) obj;
        return z14.m12812k(this.f4990a, cr2Var.f4990a) && z14.m12812k(this.f4991b, cr2Var.f4991b) && this.f4992c.equals(cr2Var.f4992c);
    }

    public final int hashCode() {
        oq3 oq3Var = this.f4990a;
        int iHashCode = oq3Var == null ? 0 : oq3Var.hashCode();
        return this.f4992c.hashCode() + ((this.f4991b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "ErrorResult(image=" + this.f4990a + ", request=" + this.f4991b + ", throwable=" + this.f4992c + ")";
    }
}
