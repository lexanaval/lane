package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class y27 {
    public static final x27 Companion = new x27();

    /* JADX INFO: renamed from: a */
    public final String f41218a;

    /* JADX INFO: renamed from: b */
    public final boolean f41219b;

    /* JADX INFO: renamed from: c */
    public final Long f41220c;

    /* JADX INFO: renamed from: d */
    public final long f41221d;

    /* JADX INFO: renamed from: e */
    public final long f41222e;

    public /* synthetic */ y27(int i, String str, boolean z, Long l, long j, long j2) {
        if (27 != (i & 27)) {
            s85.m9651F(i, 27, w27.f38053a.mo24e());
            throw null;
        }
        this.f41218a = str;
        this.f41219b = z;
        if ((i & 4) == 0) {
            this.f41220c = null;
        } else {
            this.f41220c = l;
        }
        this.f41221d = j;
        this.f41222e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y27)) {
            return false;
        }
        y27 y27Var = (y27) obj;
        return z14.m12812k(this.f41218a, y27Var.f41218a) && this.f41219b == y27Var.f41219b && z14.m12812k(this.f41220c, y27Var.f41220c) && this.f41221d == y27Var.f41221d && this.f41222e == y27Var.f41222e;
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(this.f41218a.hashCode() * 31, 31, this.f41219b);
        Long l = this.f41220c;
        return Long.hashCode(this.f41222e) + tc5.m10161d((iM11683b + (l == null ? 0 : l.hashCode())) * 31, 31, this.f41221d);
    }

    public final String toString() {
        return "PresenceUpdateResponse(status=" + this.f41218a + ", accepted=" + this.f41219b + ", sequence=" + this.f41220c + ", serverTime=" + this.f41221d + ", onlineUntil=" + this.f41222e + ")";
    }
}
