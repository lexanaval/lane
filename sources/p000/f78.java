package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f78 {

    /* JADX INFO: renamed from: a */
    public final float f8940a;

    /* JADX INFO: renamed from: b */
    public final float f8941b;

    /* JADX INFO: renamed from: c */
    public final long f8942c;

    /* JADX INFO: renamed from: d */
    public final byte f8943d;

    /* JADX INFO: renamed from: e */
    public final long f8944e;

    /* JADX INFO: renamed from: f */
    public final o01 f8945f;

    /* JADX INFO: renamed from: g */
    public final float f8946g;

    /* JADX WARN: Multi-variable type inference failed */
    public f78(float f, float f2, long j, long j2, o01 o01Var, float f3, int i) {
        this.f8940a = f;
        this.f8941b = f2;
        this.f8942c = j;
        this.f8943d = i;
        if (o01Var instanceof te8) {
            this.f8944e = ((te8) o01Var).f33868a;
            this.f8945f = null;
        } else {
            this.f8944e = j2;
            this.f8945f = o01Var;
        }
        this.f8946g = nv4.m7751j(f3, 0.0f, 1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f78) {
            f78 f78Var = (f78) obj;
            if (gb2.m3991c(this.f8940a, f78Var.f8940a) && gb2.m3991c(this.f8941b, f78Var.f8941b) && this.f8942c == f78Var.f8942c && this.f8946g == f78Var.f8946g && this.f8943d == f78Var.f8943d) {
                long j = f78Var.f8944e;
                int i = bc1.f2456j;
                if (ua9.m10669a(this.f8944e, j) && z14.m12812k(this.f8945f, f78Var.f8945f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iM10160c = tc5.m10160c(this.f8943d, ml1.m7213a(this.f8946g, tc5.m10161d(ml1.m7213a(this.f8941b, Float.hashCode(this.f8940a) * 31, 31), 31, this.f8942c), 31), 31);
        int i = bc1.f2456j;
        int iM10161d = tc5.m10161d(iM10160c, 31, this.f8944e);
        o01 o01Var = this.f8945f;
        return iM10161d + (o01Var != null ? o01Var.hashCode() : 0);
    }

    public final String toString() {
        String strM3992d = gb2.m3992d(this.f8940a);
        String strM3992d2 = gb2.m3992d(this.f8941b);
        String strM4926c = ib2.m4926c(this.f8942c);
        String strM6452G = l14.m6452G(this.f8943d);
        String strM1011i = bc1.m1011i(this.f8944e);
        StringBuilder sbM7228p = ml1.m7228p("Shadow(radius=", strM3992d, ", spread=", strM3992d2, ", offset=");
        sbM7228p.append(strM4926c);
        sbM7228p.append(", alpha=");
        sbM7228p.append(this.f8946g);
        sbM7228p.append(", blendMode=");
        ml1.m7235w(sbM7228p, strM6452G, ", color=", strM1011i, ", brush=");
        sbM7228p.append(this.f8945f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }

    public f78(float f, long j, float f2, long j2, float f3, int i) {
        this(f, f2, j2, j == 16 ? bc1.f2448b : j, null, f3, i);
    }
}
