package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g78 {

    /* JADX INFO: renamed from: d */
    public static final g78 f10681d = new g78(jo7.m5801h(4278190080L), 0, 0.0f);

    /* JADX INFO: renamed from: a */
    public final long f10682a;

    /* JADX INFO: renamed from: b */
    public final long f10683b;

    /* JADX INFO: renamed from: c */
    public final float f10684c;

    public g78(long j, long j2, float f) {
        this.f10682a = j;
        this.f10683b = j2;
        this.f10684c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g78)) {
            return false;
        }
        g78 g78Var = (g78) obj;
        long j = g78Var.f10682a;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f10682a, j) && nq5.m7691c(this.f10683b, g78Var.f10683b) && this.f10684c == g78Var.f10684c;
    }

    public final int hashCode() {
        int i = bc1.f2456j;
        return Float.hashCode(this.f10684c) + tc5.m10161d(Long.hashCode(this.f10682a) * 31, 31, this.f10683b);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("Shadow(color=", bc1.m1011i(this.f10682a), ", offset=", nq5.m7697i(this.f10683b), ", blurRadius=");
        sbM7228p.append(this.f10684c);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
