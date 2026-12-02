package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class iy6 {
    public static final hy6 Companion = new hy6();

    /* JADX INFO: renamed from: j */
    public static final byte f15371j = re9.f30381p;

    /* JADX INFO: renamed from: a */
    public final String f15372a;

    /* JADX INFO: renamed from: b */
    public final re9 f15373b;

    /* JADX INFO: renamed from: c */
    public final String f15374c;

    /* JADX INFO: renamed from: d */
    public final String f15375d;

    /* JADX INFO: renamed from: e */
    public final String f15376e;

    /* JADX INFO: renamed from: f */
    public final String f15377f;

    /* JADX INFO: renamed from: g */
    public final long f15378g;

    /* JADX INFO: renamed from: h */
    public final Long f15379h;

    /* JADX INFO: renamed from: i */
    public final Long f15380i;

    public /* synthetic */ iy6(int i, String str, re9 re9Var, String str2, String str3, String str4, String str5, long j, Long l, Long l2) {
        if (111 != (i & 111)) {
            s85.m9651F(i, 111, gy6.f11942a.mo24e());
            throw null;
        }
        this.f15372a = str;
        this.f15373b = re9Var;
        this.f15374c = str2;
        this.f15375d = str3;
        if ((i & 16) == 0) {
            this.f15376e = null;
        } else {
            this.f15376e = str4;
        }
        this.f15377f = str5;
        this.f15378g = j;
        if ((i & 128) == 0) {
            this.f15379h = null;
        } else {
            this.f15379h = l;
        }
        if ((i & 256) == 0) {
            this.f15380i = null;
        } else {
            this.f15380i = l2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iy6)) {
            return false;
        }
        iy6 iy6Var = (iy6) obj;
        return z14.m12812k(this.f15372a, iy6Var.f15372a) && z14.m12812k(this.f15373b, iy6Var.f15373b) && z14.m12812k(this.f15374c, iy6Var.f15374c) && z14.m12812k(this.f15375d, iy6Var.f15375d) && z14.m12812k(this.f15376e, iy6Var.f15376e) && z14.m12812k(this.f15377f, iy6Var.f15377f) && this.f15378g == iy6Var.f15378g && z14.m12812k(this.f15379h, iy6Var.f15379h) && z14.m12812k(this.f15380i, iy6Var.f15380i);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c((this.f15373b.hashCode() + (this.f15372a.hashCode() * 31)) * 31, this.f15374c, 31), this.f15375d, 31);
        String str = this.f15376e;
        int iM10161d = tc5.m10161d(wv8.m11684c((iM11684c + (str == null ? 0 : str.hashCode())) * 31, this.f15377f, 31), 31, this.f15378g);
        Long l = this.f15379h;
        int iHashCode = (iM10161d + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f15380i;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return ov6.m8187o(ml1.m7228p("PremiumGift(id=", this.f15372a, ", plan=", this.f15375d, ", status="), this.f15377f, ")");
    }
}
