package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class ag7 {
    public static final zf7 Companion = new zf7();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f744d = {o99.m7840K(hj4.f12910j, new gf7((byte) 5)), null, null};

    /* JADX INFO: renamed from: a */
    public final dg7 f745a;

    /* JADX INFO: renamed from: b */
    public final String f746b;

    /* JADX INFO: renamed from: c */
    public final long f747c;

    public /* synthetic */ ag7(int i, dg7 dg7Var, String str, long j) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, yf7.f41819a.mo24e());
            throw null;
        }
        this.f745a = dg7Var;
        this.f746b = str;
        this.f747c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ag7)) {
            return false;
        }
        ag7 ag7Var = (ag7) obj;
        return this.f745a == ag7Var.f745a && z14.m12812k(this.f746b, ag7Var.f746b) && this.f747c == ag7Var.f747c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f747c) + wv8.m11684c(this.f745a.hashCode() * 31, this.f746b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecommendationExclusion(kind=");
        sb.append(this.f745a);
        sb.append(", id=");
        sb.append(this.f746b);
        sb.append(", addedAt=");
        return ml1.m7223k(this.f747c, ")", sb);
    }
}
