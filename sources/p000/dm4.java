package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class dm4 {
    public static final cm4 Companion = new cm4();

    /* JADX INFO: renamed from: d */
    public static final kf4[] f6368d = {o99.m7840K(hj4.f12910j, new dc4((byte) 19)), null, null};

    /* JADX INFO: renamed from: a */
    public final fm4 f6369a;

    /* JADX INFO: renamed from: b */
    public final String f6370b;

    /* JADX INFO: renamed from: c */
    public final long f6371c;

    public /* synthetic */ dm4(int i, fm4 fm4Var, String str, long j) {
        if (7 != (i & 7)) {
            s85.m9651F(i, 7, bm4.f2938a.mo24e());
            throw null;
        }
        this.f6369a = fm4Var;
        this.f6370b = str;
        this.f6371c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dm4)) {
            return false;
        }
        dm4 dm4Var = (dm4) obj;
        return this.f6369a == dm4Var.f6369a && z14.m12812k(this.f6370b, dm4Var.f6370b) && this.f6371c == dm4Var.f6371c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6371c) + wv8.m11684c(this.f6369a.hashCode() * 31, this.f6370b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryPin(kind=");
        sb.append(this.f6369a);
        sb.append(", id=");
        sb.append(this.f6370b);
        sb.append(", pinnedAt=");
        return ml1.m7223k(this.f6371c, ")", sb);
    }
}
