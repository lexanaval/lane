package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class i79 {

    /* JADX INFO: renamed from: a */
    public final double f14032a;

    /* JADX INFO: renamed from: b */
    public final double f14033b;

    /* JADX INFO: renamed from: c */
    public final double f14034c;

    /* JADX INFO: renamed from: d */
    public final double f14035d;

    /* JADX INFO: renamed from: e */
    public final double f14036e;

    /* JADX INFO: renamed from: f */
    public final double f14037f;

    /* JADX INFO: renamed from: g */
    public final double f14038g;

    public i79(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        this.f14032a = d;
        this.f14033b = d2;
        this.f14034c = d3;
        this.f14035d = d4;
        this.f14036e = d5;
        this.f14037f = d6;
        this.f14038g = d7;
        if (Double.isNaN(d2) || Double.isNaN(d3) || Double.isNaN(d4) || Double.isNaN(d5) || Double.isNaN(d6) || Double.isNaN(d7) || Double.isNaN(d)) {
            fr2.m3618q("Parameters cannot be NaN");
            throw null;
        }
        if (d == -2.0d || d == -3.0d) {
            return;
        }
        if (d5 < 0.0d || d5 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d5);
        }
        if (d5 == 0.0d && (d2 == 0.0d || d == 0.0d)) {
            fr2.m3618q("Parameter a or g is zero, the transfer function is constant");
            throw null;
        }
        if (d5 >= 1.0d && d4 == 0.0d) {
            fr2.m3618q("Parameter c is zero, the transfer function is constant");
            throw null;
        }
        if ((d2 == 0.0d || d == 0.0d) && d4 == 0.0d) {
            fr2.m3618q("Parameter a or g is zero, and c is zero, the transfer function is constant");
            throw null;
        }
        if (d4 < 0.0d) {
            fr2.m3618q("The transfer function must be increasing");
            throw null;
        }
        if (d2 < 0.0d || d < 0.0d) {
            fr2.m3618q("The transfer function must be positive or increasing");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i79)) {
            return false;
        }
        i79 i79Var = (i79) obj;
        return Double.compare(this.f14032a, i79Var.f14032a) == 0 && Double.compare(this.f14033b, i79Var.f14033b) == 0 && Double.compare(this.f14034c, i79Var.f14034c) == 0 && Double.compare(this.f14035d, i79Var.f14035d) == 0 && Double.compare(this.f14036e, i79Var.f14036e) == 0 && Double.compare(this.f14037f, i79Var.f14037f) == 0 && Double.compare(this.f14038g, i79Var.f14038g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f14038g) + ((Double.hashCode(this.f14037f) + ((Double.hashCode(this.f14036e) + ((Double.hashCode(this.f14035d) + ((Double.hashCode(this.f14034c) + ((Double.hashCode(this.f14033b) + (Double.hashCode(this.f14032a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f14032a + ", a=" + this.f14033b + ", b=" + this.f14034c + ", c=" + this.f14035d + ", d=" + this.f14036e + ", e=" + this.f14037f + ", f=" + this.f14038g + ")";
    }

    public /* synthetic */ i79(double d, double d2, double d3, double d4, double d5) {
        this(d, d2, d3, d4, d5, 0.0d, 0.0d);
    }
}
