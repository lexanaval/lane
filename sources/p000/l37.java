package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class l37 {
    public static final k37 Companion = new k37();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f19048d = {null, o99.m7840K(hj4.f12910j, new ct6((byte) 14)), null};

    /* JADX INFO: renamed from: a */
    public final double f19049a;

    /* JADX INFO: renamed from: b */
    public final ay6 f19050b;

    /* JADX INFO: renamed from: c */
    public final String f19051c;

    public /* synthetic */ l37(int i, double d, ay6 ay6Var, String str) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, j37.f15646a.mo24e());
            throw null;
        }
        this.f19049a = d;
        this.f19050b = ay6Var;
        this.f19051c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l37)) {
            return false;
        }
        l37 l37Var = (l37) obj;
        return Double.compare(this.f19049a, l37Var.f19049a) == 0 && this.f19050b == l37Var.f19050b && z14.m12812k(this.f19051c, l37Var.f19051c);
    }

    public final int hashCode() {
        return this.f19051c.hashCode() + ((this.f19050b.hashCode() + (Double.hashCode(this.f19049a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PricePlan(amount=");
        sb.append(this.f19049a);
        sb.append(", premiumCurrency=");
        sb.append(this.f19050b);
        return tc5.m10173p(sb, ", periodName=", this.f19051c, ")");
    }
}
