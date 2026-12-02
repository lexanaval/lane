package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pe8 {

    /* JADX INFO: renamed from: a */
    public final long f27200a;

    /* JADX INFO: renamed from: b */
    public final long f27201b;

    /* JADX INFO: renamed from: c */
    public final float f27202c;

    /* JADX INFO: renamed from: d */
    public final float f27203d;

    /* JADX INFO: renamed from: e */
    public final float f27204e;

    public pe8(long j, long j2, float f, float f2, float f3) {
        this.f27200a = j;
        this.f27201b = j2;
        this.f27202c = f;
        this.f27203d = f2;
        this.f27204e = f3;
    }

    /* JADX INFO: renamed from: a */
    public static pe8 m8410a(pe8 pe8Var, long j, float f, int i) {
        long j2 = pe8Var.f27201b;
        float f2 = pe8Var.f27202c;
        float f3 = pe8Var.f27203d;
        if ((i & 16) != 0) {
            f = pe8Var.f27204e;
        }
        pe8Var.getClass();
        return new pe8(j, j2, f2, f3, f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pe8)) {
            return false;
        }
        pe8 pe8Var = (pe8) obj;
        long j = pe8Var.f27200a;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f27200a, j) && nq5.m7691c(this.f27201b, pe8Var.f27201b) && Float.compare(this.f27202c, pe8Var.f27202c) == 0 && Float.compare(this.f27203d, pe8Var.f27203d) == 0 && Float.compare(this.f27204e, pe8Var.f27204e) == 0;
    }

    public final int hashCode() {
        int i = bc1.f2456j;
        return Float.hashCode(this.f27204e) + ml1.m7213a(this.f27203d, ml1.m7213a(this.f27202c, tc5.m10161d(Long.hashCode(this.f27200a) * 31, 31, this.f27201b), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("SoftGlowSpot(color=", bc1.m1011i(this.f27200a), ", center=", nq5.m7697i(this.f27201b), ", radiusX=");
        ml1.m7234v(sbM7228p, this.f27202c, ", radiusY=", this.f27203d, ", opacity=");
        sbM7228p.append(this.f27204e);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
