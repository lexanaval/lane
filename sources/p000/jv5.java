package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jv5 extends cr4 {

    /* JADX INFO: renamed from: b */
    public final jt7 f16824b;

    /* JADX INFO: renamed from: c */
    public final C0951zm f16825c;

    public jv5(jt7 jt7Var) {
        C0951zm c0951zmM1818a;
        this.f16824b = jt7Var;
        if (f95.m3352t(jt7Var)) {
            c0951zmM1818a = null;
        } else {
            c0951zmM1818a = AbstractC0100cn.m1818a();
            C0951zm.m13051c(c0951zmM1818a, jt7Var);
        }
        this.f16825c = c0951zmM1818a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jv5) {
            return this.f16824b.equals(((jv5) obj).f16824b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f16824b.hashCode();
    }

    @Override // p000.cr4
    /* JADX INFO: renamed from: n */
    public final uj7 mo2090n() {
        jt7 jt7Var = this.f16824b;
        return new uj7(jt7Var.f16770a, jt7Var.f16771b, jt7Var.f16772c, jt7Var.f16773d);
    }
}
