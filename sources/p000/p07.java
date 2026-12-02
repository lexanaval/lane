package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class p07 {

    /* JADX INFO: renamed from: a */
    public final long f26556a;

    /* JADX INFO: renamed from: b */
    public final float f26557b;

    /* JADX INFO: renamed from: c */
    public final float f26558c;

    /* JADX INFO: renamed from: d */
    public final float f26559d;

    /* JADX INFO: renamed from: e */
    public final yd7 f26560e;

    public p07(long j, float f, float f2, float f3, yd7 yd7Var) {
        this.f26556a = j;
        this.f26557b = f;
        this.f26558c = f2;
        this.f26559d = f3;
        this.f26560e = yd7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p07)) {
            return false;
        }
        p07 p07Var = (p07) obj;
        return nq5.m7691c(this.f26556a, p07Var.f26556a) && Float.compare(this.f26557b, p07Var.f26557b) == 0 && Float.compare(this.f26558c, p07Var.f26558c) == 0 && Float.compare(this.f26559d, p07Var.f26559d) == 0 && this.f26560e.equals(p07Var.f26560e);
    }

    public final int hashCode() {
        return this.f26560e.hashCode() + ml1.m7213a(this.f26559d, ml1.m7213a(this.f26558c, ml1.m7213a(this.f26557b, Long.hashCode(this.f26556a) * 31, 31), 31), 31);
    }

    public final String toString() {
        String strM7697i = nq5.m7697i(this.f26556a);
        StringBuilder sb = new StringBuilder("PreparedSpot(center=");
        sb.append(strM7697i);
        sb.append(", radius=");
        sb.append(this.f26557b);
        sb.append(", scaleX=");
        ml1.m7234v(sb, this.f26558c, ", scaleY=", this.f26559d, ", brush=");
        sb.append(this.f26560e);
        sb.append(")");
        return sb.toString();
    }
}
